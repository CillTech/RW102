var positionIdUpdate = -1; // id position cần update

// load danh sách position khi mở trang
loadPositionTable();

// hiển thị danh sách position
function loadPositionTable() {
    var keyword = $("#inputSearchPosition").val().trim().toLowerCase();

    $.ajax({
        type: "GET",
        url: "http://localhost:8081/api/v1/positions",
        dataType: "JSON",
        success: function (response) {
            var filteredPositions = response;

            // lọc theo tên chức vụ
            if (keyword !== "") {
                filteredPositions = response.filter(function (item) {
                    return (item.name || "").toLowerCase().indexOf(keyword) !== -1;
                });
            }

            $("#totalPositionCount").text(filteredPositions.length);
            $(".position-table-body").empty(); // xóa dữ liệu cũ trong tbody

            if (filteredPositions.length === 0) {
                $(".position-table-body").append(
                    '<tr><td colspan="3" class="text-center py-4 text-muted">Không có position nào!</td></tr>',
                );
                return;
            }

            for (var i = 0; i < filteredPositions.length; i++) {
                var pos = filteredPositions[i];
                $(".position-table-body").append(`<tr>
                    <td class="text-center">${pos.id}</td>
                    <td>${pos.name || ""}</td>
                    <td class="text-center">
                        <div class="action-btns">
                            <button type="button" class="btn btn-warning btn-sm" onclick="editPosition(${pos.id})">Sửa</button>
                            <button type="button" class="btn btn-danger btn-sm" onclick="deletePosition(${pos.id})">Xóa</button>
                        </div>
                    </td>
                </tr>`);
            }
        },
        error: function (err) {
            console.log(err);
            $(".position-table-body").empty();
            $(".position-table-body").append(
                '<tr><td colspan="3" class="text-center text-danger py-4">Không kết nối được tới API Backend!</td></tr>',
            );
        },
    });
}

// nhấn enter trong ô search để tìm kiếm position
$("#inputSearchPosition").on("keypress", function (e) {
    if (e.which === 13) {
        e.preventDefault();
        loadPositionTable();
    }
});

// xóa position theo id
function deletePosition(id) {
    var confirmDelete = window.confirm(
        "Bạn có chắc chắn muốn xóa position này không?",
    );
    if (confirmDelete) {
        $.ajax({
            type: "DELETE",
            url: "http://localhost:8081/api/v1/positions/" + id,
            success: function () {
                loadPositionTable();
                loadPositions(); // cập nhật lại dropdown bên tab account
                loadTable();
                alert("Xóa position thành công!");
            },
            error: function (err) {
                console.log(err);
                alert("Không thể xóa position này (không tồn tại hoặc đang có account giữ chức vụ này)!");
                loadPositionTable();
            },
        });
    }
}

// tạo mới position
function createPosition() {
    var v_name = $("#selectPositionName").val();

    var newPosition = {
        name: v_name,
    };

    $.ajax({
        type: "POST",
        url: "http://localhost:8081/api/v1/positions",
        data: JSON.stringify(newPosition),
        contentType: "application/json",
        success: function () {
            resetPositionModal();
            $("#positionModal").modal("hide");
            loadPositionTable();
            loadPositions(); // cập nhật lại dropdown bên tab account
            alert("Tạo position thành công!");
        },
        error: function (err) {
            console.log(err);
            alert("Tạo position thất bại!");
        },
    });
}

// lấy thông tin position theo id để sửa
function editPosition(id) {
    positionIdUpdate = id;

    $.ajax({
        type: "GET",
        url: "http://localhost:8081/api/v1/positions/" + id,
        dataType: "JSON",
        success: function (response) {
            $("#selectPositionName").val(response.name);
            $("#positionModal").modal("show");
        },
        error: function (err) {
            console.log(err);
            alert("Không tìm thấy position!");
            resetPositionModal();
            loadPositionTable();
        },
    });
}

// cập nhật position
function updatePosition() {
    var v_name = $("#selectPositionName").val();

    var updateData = {
        name: v_name,
    };

    $.ajax({
        type: "PUT",
        url: "http://localhost:8081/api/v1/positions/" + positionIdUpdate,
        data: JSON.stringify(updateData),
        contentType: "application/json",
        success: function () {
            resetPositionModal();
            $("#positionModal").modal("hide");
            loadPositionTable();
            loadPositions(); // cập nhật lại dropdown bên tab account
            loadTable(); // cập nhật lại tên chức vụ ở bảng account
            alert("Cập nhật position thành công!");
        },
        error: function (err) {
            console.log(err);
            alert("Cập nhật position thất bại!");
        },
    });
}

// reset select trong modal position
function resetPositionModal() {
    $("#selectPositionName").val("");
    positionIdUpdate = -1;
}

// khi đóng modal thì reset lại form
$("#positionModal").on("hidden.bs.modal", function () {
    resetPositionModal();
});

// khi mở modal thì đổi tiêu đề theo create / update
$("#positionModal").on("show.bs.modal", function () {
    $("#positionModal .modal-title").empty();
    $("#positionModal .modal-title").append(
        positionIdUpdate === -1 ? "Thêm mới Position" : "Cập nhật Position",
    );
});

// xử lý lưu position (create hoặc update)
function savePosition(event) {
    event.preventDefault();

    if (positionIdUpdate === -1) {
        createPosition();
    } else {
        updatePosition();
    }
}
