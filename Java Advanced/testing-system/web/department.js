var departmentIdUpdate = -1; // id department cần update

// load danh sách department khi mở trang
loadDepartmentTable();

// hiển thị danh sách department
function loadDepartmentTable() {
    var keyword = $("#inputSearchDepartment").val().trim().toLowerCase();

    $.ajax({
        type: "GET",
        url: "http://localhost:8081/api/v1/departments",
        dataType: "JSON",
        success: function (response) {
            var filteredDepartments = response;

            // lọc theo tên phòng ban
            if (keyword !== "") {
                filteredDepartments = response.filter(function (item) {
                    return (item.name || "").toLowerCase().indexOf(keyword) !== -1;
                });
            }

            $("#totalDepartmentCount").text(filteredDepartments.length);
            $(".department-table-body").empty(); // xóa dữ liệu cũ trong tbody

            if (filteredDepartments.length === 0) {
                $(".department-table-body").append(
                    '<tr><td colspan="3" class="text-center py-4 text-muted">Không có department nào!</td></tr>',
                );
                return;
            }

            for (var i = 0; i < filteredDepartments.length; i++) {
                var dept = filteredDepartments[i];
                $(".department-table-body").append(`<tr>
                    <td class="text-center">${dept.id}</td>
                    <td>${dept.name || ""}</td>
                    <td class="text-center">
                        <div class="action-btns">
                            <button type="button" class="btn btn-warning btn-sm" onclick="editDepartment(${dept.id})">Sửa</button>
                            <button type="button" class="btn btn-danger btn-sm" onclick="deleteDepartment(${dept.id})">Xóa</button>
                        </div>
                    </td>
                </tr>`);
            }
        },
        error: function (err) {
            console.log(err);
            $(".department-table-body").empty();
            $(".department-table-body").append(
                '<tr><td colspan="3" class="text-center text-danger py-4">Không kết nối được tới API Backend!</td></tr>',
            );
        },
    });
}

// nhấn enter trong ô search để tìm kiếm department
$("#inputSearchDepartment").on("keypress", function (e) {
    if (e.which === 13) {
        e.preventDefault();
        loadDepartmentTable();
    }
});

// xóa department theo id
function deleteDepartment(id) {
    var confirmDelete = window.confirm(
        "Bạn có chắc chắn muốn xóa department này không?",
    );
    if (confirmDelete) {
        $.ajax({
            type: "DELETE",
            url: "http://localhost:8081/api/v1/departments/" + id,
            success: function () {
                loadDepartmentTable();
                loadDepartments(); // cập nhật lại dropdown bên tab account
                loadTable();
                alert("Xóa department thành công!");
            },
            error: function (err) {
                console.log(err);
                alert("Không thể xóa department này (không tồn tại hoặc đang có account thuộc phòng ban này)!");
                loadDepartmentTable();
            },
        });
    }
}

// tạo mới department
function createDepartment() {
    var v_name = $("#inputDepartmentName").val().trim();

    var newDepartment = {
        name: v_name,
    };

    $.ajax({
        type: "POST",
        url: "http://localhost:8081/api/v1/departments",
        data: JSON.stringify(newDepartment),
        contentType: "application/json",
        success: function () {
            resetDepartmentModal();
            $("#departmentModal").modal("hide");
            loadDepartmentTable();
            loadDepartments(); // cập nhật lại dropdown bên tab account
            alert("Tạo department thành công!");
        },
        error: function (err) {
            console.log(err);
            alert("Tạo department thất bại! Kiểm tra lại tên phòng ban có bị trùng không.");
        },
    });
}

// lấy thông tin department theo id để sửa
function editDepartment(id) {
    departmentIdUpdate = id;

    $.ajax({
        type: "GET",
        url: "http://localhost:8081/api/v1/departments/" + id,
        dataType: "JSON",
        success: function (response) {
            $("#inputDepartmentName").val(response.name);
            $("#departmentModal").modal("show");
        },
        error: function (err) {
            console.log(err);
            alert("Không tìm thấy department!");
            resetDepartmentModal();
            loadDepartmentTable();
        },
    });
}

// cập nhật department
function updateDepartment() {
    var v_name = $("#inputDepartmentName").val().trim();

    var updateData = {
        name: v_name,
    };

    $.ajax({
        type: "PUT",
        url: "http://localhost:8081/api/v1/departments/" + departmentIdUpdate,
        data: JSON.stringify(updateData),
        contentType: "application/json",
        success: function () {
            resetDepartmentModal();
            $("#departmentModal").modal("hide");
            loadDepartmentTable();
            loadDepartments(); // cập nhật lại dropdown bên tab account
            loadTable(); // cập nhật lại tên phòng ban ở bảng account
            alert("Cập nhật department thành công!");
        },
        error: function (err) {
            console.log(err);
            alert("Cập nhật department thất bại! Kiểm tra lại tên phòng ban có bị trùng không.");
        },
    });
}

// reset input trong modal department
function resetDepartmentModal() {
    $("#inputDepartmentName").val("");
    departmentIdUpdate = -1;
}

// khi đóng modal thì reset lại form
$("#departmentModal").on("hidden.bs.modal", function () {
    resetDepartmentModal();
});

// khi mở modal thì đổi tiêu đề theo create / update
$("#departmentModal").on("show.bs.modal", function () {
    $("#departmentModal .modal-title").empty();
    $("#departmentModal .modal-title").append(
        departmentIdUpdate === -1 ? "Thêm mới Department" : "Cập nhật Department",
    );
});

// xử lý lưu department (create hoặc update)
function saveDepartment(event) {
    event.preventDefault();

    if (departmentIdUpdate === -1) {
        createDepartment();
    } else {
        updateDepartment();
    }
}
