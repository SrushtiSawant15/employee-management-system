checkAuth();

const role = localStorage.getItem("role");

if (role === "EMPLOYEE") {
  alert("Access Denied");

  window.location.href = "dashboard.html";
}

checkAuth();

loadAuditLogs();

async function loadAuditLogs() {
  try {
    const logs = await apiRequest("/api/audit");

    renderAuditLogs(logs);
  } catch (error) {
    console.error(error);

    alert("Unable to load audit logs");
  }
}

function renderAuditLogs(logs) {
  const table = document.getElementById("auditTable");

  table.innerHTML = "";

  logs.forEach((log) => {
    table.innerHTML += `

        <tr>

            <td>${log.auditId}</td>

            <td>${log.action}</td>

            <td>${log.performedBy}</td>

            <td>${log.details}</td>

            <td>${log.createdAt}</td>

        </tr>

        `;
  });
}
