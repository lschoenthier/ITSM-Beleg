package de.itsm.beleg.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RestService {

  @Value("${url}")
  private String url;

  //ToDo: Authentication einbauen (Basic Auth) z.B. über Interceptor
  public HttpStatusCode getServiceNowStatus(){
      String uri = url+"/api/now/cimodel/cmdbciclasses";
      RestTemplate restTemplate = new RestTemplate();
      ResponseEntity<String> result = restTemplate.getForEntity(uri, String.class);
      return result.getStatusCode();
  }
}
