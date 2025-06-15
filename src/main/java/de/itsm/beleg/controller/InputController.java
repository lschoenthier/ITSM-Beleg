package de.itsm.beleg.controller;

import de.itsm.beleg.model.Incident;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import de.itsm.beleg.service.RestService;
import java.util.List;

@RestController
@RequestMapping("/api")
public class InputController {

  @Autowired
  RestService restService;

  // Status unserer Anwendung anzeigen
  @GetMapping(value = "/health")
  public ResponseEntity<String> status() {
    return ResponseEntity.ok("UP");
    // return restService.getServiceNowStatus();
  }

  // Status der ServiceNow-Instanz anzeigen
  @GetMapping(value = "/instanceStatus")
  public HttpStatusCode serviceNowStatus() {
    return restService.getServiceNowStatus();
  }

  // Create Incident
  @PostMapping("/incident")
  public ResponseEntity<?> createIncident(@RequestBody Incident incident) {
    System.out.println("Neuer Incident empfangen: " + incident.getTitle());
    restService.addIncident(incident);
    return ResponseEntity.status(HttpStatus.CREATED).body("Incident erfolgreich erstellt");
  }

  // List All Incidents
  @GetMapping("/incidents")
  public ResponseEntity<?> getAllIncidents() {
    return ResponseEntity.ok(restService.getAllIncidents());
  }

  // Incidents by Date
  @GetMapping("/incidents/byDate")
  public ResponseEntity<?> getIncidentsByDate(@RequestParam String date) {
    List<Incident> result = restService.getIncidentsByDate(date);
    return ResponseEntity.ok(result);
  }

  // Incidents by State
  @GetMapping("/incidents/byState")
  public ResponseEntity<?> getIncidentsByState(@RequestParam String state) {
    List<Incident> result = restService.getIncidentsByState(state);
    return ResponseEntity.ok(result);
  }

  // Incident by ID
  @GetMapping("/incident/{id}")
  public ResponseEntity<?> getIncidentById(@PathVariable String id) {
    Incident incident = restService.getIncidentById(id);
    if (incident == null) {
      return ResponseEntity.status(404).body("Incident nicht gefunden");
    }
    return ResponseEntity.ok(incident);
  }

  // Update Incident
  @PutMapping("/incident/{id}")
  public ResponseEntity<?> updateIncident(@PathVariable String id, @RequestBody Incident updated) {
    boolean ok = restService.updateIncident(id, updated);
    if (!ok) {
      return ResponseEntity.status(404).body("Incident nicht gefunden");
    }
    return ResponseEntity.ok("Incident aktualisiert");
  }

  // Delete Incident
  @DeleteMapping("/incident/{id}")
  public ResponseEntity<?> deleteIncident(@PathVariable String id) {
    boolean ok = restService.deleteIncident(id);
    if (!ok) {
      return ResponseEntity.status(404).body("Incident nicht gefunden");
    }
    return ResponseEntity.ok("Incident gelöscht");
  }
}
