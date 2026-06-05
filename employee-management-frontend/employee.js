checkAuth();

const role = localStorage.getItem("role");

if (role === "EMPLOYEE") {
  alert("Access Denied");
  window.location.href = "dashboard.html";
}

let employees = [];

loadEmployees();

document.getElementById("search").addEventListener("keyup", filterEmployees);

async function loadEmployees() {
  try {
    employees = await apiRequest("/api/employees");

    renderEmployees(employees);
  } catch (error) {
    console.error(error);

    alert("Unable to load employees");
  }
}

function renderEmployees(data) {
  const table = document.getElementById("employeeTable");

  table.innerHTML = "";

  data.forEach((employee) => {
    table.innerHTML += `
      <tr>
        <td>${employee.employeeId}</td>

        <td>${employee.employeeCode}</td>

        <td>
          ${employee.firstName}
          ${employee.lastName}
        </td>

        <td>${employee.email}</td>

        <td>${employee.department}</td>

        <td>${employee.designation}</td>

        <td>

          <button
            class="btn btn-warning"
            onclick="editEmployee(${employee.employeeId})">

            Edit

          </button>

          <button
            class="btn btn-danger"
            onclick="deleteEmployee(${employee.employeeId})">

            Delete

          </button>

        </td>
      </tr>
    `;
  });
}

function filterEmployees() {
  const value = document.getElementById("search").value.toLowerCase();

  const filtered = employees.filter(
    (emp) =>
      emp.firstName.toLowerCase().includes(value) ||
      emp.lastName.toLowerCase().includes(value) ||
      emp.employeeCode.toLowerCase().includes(value) ||
      emp.email.toLowerCase().includes(value),
  );

  renderEmployees(filtered);
}

function goToAddEmployee() {
  window.location.href = "employee-form.html";
}

function editEmployee(id) {
  window.location.href = "employee-form.html?id=" + id;
}

async function deleteEmployee(id) {
  const confirmDelete = confirm(
    "Are you sure you want to delete this employee?",
  );

  if (!confirmDelete) {
    return;
  }

  try {
    await apiRequest("/api/employees/" + id, "DELETE");

    alert("Employee deleted successfully");

    await loadEmployees();
  } catch (error) {
    console.error(error);

    alert(error.message || "Unable to delete employee");
  }
}
