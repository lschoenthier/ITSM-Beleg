function toggleDeleteIncidentForm() {
    const form = document.getElementById("deleteIncidentForm");
    form.style.display = form.style.display === "none" ? "block" : "none";
}

function deleteIncident() {
    const number = document.getElementById("deleteIncidentNumber").value.trim();
    const index = defaultIncidents.findIndex(incident => incident.number === number);

    if (index !== -1) {
        defaultIncidents.splice(index, 1); // Remove incident
        renderTable(defaultIncidents); // Update table
        alert("Incident deleted.");
        document.getElementById("deleteIncidentForm").style.display = "none";
    } else {
        alert("Incident not found.");
    }
}
