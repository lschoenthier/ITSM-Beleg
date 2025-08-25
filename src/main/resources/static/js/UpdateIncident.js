function toggleUpdateIncidentForm() {
    const form = document.getElementById("updateIncidentForm");
    form.style.display = form.style.display === "block" ? "none" : "block";
}

function updateIncident() {
    const number = document.getElementById("updateIncidentNumber").value.trim();
    const newShort = document.getElementById("updateShortDescription").value.trim();
    const newDesc = document.getElementById("updateDescription").value.trim();

    const incident = defaultIncidents.find(incident => incident.number === number);

    if (incident) {
        if (newShort) incident.short_description = newShort;
        if (newDesc) incident.description = newDesc;
        renderTable(defaultIncidents);
        alert("Incident updated.");
        document.getElementById("updateIncidentForm").style.display = "none";
    } else {
        alert("Incident not found.");
    }
}
