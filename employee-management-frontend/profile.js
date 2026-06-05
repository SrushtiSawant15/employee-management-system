checkAuth();

let currentEmployeeId = null;

loadProfile();

async function loadProfile() {
  try {
    const username = localStorage.getItem("username");

    const employee = await apiRequest("/api/employees/email/" + username);

    currentEmployeeId = employee.employeeId;

    employeeId.value = employee.employeeId;

    employeeCode.value = employee.employeeCode;

    firstName.value = employee.firstName;

    lastName.value = employee.lastName;

    email.value = employee.email;

    phone.value = employee.phone;

    department.value = employee.department;

    designation.value = employee.designation;
  } catch (error) {
    console.error(error);

    alert("Unable to load profile");
  }
}

document
  .getElementById("profileForm")
  .addEventListener("submit", updateProfile);

async function updateProfile(e) {
  e.preventDefault();

  try {
    await apiRequest("/api/employees/" + currentEmployeeId, "PUT", {
      employeeCode: employeeCode.value,

      firstName: firstName.value,

      lastName: lastName.value,

      email: email.value,

      phone: phone.value,

      department: department.value,

      designation: designation.value,
    });

    alert("Profile Updated Successfully");
  } catch (error) {
    alert(error.message);
  }
}
