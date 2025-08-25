function showAllIncidents() {

    fetch('http://localhost:8080/api/incidents')
        .then(response => {
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            return response.json();
        })
        .then(data => {

            renderTable(data);


            const checkboxes = document.querySelectorAll('#stateFilter input[type="checkbox"]');
            checkboxes.forEach(cb => cb.checked = false);
        })
        .catch(error => {
            console.error('There was a problem with the fetch operation:', error);

        });
}