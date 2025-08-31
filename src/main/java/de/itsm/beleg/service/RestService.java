package de.itsm.beleg.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.itsm.beleg.model.ServiceNowIncident;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class RestService {

  private final RestTemplate restTemplate;
  private final String url;

  @Autowired
  public RestService(RestTemplate restTemplate, @Value("${url}") String url) {
    this.restTemplate = restTemplate;
    this.url = url;
  }

  public HttpStatusCode getServiceNowStatus() {
    String uri = url + "/api/now/table/incident";

    HttpEntity<Void> request = (HttpEntity<Void>) HttpEntity.EMPTY;

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);
    return response.getStatusCode();
  }

  public String createIncident(ServiceNowIncident request) {
    String uri = url + "/api/now/table/incident";

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<ServiceNowIncident> entity = new HttpEntity<>(request, headers);

    ResponseEntity<String> response = restTemplate.postForEntity(uri, entity, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        return root.path("result").path("number").asText();
      } catch (Exception e) {
        throw new RuntimeException("Fehler beim Parsen der Antwort", e);
      }
    } else {
      throw new RuntimeException("ServiceNow Error: " + response.getStatusCode());
    }
  }

  public List<ServiceNowIncident> getAllIncidents() {
    String uri = url + "/api/now/table/incident?sysparm_fields=number,short_description,description,state,opened_at";

    HttpEntity<Void> request = (HttpEntity<Void>) HttpEntity.EMPTY;

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        JsonNode resultArray = root.path("result");

        List<ServiceNowIncident> list = new ArrayList<>();

        for (JsonNode node : resultArray) {
          list.add(mapJsonToIncident(node));
        }

        return list;
      } catch (Exception e) {
        throw new RuntimeException("Fehler beim Parsen", e);
      }
    } else {
      throw new RuntimeException("Fehler bei der Anfrage: " + response.getStatusCode());
    }
  }

  /*
  public List<ServiceNowIncident> getIncidentsByDate(String date) {
    String uri = url + "/api/now/table/incident?sysparm_query=opened_atSTARTSWITH" + date + "&sysparm_fields=number,short_description,description,state,opened_at";

    HttpEntity<Void> request = (HttpEntity<Void>) HttpEntity.EMPTY;

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        JsonNode resultArray = root.path("result");

        List<ServiceNowIncident> list = new ArrayList<>();

        for (JsonNode node : resultArray) {
          list.add(mapJsonToIncident(node));
        }

        return list;
      } catch (Exception e) {
        throw new RuntimeException("Fehler beim Parsen", e);
      }
    } else {
      throw new RuntimeException("Fehler bei der Anfrage: " + response.getStatusCode());
    }
  }
  */

  public List<ServiceNowIncident> getIncidentsByDate() {
    ZonedDateTime now = ZonedDateTime.now(ZoneOffset.UTC);
    ZonedDateTime start = now.minusDays(1).toLocalDate().atStartOfDay(ZoneOffset.UTC);

    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    String startStr = fmt.format(start);
    String endStr = fmt.format(now);

    String query = "opened_at>=" + startStr + "^opened_at<=" + endStr;

    URI uri = UriComponentsBuilder
            .fromHttpUrl(url + "/api/now/table/incident")
            .queryParam("sysparm_query", query)
            .queryParam("sysparm_fields", "number,short_description,description,state,opened_at")
            .build()
            .toUri();

    HttpEntity<Void> request = (HttpEntity<Void>) HttpEntity.EMPTY;
    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);
    if (!response.getStatusCode().is2xxSuccessful()) {
      throw new RuntimeException("Fehler bei der Anfrage: " + response.getStatusCode());
    }

    try {
      ObjectMapper mapper = new ObjectMapper();
      JsonNode root = mapper.readTree(response.getBody());
      JsonNode resultArray = root.path("result");
      List<ServiceNowIncident> list = new ArrayList<>();
      for (JsonNode node : resultArray) list.add(mapJsonToIncident(node));
      return list;
    } catch (Exception e) {
      throw new RuntimeException("Fehler beim Parsen", e);
    }
  }

  public List<ServiceNowIncident> getIncidentsByState(String state) {
    String uri = url + "/api/now/table/incident?sysparm_query=state=" + state + "&sysparm_fields=number,short_description,description,state,opened_at";

    HttpEntity<Void> request = (HttpEntity<Void>) HttpEntity.EMPTY;

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        JsonNode resultArray = root.path("result");

        List<ServiceNowIncident> list = new ArrayList<>();

        for (JsonNode node : resultArray) {
          list.add(mapJsonToIncident(node));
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
    String uri = url + "/api/now/table/incident?sysparm_query=number=" + number + "&sysparm_fields=number,short_description,description,state,opened_at";

    HttpEntity<Void> request = (HttpEntity<Void>) HttpEntity.EMPTY;

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode resultArray = mapper.readTree(response.getBody()).path("result");

        if (resultArray.isArray() && !resultArray.isEmpty()) {
          JsonNode node = resultArray.get(0);
          ServiceNowIncident incident = new ServiceNowIncident();
          incident.setNumber(node.path("number").asText());
          incident.setShortDescription(node.path("short_description").asText());
          incident.setDescription(node.path("description").asText());
          incident.setState(node.path("state").asText());
          incident.setOpenedAt(node.path("opened_at").asText());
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

  public boolean updateIncident(String number, Map<String, Object> updates) {
    try {
      String sysId = getSysIdByNumber(number);
      if (sysId == null) return false;

     String uri = url + "/api/now/table/incident/" + sysId;

      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      HttpEntity<Map<String, Object>> updateRequest = new HttpEntity<>(updates, headers);

      ResponseEntity<String> updateResponse = restTemplate.exchange(
              uri,
              HttpMethod.PATCH,
              updateRequest,
              String.class
      );

      return updateResponse.getStatusCode().is2xxSuccessful();
    } catch (Exception e) {
      throw new RuntimeException("Fehler beim Update", e);
    }
  }

  public boolean deleteIncident(String number) {
    String sysId = getSysIdByNumber(number);
    if (sysId == null) return false;

    String uri = url + "/api/now/table/incident/" + sysId;

    HttpEntity<Void> request = (HttpEntity<Void>) HttpEntity.EMPTY;

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.DELETE, request, String.class);
    return response.getStatusCode().is2xxSuccessful();
  }


  // Hilfsfunktionen
  public String getSysIdByNumber(String number) {
    String uri = url + "/api/now/table/incident?sysparm_query=number=" + number + "&sysparm_fields=sys_id";

    HttpEntity<Void> request = (HttpEntity<Void>) HttpEntity.EMPTY;

    ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, request, String.class);

    if (response.getStatusCode().is2xxSuccessful()) {
      try {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode result = mapper.readTree(response.getBody()).path("result");
        if (result.isArray() && !result.isEmpty()) {
          return result.get(0).path("sys_id").asText();
        }
      } catch (Exception e) {
        throw new RuntimeException("Fehler beim Parsen der Antwort", e);
      }
    }

    return null;
  }

  private ServiceNowIncident mapJsonToIncident(JsonNode node) {
    ServiceNowIncident i = new ServiceNowIncident();
    i.setNumber(node.path("number").asText());
    i.setShortDescription(node.path("short_description").asText());
    i.setDescription(node.path("description").asText());
    i.setState(node.path("state").asText());
    i.setOpenedAt(node.path("opened_at").asText());
    return i;
  }
}


