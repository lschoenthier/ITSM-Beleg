package de.itsm.beleg;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.test.mock.mockito.MockBean;

import de.itsm.beleg.service.RestService;

@SpringBootTest
@ActiveProfiles("test")
class BelegApplicationTests {

	@MockBean
	private RestService restService;

	@Test
	void contextLoads() {

	}
}
