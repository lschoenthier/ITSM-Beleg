package de.itsm.beleg.controller;

import de.itsm.beleg.model.ServiceNowIncident;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import de.itsm.beleg.service.RestService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class InputController {

  @Autowired
  RestService restService;

  @Value("${version}")
  private String version;

  // Für Kubernetes Abfrage
  @GetMapping("/info")
  public Map<String, String> info() {
      Map<String, String> payload = new HashMap<>();
      payload.put("API", version);
      payload.put("Host", System.getenv("HOSTNAME"));
      return payload;
  }

  // Status unserer Anwendung anzeigen
  @GetMapping(value = "/health")
  public ResponseEntity<String> status() {
    return ResponseEntity.ok("UP");
    // return restService.getServiceNowStatus();
  }

  // Status der ServiceNow-Instanz anzeigen
  @GetMapping(value = "/instanceStatus")
  public ResponseEntity<String> serviceNowStatus() {
    HttpStatusCode status = restService.getServiceNowStatus();
    return ResponseEntity.status(status).body("ServiceNow antwortet mit: " + status);
  }

  // Create Incident
  @PostMapping("/incident")
  public ResponseEntity<?> createIncident(@RequestBody ServiceNowIncident request) {
    String response = restService.createIncident(request);
    return ResponseEntity.ok("Incident erfolgreich erstellt: " + response);
  }

  // List All Incidents
  @GetMapping("/incidents")
  public ResponseEntity<List<ServiceNowIncident>> getAllIncidents() {
    List<ServiceNowIncident> list = restService.getAllIncidents();
    return ResponseEntity.ok(list);
  }

  // Incidents by Date
  /*
  @GetMapping("/incidents/byDate")
  public ResponseEntity<List<ServiceNowIncident>> getIncidentsByDate(@RequestParam String date) {
    List<ServiceNowIncident> result = restService.getIncidentsByDate(date);
    return ResponseEntity.ok(result);
  }
  */
  @GetMapping("/incidents/byDate")
  public ResponseEntity<List<ServiceNowIncident>> getIncidentsByDate() {
    List<ServiceNowIncident> result = restService.getIncidentsByDate();
    return ResponseEntity.ok(result);
  }

  // Incidents by State
  @GetMapping("/incidents/byState")
  public ResponseEntity<List<ServiceNowIncident>> getIncidentsByState(@RequestParam String state) {
    List<ServiceNowIncident> result = restService.getIncidentsByState(state);
    return ResponseEntity.ok(result);
  }

  // Incident by Number
  @GetMapping("/incident/{number}")
  public ResponseEntity<?> getIncidentByNumber(@PathVariable String number) {
    ServiceNowIncident incident = restService.getIncidentByNumber(number);
    if (incident != null) {
      return ResponseEntity.ok(incident);
    } else {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Incident nicht gefunden");
    }
  }

  // Change Incident
  @PatchMapping("/incident/{number}")
  public ResponseEntity<?> updateIncident(@PathVariable String number, @RequestBody Map<String, Object> updates) {
    boolean success = restService.updateIncident(number, updates);
    if (success) {
      return ResponseEntity.ok("Incident aktualisiert");
    } else {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Incident nicht gefunden");
    }
  }

  // Delete Incident
  @DeleteMapping("/incident/{number}")
  public ResponseEntity<?> deleteIncident(@PathVariable String number) {
    boolean success = restService.deleteIncident(number);
    if (success) {
      return ResponseEntity.ok("Incident gelöscht");
    } else {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Incident nicht gefunden");
    }
  }


}
