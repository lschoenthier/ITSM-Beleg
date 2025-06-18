package de.itsm.beleg.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.itsm.beleg.model.ServiceNowIncident;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.List;

@Service
public class RestService {

  // Laden der Daten erstmal aus "application-dev.properties"
  @Value("${url}")
  private String url;

  @Value("${servicenow.username}")
  private String username;

  @Value("${servicenow.password}")
  private String password;

  // ToDo: Authentication einbauen (Basic Auth) z.B. über Interceptor
  public HttpStatusCode getServiceNowStatus() {
    String uri = url + "/api/now/table/incident";

    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth(username, password);

    // Debug
    System.out.println("Using username: " + username);

    HttpEntity<Void> request = new HttpEntity<>(headers);
    RestTemplate restTemplate = new RestTemplate();

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);
    return response.getStatusCode();
  }

  public String createIncident(ServiceNowIncident request) {
    String uri = url + "/api/now/table/incident";

    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth(username, password);
    headers.setContentType(MediaType.APPLICATION_JSON);

    HttpEntity<ServiceNowIncident> entity = new HttpEntity<>(request, headers);
    RestTemplate restTemplate = new RestTemplate();

    ResponseEntity<String> response = restTemplate.postForEntity(uri, entity, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        String number = root.path("result").path("number").asText();
        return number;
      } catch (Exception e) {
        throw new RuntimeException("Fehler beim Parsen der Antwort", e);
      }
    } else {
      throw new RuntimeException("ServiceNow Error: " + response.getStatusCode());
    }
  }

  public List<ServiceNowIncident> getAllIncidents() {
    String uri = url + "/api/now/table/incident?sysparm_fields=sys_id,short_description,description,state,opened_at";

    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth(username, password);

    HttpEntity<Void> request = new HttpEntity<>(headers);
    RestTemplate restTemplate = new RestTemplate();

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        JsonNode resultArray = root.path("result");

        List<ServiceNowIncident> list = new ArrayList<>();

        for (JsonNode node : resultArray) {
          ServiceNowIncident i = new ServiceNowIncident();
          i.setNumber(node.path("sys_id").asText());
          i.setShortDescription(node.path("short_description").asText());
          i.setDescription(node.path("description").asText());
          i.setState(node.path("state").asText());
          i.setOpened_at(node.path("opened_at").asText());
          list.add(i);
        }

        return list;
      } catch (Exception e) {
        throw new RuntimeException("Fehler beim Parsen", e);
      }
    } else {
      throw new RuntimeException("Fehler bei der Anfrage: " + response.getStatusCode());
    }
  }

  public List<ServiceNowIncident> getIncidentsByDate(String date) {
    String uri = url + "/api/now/table/incident?sysparm_query=opened_atSTARTSWITH" + date + "&sysparm_fields=sys_id,short_description,description,state,opened_at";

    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth(username, password);
    HttpEntity<Void> request = new HttpEntity<>(headers);

    RestTemplate restTemplate = new RestTemplate();
    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        JsonNode resultArray = root.path("result");

        List<ServiceNowIncident> list = new ArrayList<>();

        for (JsonNode node : resultArray) {
          ServiceNowIncident i = new ServiceNowIncident();
          i.setNumber(node.path("sys_id").asText());
          i.setShortDescription(node.path("short_description").asText());
          i.setDescription(node.path("description").asText());
          i.setState(node.path("state").asText());
          i.setOpened_at(node.path("opened_at").asText());
          list.add(i);
        }

        return list;
      } catch (Exception e) {
        throw new RuntimeException("Fehler beim Parsen", e);
      }
    } else {
      throw new RuntimeException("Fehler bei der Anfrage: " + response.getStatusCode());
    }
  }

  public List<ServiceNowIncident> getIncidentsByState(String state) {
    String uri = url + "/api/now/table/incident?sysparm_query=state=" + state + "&sysparm_fields=sys_id,short_description,description,state,opened_at";

    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth(username, password);
    HttpEntity<Void> request = new HttpEntity<>(headers);

    RestTemplate restTemplate = new RestTemplate();
    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        JsonNode resultArray = root.path("result");

        List<ServiceNowIncident> list = new ArrayList<>();

        for (JsonNode node : resultArray) {
          ServiceNowIncident i = new ServiceNowIncident();
          i.setNumber(node.path("sys_id").asText());
          i.setShortDescription(node.path("short_description").asText());
          i.setDescription(node.path("description").asText());
          i.setState(node.path("state").asText());
          i.setOpened_at(node.path("opened_at").asText());
          list.add(i);
        }

        return list;
      } catch (Exception e) {
        throw new RuntimeException("Fehler beim Parsen", e);
      }
    } else {
      throw new RuntimeException("Fehler bei der Anfrage: " + response.getStatusCode());
    }
  }

  public ServiceNowIncident getIncidentByNumber(String number) {
    String uri = url + "/api/now/table/incident?sysparm_query=number=" + number + "&sysparm_fields=sys_id,short_description,description,state,opened_at";

    System.out.println(uri);

    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth(username, password);
    HttpEntity<Void> request = new HttpEntity<>(headers);
    RestTemplate restTemplate = new RestTemplate();

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode resultArray = mapper.readTree(response.getBody()).path("result");

        if (resultArray.isArray() && resultArray.isEmpty()) {
          JsonNode node = resultArray.get(0);
          ServiceNowIncident incident = new ServiceNowIncident();
          incident.setNumber(node.path("sys_id").asText());
          incident.setShortDescription(node.path("short_description").asText());
          incident.setDescription(node.path("description").asText());
          incident.setState(node.path("state").asText());
          incident.setOpened_at(node.path("opened_at").asText());
          return incident;
        } else {
          return null;
        }

      } catch (Exception e) {
        throw new RuntimeException("Fehler beim Parsen der Antwort", e);
      }
    } else {
      throw new RuntimeException("Fehler bei Anfrage: " + response.getStatusCode());
    }
  }





}


