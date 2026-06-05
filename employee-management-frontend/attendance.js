checkAuth();

let latestAttendanceId = null;

async function checkIn() {
  const employeeId = document.getElementById("employeeId").value;

  if (!employeeId) {
    alert("Enter Employee ID");

    return;
  }

  try {
    const attendance = await apiRequest(
      "/api/attendance/checkin/" + employeeId,
      "POST",
    );

    latestAttendanceId = attendance.attendanceId;

    alert("Check In Successful");

    loadAttendance();
  } catch (error) {
    alert(error.message);
  }
}

async function checkOut() {
  if (!latestAttendanceId) {
    alert("Check In First");

    return;
  }

  try {
    await apiRequest("/api/attendance/checkout/" + latestAttendanceId, "PUT");

    alert("Check Out Successful");

    loadAttendance();
  } catch (error) {
    alert(error.message);
  }
}

async function loadAttendance() {
  const employeeId = document.getElementById("employeeId").value;

  if (!employeeId) {
    return;
  }

  try {
    const records = await apiRequest("/api/attendance/" + employeeId);

    renderAttendance(records);
  } catch (error) {
    console.error(error);
  }
}

function renderAttendance(records) {
  const table = document.getElementById("attendanceTable");

  table.innerHTML = "";

  records.forEach((record) => {
    table.innerHTML += `

        <tr>

            <td>
                ${record.attendanceId}
            </td>

            <td>
                ${record.attendanceDate}
            </td>

            <td>
                ${record.checkIn || "-"}
            </td>

            <td>
                ${record.checkOut || "-"}
            </td>

            <td>
                ${record.status}
            </td>

        </tr>

        `;
  });

  if (records.length > 0) {
    latestAttendanceId = records[records.length - 1].attendanceId;
  }
}

document
  .getElementById("employeeId")
  .addEventListener("change", loadAttendance);
