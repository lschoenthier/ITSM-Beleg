package de.itsm.beleg;

import de.itsm.beleg.service.RestService;
import org.junit.jupiter.api.Test;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RestServiceTest {

  @Test
  void testGetServiceNowStatus_ok() {
    RestTemplate mockTemplate = mock(RestTemplate.class);
    RestService service = new RestService(mockTemplate, "http://dummy.url");

    ResponseEntity<String> dummyResponse =
            new ResponseEntity<>("{}", HttpStatus.OK);

    when(mockTemplate.exchange(
            anyString(),
            eq(HttpMethod.GET),
            any(),
            eq(String.class))
    ).thenReturn(dummyResponse);

    HttpStatusCode status = service.getServiceNowStatus();
    assertEquals(HttpStatus.OK, status);
  }

  @Test
  void testGetServiceNowStatus_exception() {
    RestTemplate mockTemplate = mock(RestTemplate.class);
    RestService service = new RestService(mockTemplate, "http://dummy.url");

    when(mockTemplate.exchange(anyString(), eq(HttpMethod.GET), any(), eq(String.class)))
            .thenThrow(new RuntimeException("Connection failed"));

    assertThrows(RuntimeException.class, service::getServiceNowStatus);
  }
}
