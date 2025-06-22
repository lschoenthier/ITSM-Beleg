package de.itsm.beleg.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class RestTemplateConfig {
  @Autowired
  private AuthInterceptor authInterceptor;

  @Bean
  public RestTemplate restTemplate() {
    RestTemplate restTemplate = new RestTemplate(new HttpComponentsClientHttpRequestFactory());
    List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>();
    interceptors.add(authInterceptor);
    restTemplate.setInterceptors(interceptors);
    return restTemplate;
  }
}
