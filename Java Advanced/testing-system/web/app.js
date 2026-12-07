const API_BASE = "http://localhost:8081/api/v1";
const ACCOUNT_API = `${API_BASE}/accounts`;
const DEPARTMENT_API = `${API_BASE}/departments`;
const POSITION_API = `${API_BASE}/positions`;

let allAccounts = [];
let accountModal;

// Khởi chạy khi trang tải xong
document.addEventListener("DOMContentLoaded", () => {
    accountModal = new bootstrap.Modal(document.getElementById("accountModal"));
    loadDepartments();
    loadPositions();
    loadAccounts();
});

// 1. Lấy danh sách Account (GET /api/v1/accounts)
async function loadAccounts() {
    const tbody = document.getElementById("accountTableBody");
    try {
        const response = await fetch(ACCOUNT_API);
        if (!response.ok) {
            throw new Error("Không thể tải danh sách Account!");
        }
        allAccounts = await response.json();
        filterAccounts();
    } catch (error) {
        tbody.innerHTML = `
            <tr>
                <td colspan="8" class="text-center text-danger py-4">
                    Lỗi kết nối Backend (${ACCOUNT_API}).
                </td>
            </tr>
        `;
        showAlert("Không kết nối được tới API Backend: " + error.message, "danger");
    }
}

// 2. Lấy danh sách Department 
async function loadDepartments() {
    try {
        const response = await fetch(DEPARTMENT_API);
        const departments = await response.json();
        const select = document.getElementById("departmentId");
        select.innerHTML = `<option value="">-- Chọn phòng ban --</option>`;
        departments.forEach(dept => {
            select.innerHTML += `<option value="${dept.id}">${escapeHtml(dept.name)}</option>`;
        });
    } catch (error) {
        console.error("Lỗi tải Department:", error);
    }
}

// 3. Lấy danh sách Position
async function loadPositions() {
    try {
        const response = await fetch(POSITION_API);
        const positions = await response.json();
        const select = document.getElementById("positionId");
        select.innerHTML = `<option value="">-- Chọn chức vụ --</option>`;
        positions.forEach(pos => {
            select.innerHTML += `<option value="${pos.id}">${escapeHtml(pos.name)}</option>`;
        });
    } catch (error) {
        console.error("Lỗi tải Position:", error);
    }
}

// Hiển thị dữ liệu lên bảng
function renderTable(accounts) {
    const tbody = document.getElementById("accountTableBody");
    document.getElementById("totalCount").textContent = accounts.length;

    if (accounts.length === 0) {
        tbody.innerHTML = `
            <tr>
                <td colspan="8" class="text-center text-muted py-4">Không có dữ liệu Account nào.</td>
            </tr>
        `;
        return;
    }

    tbody.innerHTML = accounts.map(acc => `
        <tr>
            <td class="text-center">${acc.id}</td>
            <td class="fw-semibold">${escapeHtml(acc.username || "")}</td>
            <td>${escapeHtml(acc.fullName || "")}</td>
            <td>${escapeHtml(acc.email || "")}</td>
            <td>${acc.department ? escapeHtml(acc.department.name) : "<span class='text-muted'>Chưa có</span>"}</td>
            <td>${acc.position ? escapeHtml(acc.position.name) : "<span class='text-muted'>Chưa có</span>"}</td>
            <td>${acc.createDate || ""}</td>
            <td class="text-center">
                <div class="action-btns">
                    <button class="btn btn-warning btn-sm" onclick="openEditModal(${acc.id})">Sửa</button>
                    <button class="btn btn-danger btn-sm" onclick="deleteAccount(${acc.id}, '${escapeHtml(acc.username || "")}')">Xóa</button>
                </div>
            </td>
        </tr>
    `).join("");
}

// Lọc nhanh theo từ khóa
function filterAccounts() {
    const keyword = document.getElementById("searchInput").value.trim().toLowerCase();
    if (!keyword) {
        renderTable(allAccounts);
        return;
    }

    const filtered = allAccounts.filter(acc =>
        (acc.username && acc.username.toLowerCase().includes(keyword)) ||
        (acc.fullName && acc.fullName.toLowerCase().includes(keyword)) ||
        (acc.email && acc.email.toLowerCase().includes(keyword))
    );
    renderTable(filtered);
}

// Mở modal thêm mới
function openCreateModal() {
    document.getElementById("accountForm").reset();
    document.getElementById("accountId").value = "";
    document.getElementById("modalTitle").textContent = "Thêm mới Account";
    document.getElementById("saveBtn").textContent = "Thêm mới";
    accountModal.show();
}

// Mở modal sửa 
async function openEditModal(id) {
    try {
        const response = await fetch(`${ACCOUNT_API}/${id}`);
        if (!response.ok) {
            const err = await response.json();
            throw new Error(err.message || "Không tìm thấy Account!");
        }
        const acc = await response.json();

        document.getElementById("accountId").value = acc.id;
        document.getElementById("username").value = acc.username || "";
        document.getElementById("fullName").value = acc.fullName || "";
        document.getElementById("email").value = acc.email || "";
        document.getElementById("departmentId").value = acc.department ? acc.department.id : "";
        document.getElementById("positionId").value = acc.position ? acc.position.id : "";

        document.getElementById("modalTitle").textContent = `Cập nhật Account #${acc.id}`;
        document.getElementById("saveBtn").textContent = "Cập nhật";
        accountModal.show();
    } catch (error) {
        showAlert(error.message, "danger");
    }
}

// 4. Lưu Account 
async function saveAccount(event) {
    event.preventDefault();

    const id = document.getElementById("accountId").value;
    const departmentId = document.getElementById("departmentId").value;
    const positionId = document.getElementById("positionId").value;

    const payload = {
        username: document.getElementById("username").value.trim(),
        fullName: document.getElementById("fullName").value.trim(),
        email: document.getElementById("email").value.trim(),
        department: departmentId ? { id: Number(departmentId) } : null,
        position: positionId ? { id: Number(positionId) } : null
    };

    const isUpdate = id !== "";
    const url = isUpdate ? `${ACCOUNT_API}/${id}` : ACCOUNT_API;
    const method = isUpdate ? "PUT" : "POST";

    try {
        const response = await fetch(url, {
            method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payload)
        });

        const data = await response.json();
        if (!response.ok) {
            throw new Error(data.message || "Thao tác thất bại!");
        }

        accountModal.hide();
        showAlert(isUpdate ? "Cập nhật Account thành công!" : "Thêm mới Account thành công!", "success");
        loadAccounts();
    } catch (error) {
        showAlert(error.message, "danger");
    }
}

// 5. Xóa Account 
async function deleteAccount(id, username) {
    if (!confirm(`Bạn có chắc muốn xóa Account "${username}" (ID = ${id}) không?`)) {
        return;
    }

    try {
        const response = await fetch(`${ACCOUNT_API}/${id}`, {
            method: "DELETE"
        });

        const data = await response.json();
        if (!response.ok) {
            throw new Error(data.message || "Xóa Account thất bại!");
        }

        showAlert(data.message || "Xóa Account thành công!", "success");
        loadAccounts();
    } catch (error) {
        showAlert(error.message, "danger");
    }
}

function showAlert(message, type = "success") {
    const alertBox = document.getElementById("alertBox");
    alertBox.innerHTML = `
        <div class="alert alert-${type} alert-dismissible fade show" role="alert">
            ${escapeHtml(message)}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    `;
}

function escapeHtml(text) {
    return String(text)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}
