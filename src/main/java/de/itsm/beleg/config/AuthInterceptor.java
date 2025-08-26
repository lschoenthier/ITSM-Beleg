package de.itsm.beleg.config;

import org.apache.hc.core5.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class AuthInterceptor implements ClientHttpRequestInterceptor {

  @Value("${servicenow.username}")
  private String username;

  @Value("${servicenow.password}")
  private String password;

  @Override
  public ClientHttpResponse intercept(
          HttpRequest request,
          byte[] body,
          ClientHttpRequestExecution execution) throws IOException {
    String plainCreds = username + ":" + password;
    String base64Creds = Base64.getEncoder()
            .encodeToString(plainCreds.getBytes(StandardCharsets.UTF_8));

    request.getHeaders().add(HttpHeaders.AUTHORIZATION, "Basic " + base64Creds);

    return execution.execute(request, body);
  }
}
