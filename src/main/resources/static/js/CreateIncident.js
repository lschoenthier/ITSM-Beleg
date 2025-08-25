function toggleIncidentForm() {
    const form = document.getElementById("incidentForm");
    form.style.display = form.style.display === "none" ? "block" : "none";
}

function createIncident() {
    const number = document.getElementById("incidentNumberInputForm").value.trim();
    const shortDesc = document.getElementById("shortDescriptionInput").value.trim();
    const desc = document.getElementById("descriptionInput").value.trim();

    if (!number || !shortDesc || !desc) {
        alert("Bitte alle Felder ausfüllen.");
        return;
    }

    if (defaultIncidents.some(inc => inc.number === number)) {
        alert("Incident mit dieser Nummer existiert bereits.");
        return;
    }

    const newIncident = {
        id: String(defaultIncidents.length + 1),
        number: number,
        short_description: shortDesc,
        description: desc,
        state: "1", // Standardzustand "New"
        date: new Date().toISOString().split("T")[0]
    };

    defaultIncidents.push(newIncident);
    renderTable(defaultIncidents);
    alert("Incident erstellt.");

    // Formular leeren und verstecken
    document.getElementById("incidentForm").reset?.();
    document.getElementById("incidentForm").style.display = "none";
}
