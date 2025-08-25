function showMessage(message, type) {
    const messageContainer = document.getElementById('message-container');
    messageContainer.innerHTML = `<div class="alert alert-${type}">${message}</div>`;
    setTimeout(() => messageContainer.innerHTML = '', 5000);
}
function getStateLabel(state) {
    const states = {
        "1": "New",
        "2": "In Progress",
        "3": "On Hold",
        "6": "Resolved",
        "7": "Closed",
        "8": "Canceled"
    };
    return states[state] || "Unknown";
}
function renderTable(data) {
    const tbody = document.getElementById("incidentBody");
    tbody.innerHTML = "";
    if (!data || data.length === 0) {
        showMessage("No incidents found.", "info");
        return;
    }
    data.forEach(incident => {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${incident.number}</td>
            <td>${incident.short_description}</td>
            <td>${incident.description}</td>
            <td>${getStateLabel(incident.state)}</td>
            <td>${incident.sys_created_on}</td>
        `;
        tbody.appendChild(row);
    });
}
function showAllIncidents() {
    showMessage("Loading all incidents...", "info");
    fetch("/api/incidents")
        .then(response => response.json())
        .then(data => renderTable(data))
        .catch(error => {
            showMessage("Error fetching data. Please check the network.", "error");
            console.error('Error:', error);
        });
}
function getIncidentsSinceYesterday() {
    showMessage("Loading yesterday's incidents...", "info");
    fetch("/api/incidents/yesterday")
        .then(response => response.json())
        .then(data => renderTable(data))
        .catch(error => {
            showMessage("Error fetching data. Please check the network.", "error");
            console.error('Error:', error);
        });
}
function getIncidentsByDate() {
    const date = document.getElementById("dateInput").value;
    if (date) {
        showMessage("Loading incidents by date...", "info");
        fetch(`/api/incidents/byDate?date=${date}`)
            .then(response => response.json())
            .then(data => renderTable(data))
            .catch(error => {
                showMessage("Error fetching data. Please check the network.", "error");
                console.error('Error:', error);
            });
    } else {
        alert("Please enter a date.");
    }
}
function getIncidentsByState() {
    const state = document.getElementById("stateInput").value;
    if (state) {
        showMessage("Loading incidents by state...", "info");
        fetch(`/api/incidents/byState?state=${state}`)
            .then(response => response.json())
            .then(data => renderTable(data))
            .catch(error => {
                showMessage("Error fetching data. Please check the network.", "error");
                console.error('Error:', error);
            });
    } else {
        alert("Please enter a state.");
    }
}
function toggleIncidentForm() {
    const form = document.getElementById("incidentForm");
    form.style.display = form.style.display === "none" ? "flex" : "none";
}
function toggleDeleteIncidentForm() {
    const form = document.getElementById("deleteIncidentForm");
    form.style.display = form.style.display === "none" ? "flex" : "none";
}
function toggleUpdateIncidentForm() {
    const form = document.getElementById("updateIncidentForm");
    form.style.display = form.style.display === "none" ? "flex" : "none";
}
function createIncident() {
    const short_description = document.getElementById("shortDescriptionInput").value;
    const description = document.getElementById("descriptionInput").value;
    if (!short_description) {
        alert("Short description is required!");
        return;
    }
    const newIncident = {
        short_description: short_description,
        description: description
    };
    showMessage("Creating new incident...", "info");
    fetch("/api/incidents", {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(newIncident),
    })
    .then(response => response.json())
    .then(data => {
        showMessage("Incident created successfully!", "success");
        console.log('Success:', data);
        toggleIncidentForm();
        showAllIncidents();
    })
    .catch((error) => {
        showMessage("Error creating incident.", "error");
        console.error('Error:', error);
    });
}
function deleteIncident() {
    const sysId = document.getElementById("deleteIncidentNumber").value;
    if (!sysId) {
        alert("Please enter a sys_id to delete.");
        return;
    }
    showMessage("Deleting incident...", "info");
    fetch(`/api/incidents/${sysId}`, {
        method: 'DELETE',
    })
    .then(response => {
        if (response.ok) {
            showMessage("Incident deleted successfully!", "success");
            toggleDeleteIncidentForm();
            showAllIncidents();
        } else {
            showMessage("Error deleting incident.", "error");
        }
    })
    .catch((error) => {
        showMessage("Error deleting incident.", "error");
        console.error('Error:', error);
    });
}
function updateIncident() {
    const sysId = document.getElementById("updateIncidentNumber").value;
    const short_description = document.getElementById("updateShortDescription").value;
    const description = document.getElementById("updateDescription").value;
    if (!sysId) {
        alert("Please enter an Incident sys_id to update.");
        return;
    }
    const updatedData = {
        short_description: short_description,
        description: description
    };
    showMessage("Updating incident...", "info");
    fetch(`/api/incidents/${sysId}`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(updatedData),
    })
    .then(response => {
        if (response.ok) {
            showMessage("Incident updated successfully!", "success");
            toggleUpdateIncidentForm();
            showAllIncidents();
        } else {
            showMessage("Error updating incident.", "error");
        }
    })
    .catch((error) => {
        showMessage("Error updating incident.", "error");
        console.error('Error:', error);
    });
}