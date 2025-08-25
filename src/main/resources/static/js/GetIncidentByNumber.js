class GetIncidentByNumber {
    constructor(incidentList) {
        this.incidents = incidentList;
    }

    find(number) {
        return this.incidents.find(incident => incident.number === number);
    }
}

function searchIncident() {
    const input = document.getElementById("incidentNumberInput").value.trim();
    const searcher = new GetIncidentByNumber(defaultIncidents);
    const found = searcher.find(input);

    if (found) {
        renderTable([found]);
    } else {
        alert("No incident found with that number.");
    }
}
