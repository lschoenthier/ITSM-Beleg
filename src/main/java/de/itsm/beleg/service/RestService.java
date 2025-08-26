package de.itsm.beleg.service;

import de.itsm.beleg.model.Incident;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.List;

@Service
public class RestService {

  @Value("${url}")
  private String url;

  // ToDo: Authentication einbauen (Basic Auth) z.B. über Interceptor
  public HttpStatusCode getServiceNowStatus(){
      String uri = url+"/api/now/cimodel/cmdbciclasses";
      RestTemplate restTemplate = new RestTemplate();
      ResponseEntity<String> result = restTemplate.getForEntity(uri, String.class);
      return result.getStatusCode();
  }

  // ToDo: Zu Entwicklungszwecken nur eine lokale Liste, später dann zu ServiceNow senden
  private final List<Incident> incidentList = new ArrayList<>();

  public void addIncident(Incident incident) {
      incidentList.add(incident);
  }

  public List<Incident> getAllIncidents() {
      return incidentList;
  }

  public List<Incident> getIncidentsByDate(String date) {
      return incidentList.stream()
              .filter(i -> date.equals(i.getDate()))
              .toList();
  }

    public List<Incident> getIncidentsByState(String state) {
        return incidentList.stream()
                .filter(i -> state.equalsIgnoreCase(i.getState()))
                .toList();
    }

    public Incident getIncidentById(String id) {
        return incidentList.stream()
                .filter(i -> id.equals(i.getId()))
                .findFirst()
                .orElse(null);
    }

    public boolean updateIncident(String id, Incident updated) {
        for (int i = 0; i < incidentList.size(); i++) {
            if (id.equals(incidentList.get(i).getId())) {
                incidentList.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public boolean deleteIncident(String id) {
        return incidentList.removeIf(i -> id.equals(i.getId()));
    }
}
