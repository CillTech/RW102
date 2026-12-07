const API_BASE = "http://localhost:8081/api/v1";
const ACCOUNT_API = `${API_BASE}/accounts`;
const DEPARTMENT_API = `${API_BASE}/departments`;
const POSITION_API = `${API_BASE}/positions`;

let allAccounts = [];
let accountModal;

document.addEventListener("DOMContentLoaded", () => {
    accountModal = new bootstrap.Modal(document.getElementById("accountModal"));
    loadDepartments();
    loadPositions();
    loadAccounts();
});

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
                    Lỗi kết nối Backend (${ACCOUNT_API}). Hãy kiểm tra Spring Boot đã chạy chưa!
                </td>
            </tr>
        `;
        showAlert("Không kết nối được tới API Backend!", "danger");
    }
}

async function loadDepartments() {
    const response = await fetch(DEPARTMENT_API);
    if (!response.ok) return;
    const departments = await response.json();
    const select = document.getElementById("departmentId");
    select.innerHTML = `<option value="">-- Chọn phòng ban --</option>`;
    departments.forEach(dept => {
        select.innerHTML += `<option value="${dept.id}">${escapeHtml(dept.name)}</option>`;
    });
}

async function loadPositions() {
    const response = await fetch(POSITION_API);
    if (!response.ok) return;
    const positions = await response.json();
    const select = document.getElementById("positionId");
    select.innerHTML = `<option value="">-- Chọn chức vụ --</option>`;
    positions.forEach(pos => {
        select.innerHTML += `<option value="${pos.id}">${escapeHtml(pos.name)}</option>`;
    });
}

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

function openCreateModal() {
    document.getElementById("accountForm").reset();
    document.getElementById("accountId").value = "";
    document.getElementById("modalTitle").textContent = "Thêm mới Account";
    document.getElementById("saveBtn").textContent = "Thêm mới";
    accountModal.show();
}

async function openEditModal(id) {
    const response = await fetch(`${ACCOUNT_API}/${id}`);
    if (!response.ok) {
        showAlert("Không tìm thấy Account!", "danger");
        return;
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
}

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

    const response = await fetch(url, {
        method: method,
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(payload)
    });

    if (!response.ok) {
        showAlert("Lưu thất bại! Kiểm tra lại Email/Username có bị trùng không.", "danger");
        return;
    }

    accountModal.hide();
    showAlert(isUpdate ? "Cập nhật Account thành công!" : "Thêm mới Account thành công!", "success");
    loadAccounts();
}

async function deleteAccount(id, username) {
    if (!confirm(`Bạn có chắc muốn xóa Account "${username}" (ID = ${id}) không?`)) {
        return;
    }

    const response = await fetch(`${ACCOUNT_API}/${id}`, {
        method: "DELETE"
    });

    if (!response.ok) {
        showAlert("Không thể xóa Account này (có thể đang được liên kết ở bảng khác).", "danger");
        return;
    }

    showAlert("Xóa Account thành công!", "success");
    loadAccounts();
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
