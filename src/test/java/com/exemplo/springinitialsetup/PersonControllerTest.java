package com.exemplo.springinitialsetup;

import static com.exemplo.springinitialsetup.PersonFactory.person;
import static com.exemplo.springinitialsetup.PersonFactory.phone;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.servlet.client.RestTestClient;

import com.exemplo.springinitialsetup.resources.PersonJpaRepository;
import com.exemplo.springinitialsetup.resources.entity.PersonEntity;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class PersonControllerTest {

	@Autowired
	RestTestClient client;

	@Autowired
	PersonJpaRepository repository;

	private PersonEntity john;

	@BeforeEach
	void setUp() {
		repository.deleteAll();
		john = repository.save(person().name("John Doe").email("john.doe@example.com")
			.phones(phone("11987654321", true)).build());
		repository.save(person().name("Maria Silva").email("maria.silva@example.com").build());
	}

	@Test
	void shouldReturnPerson() {
		client.get().uri("/api/person/" + john.getId())
			.exchange()
			.expectStatus().isOk()
			.expectBody()
			.jsonPath("$.name").isEqualTo("John Doe")
			.jsonPath("$.email").isEqualTo("john.doe@example.com")
			.jsonPath("$.phones.length()").isEqualTo(1)
			.jsonPath("$.phones[0].number").isEqualTo("11987654321");
	}

	@Test
	void shouldReturnNotFoundWhenPersonDoesNotExist() {
		client.get().uri("/api/person/99999")
			.exchange()
			.expectStatus().isNotFound()
			.expectBody()
			.jsonPath("$.status").isEqualTo(404)
			.jsonPath("$.errors[0].field").isEqualTo("id")
			.jsonPath("$.errors[0].message").isEqualTo("Person not found: 99999");
	}

	@Test
	void shouldReturnNotFoundAsXmlWhenPersonDoesNotExist() {
		client.get().uri("/api/person/99999")
			.accept(MediaType.APPLICATION_XML)
			.exchange()
			.expectStatus().isNotFound();
	}

	@Test
	void shouldReturnNotFoundAsCsvWhenPersonDoesNotExist() {
		client.get().uri("/api/person/99999")
			.accept(MediaType.parseMediaType("text/csv"))
			.exchange()
			.expectStatus().isNotFound();
	}

	@Test
	void shouldReturnPersonAsXml() {
		client.get().uri("/api/person/" + john.getId())
			.accept(MediaType.APPLICATION_XML)
			.exchange()
			.expectStatus().isOk()
			.expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_XML)
			.expectBody()
			.xpath("/PersonResponse/name").isEqualTo("John Doe");
	}

	@Test
	void shouldReturnPersonAsCsv() {
		client.get().uri("/api/person/" + john.getId())
			.accept(MediaType.parseMediaType("text/csv"))
			.exchange()
			.expectStatus().isOk()
			.expectHeader().contentTypeCompatibleWith(MediaType.parseMediaType("text/csv"))
			.expectBody(String.class)
			.isEqualTo("name,email\n\"John Doe\",john.doe@example.com\n");
	}

	@Test
	void shouldSearchPersonsWithQueryMethod() {
		client.method(HttpMethod.QUERY).uri("/api/person/search")
			.contentType(MediaType.APPLICATION_JSON)
			.body("{\"name\":\"maria\"}")
			.exchange()
			.expectStatus().isOk()
			.expectBody()
			.jsonPath("$.length()").isEqualTo(1)
			.jsonPath("$[0].name").isEqualTo("Maria Silva")
			.jsonPath("$[0].email").isEqualTo("maria.silva@example.com");
	}

	@Test
	void shouldReturnAllPersonsWhenFilterIsEmpty() {
		client.method(HttpMethod.QUERY).uri("/api/person/search")
			.contentType(MediaType.APPLICATION_JSON)
			.body("{}")
			.exchange()
			.expectStatus().isOk()
			.expectBody()
			.jsonPath("$.length()").isEqualTo(2)
			.jsonPath("$[0].name").isEqualTo("John Doe")
			.jsonPath("$[1].name").isEqualTo("Maria Silva");
	}

	@Test
	void shouldReturnAllPersonsWhenBodyIsMissing() {
		client.method(HttpMethod.QUERY).uri("/api/person/search")
			.exchange()
			.expectStatus().isOk()
			.expectBody()
			.jsonPath("$.length()").isEqualTo(2);
	}

}
