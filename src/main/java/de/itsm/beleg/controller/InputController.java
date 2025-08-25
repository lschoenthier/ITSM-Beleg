package de.itsm.beleg.controller;

import de.itsm.beleg.model.Incident;
import de.itsm.beleg.service.RestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/input")
public class InputController {

  @Autowired
  private RestService restService;

  @GetMapping("/status")
  public String checkStatus(Model model) {
    HttpStatusCode status = restService.getServiceNowStatus();
    model.addAttribute("status", status.value());
    return "status";
  }

  @GetMapping("/all")
  public String getAllIncidents(Model model) {
    List<Incident> incidents = restService.getAllIncidents();
    model.addAttribute("incidents", incidents);
    return "incident-list";
  }

  @GetMapping("/{id}")
  public String getIncidentById(@PathVariable String id, Model model) {
    Incident incident = restService.getIncidentById(id);
    model.addAttribute("incident", incident);
    return "incident-detail";
  }

  @GetMapping("/state/{state}")
  public String getIncidentsByState(@PathVariable String state, Model model) {
    List<Incident> incidents = restService.getIncidentsByState(state);
    model.addAttribute("incidents", incidents);
    return "incident-list";
  }

  @GetMapping("/date/{date}")
  public String getIncidentsByDate(@PathVariable String date, Model model) {
    List<Incident> incidents = restService.getIncidentsByDate(date);
    model.addAttribute("incidents", incidents);
    return "incident-list";
  }

  @PostMapping("/create")
  public String createIncident(@ModelAttribute Incident newIncident, Model model) {
    Incident created = restService.createIncident(newIncident);
    model.addAttribute("incident", created);
    return "incident-detail";
  }

  @PostMapping("/update/{id}")
  public String updateIncident(@PathVariable String id,
                               @ModelAttribute Incident updatedIncident,
                               Model model) {
    Incident updated = restService.updateIncident(id, updatedIncident);
    model.addAttribute("incident", updated);
    return "incident-detail";
  }

  @PostMapping("/delete/{id}")
  public String deleteIncident(@PathVariable String id) {
    restService.deleteIncident(id);
    return "redirect:/input/all";
  }
}
