package de.itsm.beleg.controller;

import de.itsm.beleg.service.RestService;
import de.itsm.beleg.model.Incident;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
public class IncidentRestController {

    private final RestService restService;

    public IncidentRestController(RestService restService) {
        this.restService = restService;
    }


    @GetMapping
    public List<Incident> getAllIncidents() {
        return restService.getAllIncidents();
    }


    @GetMapping("/yesterday")
    public List<Incident> getIncidentsSinceYesterday() {
        return restService.getIncidentsSinceYesterday();
    }


    @GetMapping("/byDate")
    public List<Incident> getIncidentsByDate(@RequestParam String date) {
        return restService.getIncidentsByDate(date);
    }


    @GetMapping("/byState")
    public List<Incident> getIncidentsByState(@RequestParam String state) {
        return restService.getIncidentsByState(state);
    }


    @PostMapping
    public Incident createIncident(@RequestBody Incident incident) {
        return restService.createIncident(incident);
    }


    @PutMapping("/{sysId}")
    public Incident updateIncident(@PathVariable String sysId, @RequestBody Incident incident) {
        return restService.updateIncident(sysId, incident);
    }


    @DeleteMapping("/{sysId}")
    public void deleteIncident(@PathVariable String sysId) {
        restService.deleteIncident(sysId);
    }
}
