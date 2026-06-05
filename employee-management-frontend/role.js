checkAuth();

window.onload = function () {
  const role = localStorage.getItem("role");

  if (role === "EMPLOYEE") {
    const employeesMenu = document.getElementById("employeesMenu");

    if (employeesMenu) {
      employeesMenu.style.display = "none";
    }

    const reportsMenu = document.getElementById("reportsMenu");

    if (reportsMenu) {
      reportsMenu.style.display = "none";
    }
  }
};
