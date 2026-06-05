checkAuth();

loadLeaves();

async function applyLeave() {
  const employeeId = document.getElementById("employeeId").value;

  const body = {
    startDate: document.getElementById("startDate").value,

    endDate: document.getElementById("endDate").value,

    reason: document.getElementById("reason").value,
  };

  try {
    await apiRequest("/api/leaves/" + employeeId, "POST", body);

    alert("Leave Applied Successfully");

    loadLeaves();
  } catch (error) {
    alert(error.message);
  }
}

async function loadLeaves() {
  try {
    const leaves = await apiRequest("/api/leaves");

    renderLeaves(leaves);
  } catch (error) {
    console.error(error);
  }
}

function renderLeaves(leaves) {
  const table = document.getElementById("leaveTable");

  table.innerHTML = "";

  leaves.forEach((leave) => {
    table.innerHTML += `

        <tr>

            <td>
                ${leave.leaveId}
            </td>

            <td>
                ${leave.employee?.firstName || ""}
            </td>

            <td>
                ${leave.startDate}
            </td>

            <td>
                ${leave.endDate}
            </td>

            <td>
                ${leave.reason}
            </td>

            <td>
                ${leave.status}
            </td>

            <td>

                <button
                class="btn btn-success"
                onclick="approveLeave(${leave.leaveId})">

                Approve

                </button>

                <button
                class="btn btn-danger"
                onclick="rejectLeave(${leave.leaveId})">

                Reject

                </button>

            </td>

        </tr>

        `;
  });
}

async function approveLeave(id) {
  try {
    await apiRequest("/api/leaves/approve/" + id, "PUT", {
      approvedBy: "admin",
    });

    loadLeaves();
  } catch (error) {
    alert(error.message);
  }
}

async function rejectLeave(id) {
  try {
    await apiRequest("/api/leaves/reject/" + id, "PUT", {
      approvedBy: "admin",
    });

    loadLeaves();
  } catch (error) {
    alert(error.message);
  }
}
