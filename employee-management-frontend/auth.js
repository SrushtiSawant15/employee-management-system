function saveUserSession(response) {
  localStorage.setItem("token", response.token);

  localStorage.setItem("role", response.role);

  localStorage.setItem("username", response.username);
}

function getRole() {
  return localStorage.getItem("role");
}

function getUsername() {
  return localStorage.getItem("username");
}

function logout() {
  localStorage.clear();

  window.location.href = "login.html";
}

function checkAuth() {
  const token = localStorage.getItem("token");

  if (!token) {
    window.location.href = "login.html";
  }
}

function isAdmin() {
  return getRole() === "ADMIN";
}

function isManager() {
  return getRole() === "MANAGER";
}

function isEmployee() {
  return getRole() === "EMPLOYEE";
}
