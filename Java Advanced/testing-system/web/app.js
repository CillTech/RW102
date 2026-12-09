var idUpdate = -1; // id account cần update

// load dữ liệu khi mở trang
loadDepartments();
loadPositions();
loadTable();

// hiển thị danh sách account
function loadTable() {
    // lấy từ khóa ở ô tìm kiếm
    var keyword = $("#inputSearch").val().trim().toLowerCase();

    // call api lấy danh sách account
    $.ajax({
        type: "GET",
        url: "http://localhost:8081/api/v1/accounts",
        dataType: "JSON",
        success: function (response) {
            var filteredAccounts = response;

            // lọc theo username, fullName hoặc email
            if (keyword !== "") {
                filteredAccounts = response.filter(function (item) {
                    var username = (item.username || "").toLowerCase();
                    var fullName = (item.fullName || "").toLowerCase();
                    var email = (item.email || "").toLowerCase();
                    return (
                        username.indexOf(keyword) !== -1 ||
                        fullName.indexOf(keyword) !== -1 ||
                        email.indexOf(keyword) !== -1
                    );
                });
            }

            $("#totalCount").text(filteredAccounts.length);
            $(".account-table-body").empty(); // xóa dữ liệu cũ trong tbody

            if (filteredAccounts.length === 0) {
                $(".account-table-body").append(
                    '<tr><td colspan="8" class="text-center py-4 text-muted">Không có account nào!</td></tr>',
                );
                return;
            }

            for (var i = 0; i < filteredAccounts.length; i++) {
                var acc = filteredAccounts[i];
                var departmentName = acc.department ? acc.department.name : "";
                var positionName = acc.position ? acc.position.name : "";

                $(".account-table-body").append(`<tr>
                    <td class="text-center">${acc.id}</td>
                    <td>${acc.username || ""}</td>
                    <td>${acc.fullName || ""}</td>
                    <td>${acc.email || ""}</td>
                    <td>${departmentName}</td>
                    <td>${positionName}</td>
                    <td>${acc.createDate || ""}</td>
                    <td class="text-center">
                        <div class="action-btns">
                            <button type="button" class="btn btn-warning btn-sm" onclick="editAccount(${acc.id})">Sửa</button>
                            <button type="button" class="btn btn-danger btn-sm" onclick="deleteAccount(${acc.id})">Xóa</button>
                        </div>
                    </td>
                </tr>`);
            }
        },
        error: function (err) {
            console.log(err);
            $(".account-table-body").empty();
            $(".account-table-body").append(
                '<tr><td colspan="8" class="text-center text-danger py-4">Không kết nối được tới API Backend!</td></tr>',
            );
        },
    });
}

// load danh sách department vào thẻ select
function loadDepartments() {
    $.ajax({
        type: "GET",
        url: "http://localhost:8081/api/v1/departments",
        dataType: "JSON",
        success: function (response) {
            $("#selectDepartment").empty();
            $("#selectDepartment").append('<option value="">-- Chọn phòng ban --</option>');

            for (var i = 0; i < response.length; i++) {
                $("#selectDepartment").append(
                    `<option value="${response[i].id}">${response[i].name}</option>`,
                );
            }
        },
    });
}

// load danh sách position vào thẻ select
function loadPositions() {
    $.ajax({
        type: "GET",
        url: "http://localhost:8081/api/v1/positions",
        dataType: "JSON",
        success: function (response) {
            $("#selectPosition").empty();
            $("#selectPosition").append('<option value="">-- Chọn chức vụ --</option>');

            for (var i = 0; i < response.length; i++) {
                $("#selectPosition").append(
                    `<option value="${response[i].id}">${response[i].name}</option>`,
                );
            }
        },
    });
}

// nhấn enter trong ô search để tìm kiếm
$("#inputSearch").on("keypress", function (e) {
    if (e.which === 13) {
        e.preventDefault();
        loadTable();
    }
});

// xóa account theo id
function deleteAccount(id) {
    var confirmDelete = window.confirm(
        "Bạn có chắc chắn muốn xóa account này không?",
    );
    if (confirmDelete) {
        $.ajax({
            type: "DELETE",
            url: "http://localhost:8081/api/v1/accounts/" + id,
            success: function () {
                loadTable(); // load lại bảng sau khi xóa
                alert("Xóa account thành công!");
            },
            error: function (err) {
                console.log(err);
                alert("Không thể xóa account này (không tồn tại hoặc đang có dữ liệu liên kết)!");
                loadTable();
            },
        });
    }
}

// tạo mới account
function create() {
    // lấy dữ liệu từ input
    var v_username = $("#inputUsername").val().trim();
    var v_fullName = $("#inputFullName").val().trim();
    var v_email = $("#inputEmail").val().trim();
    var v_departmentId = $("#selectDepartment").val();
    var v_positionId = $("#selectPosition").val();

    // tạo object account gửi lên api
    var newAccount = {
        username: v_username,
        fullName: v_fullName,
        email: v_email,
        department: v_departmentId ? { id: Number(v_departmentId) } : null,
        position: v_positionId ? { id: Number(v_positionId) } : null,
    };

    $.ajax({
        type: "POST",
        url: "http://localhost:8081/api/v1/accounts",
        data: JSON.stringify(newAccount), // chuyển object sang json
        contentType: "application/json",
        success: function () {
            resetModal();
            $("#accountModal").modal("hide"); // đóng modal
            loadTable(); // load lại danh sách
            alert("Tạo account thành công!");
        },
        error: function (err) {
            console.log(err);
            alert("Tạo account thất bại! Kiểm tra lại email/username có bị trùng không.");
        },
    });
}

// lấy thông tin account theo id để đưa lên modal sửa
function editAccount(id) {
    idUpdate = id; // lưu lại id cần update

    $.ajax({
        type: "GET",
        url: "http://localhost:8081/api/v1/accounts/" + id,
        dataType: "JSON",
        success: function (response) {
            $("#inputUsername").val(response.username);
            $("#inputFullName").val(response.fullName);
            $("#inputEmail").val(response.email);
            $("#selectDepartment").val(response.department ? response.department.id : "");
            $("#selectPosition").val(response.position ? response.position.id : "");
            $("#accountModal").modal("show");
        },
        error: function (err) {
            console.log(err);
            alert("Không tìm thấy account!");
            resetModal();
            loadTable();
        },
    });
}

// cập nhật account
function update() {
    // lấy dữ liệu từ input
    var v_username = $("#inputUsername").val().trim();
    var v_fullName = $("#inputFullName").val().trim();
    var v_email = $("#inputEmail").val().trim();
    var v_departmentId = $("#selectDepartment").val();
    var v_positionId = $("#selectPosition").val();

    var updateAccount = {
        username: v_username,
        fullName: v_fullName,
        email: v_email,
        department: v_departmentId ? { id: Number(v_departmentId) } : null,
        position: v_positionId ? { id: Number(v_positionId) } : null,
    };

    $.ajax({
        type: "PUT",
        url: "http://localhost:8081/api/v1/accounts/" + idUpdate,
        data: JSON.stringify(updateAccount),
        contentType: "application/json",
        success: function () {
            resetModal();
            $("#accountModal").modal("hide");
            alert("Cập nhật account thành công!");
            loadTable();
        },
        error: function (err) {
            console.log(err);
            alert("Cập nhật account thất bại! Kiểm tra lại email/username có bị trùng không.");
        },
    });
}

// reset các ô input và idUpdate
function resetModal() {
    $("#inputUsername").val("");
    $("#inputFullName").val("");
    $("#inputEmail").val("");
    $("#selectDepartment").val("");
    $("#selectPosition").val("");
    idUpdate = -1;
}

// khi đóng modal thì reset lại form
$("#accountModal").on("hidden.bs.modal", function () {
    resetModal();
});

// khi mở modal thì đổi tiêu đề theo create / update
$("#accountModal").on("show.bs.modal", function () {
    $("#accountModal .modal-title").empty();
    $("#accountModal .modal-title").append(
        idUpdate === -1 ? "Thêm mới Account" : "Cập nhật Account",
    );
});

// xử lý lưu (create hoặc update)
function save(event) {
    event.preventDefault();

    if (idUpdate === -1) {
        create();
    } else {
        update();
    }
}
