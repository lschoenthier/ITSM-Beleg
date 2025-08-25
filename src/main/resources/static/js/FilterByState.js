function filterByState() {
    // Get all checked checkboxes
    const checkedStates = Array.from(document.querySelectorAll('#stateFilter input[type="checkbox"]:checked'))
        .map(cb => cb.value);

    if (checkedStates.length === 0) {
        alert("Please select at least one state.");
        return;
    }

    // Filter incidents
    const filtered = defaultIncidents.filter(incident => checkedStates.includes(incident.state));
    renderTable(filtered);
}