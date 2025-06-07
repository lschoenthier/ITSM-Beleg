package de.itsm.beleg.controller;

import java.net.http.HttpResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import de.itsm.beleg.service.RestService;

@Controller
@RequestMapping
public class InputController {

  @Autowired
  RestService restService;

  //Status unserer Anwendung anzeigen
  @GetMapping(value = "/health")
  public ResponseEntity<String> status() {
    return ResponseEntity.ok("UP");
   // return restService.getServiceNowStatus();
  }

  //Status der ServiceNow-Instanz anzeigen
  @GetMapping(value = "/instanceStatus")
  public HttpStatusCode serviceNowStatus() {
    return restService.getServiceNowStatus();
  }


  //ToDo: Weitere Fälle Abdecken
}
