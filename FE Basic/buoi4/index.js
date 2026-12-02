var accounts = [
  {
    id: 1,
    username: "user1",
    email: "user1@example.com",
    departmentName: "HR",
    positionName: "Assistant",
  },
  {
    id: 2,
    username: "user2",
    email: "user2@example.com",
    departmentName: "Finance",
    positionName: "Accountant",
  },
  {
    id: 3,
    username: "user3",
    email: "user3@example.com",
    departmentName: "IT",
    positionName: "Developer",
  },
  {
    id: 4,
    username: "user4",
    email: "user4@example.com",
    departmentName: "Marketing",
    positionName: "Specialist",
  },
  {
    id: 5,
    username: "user5",
    email: "user5@example.com",
    departmentName: "Operations",
    positionName: "Coordinator",
  },
];

function deleteAccount(id) {
  var confirm = window.confirm("Bạn có chắc chắn muốn xóa account này không?");
  if (confirm) {
    accounts.splice(
      accounts.findIndex((account) => account.id === id), // tim vj tri cua account co id = id muốn xóa
      1, // xóa 1 phần tử tại vị trí tìm được
    );
    // jqempty() xóa hết nội dung trong thẻ html
    $(".account-table-body").empty(); // xóa hết nội dung trong tbody
    loadTable(); // load lại danh sách account
  }
}
