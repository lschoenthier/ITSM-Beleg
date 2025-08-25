function getIncidentsSinceYesterday() {
    const yesterday = new Date();
    yesterday.setDate(yesterday.getDate() - 1);
    //  console.log(yesterday)
    const filtered = defaultIncidents.filter(incident => {
        const incidentDate = new Date(incident.date);
        return incidentDate >= yesterday;
    });
    renderTable(filtered);
}
