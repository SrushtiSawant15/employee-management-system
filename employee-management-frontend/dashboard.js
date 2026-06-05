checkAuth();

loadDashboard();

async function loadDashboard() {
  try {
    const data = await apiRequest("/api/dashboard");

    document.getElementById("totalEmployees").innerHTML = data.totalEmployees;

    document.getElementById("activeEmployees").innerHTML = data.activeEmployees;

    document.getElementById("presentToday").innerHTML = data.presentToday;

    document.getElementById("pendingLeaves").innerHTML = data.pendingLeaves;

    document.getElementById("approvedLeaves").innerHTML = data.approvedLeaves;

    await loadDepartmentChart();
    await loadLeaveChart();
  } catch (error) {
    console.error(error);

    alert("Unable to load dashboard");
  }
}

async function loadDepartmentChart() {
  try {
    const employees = await apiRequest("/api/employees");

    const departmentMap = {};

    employees.forEach((employee) => {
      const department = employee.department || "Unknown";

      if (!departmentMap[department]) {
        departmentMap[department] = 0;
      }

      departmentMap[department]++;
    });

    const labels = Object.keys(departmentMap);

    const values = Object.values(departmentMap);

    new Chart(document.getElementById("departmentChart"), {
      type: "bar",

      data: {
        labels: labels,

        datasets: [
          {
            label: "Employees",

            data: values,

            borderWidth: 1,
          },
        ],
      },

      options: {
        responsive: true,

        maintainAspectRatio: false,
      },
    });
  } catch (error) {
    console.error("Department chart error", error);
  }
}

async function loadLeaveChart() {
  try {
    const leaves = await apiRequest("/api/leaves");

    let approved = 0;
    let pending = 0;
    let rejected = 0;

    leaves.forEach((leave) => {
      if (leave.status === "APPROVED") {
        approved++;
      } else if (leave.status === "PENDING") {
        pending++;
      } else if (leave.status === "REJECTED") {
        rejected++;
      }
    });

    new Chart(document.getElementById("leaveChart"), {
      type: "pie",

      data: {
        labels: ["Approved", "Pending", "Rejected"],

        datasets: [
          {
            data: [approved, pending, rejected],
          },
        ],
      },

      options: {
        responsive: true,

        maintainAspectRatio: false,
      },
    });
  } catch (error) {
    console.error("Leave chart error", error);
  }
}
