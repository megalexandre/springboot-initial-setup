# Cronograma de estudos — Spring

## 1. Fundamentos (a base de tudo)

- **IoC e Injeção de Dependência:** o que é um bean e como o Spring cria e entrega objetos. Prefira injeção por construtor, como você já faz no `PersonController`.
- **Estereótipos:** `@Component`, `@Service`, `@Repository`, `@Controller` e `@Configuration` com `@Bean`.
- **Ciclo de vida e escopos:** singleton (padrão), prototype e request.
- **Configuração:** `application.properties`/`yml`, `@Value`, `@ConfigurationProperties` e profiles (dev, test, prod).

## 2. Spring Boot

- **Auto-configuration:** como o Boot configura coisas sozinho com base no classpath. Foi isso que fez o XML funcionar só com a dependência.
- **Starters:** `spring-boot-starter-webmvc`, `-data-jpa`, `-security` e outros.
- **Actuator:** health checks, métricas e monitoramento.

## 3. Web / APIs REST

- **Tratamento de erros:** `@RestControllerAdvice`, `@ExceptionHandler` e `ProblemDetail` (RFC 9457).

## 4. Persistência

- **Transações:** `@Transactional`, propagação e rollback.
- **Relacionamentos:** `@OneToMany` e `@ManyToOne`, lazy vs eager e o problema do N+1.
- **Spring Data JPA:** entidades, repositórios e query methods (`findByEmail`).
- **Paginação e ordenação:** `Pageable`.

## 5. Testes

- **Testes unitários** com JUnit 5 e Mockito.
- **Slices:** `@WebMvcTest`, `@DataJpaTest`.
- **Integração:** `@SpringBootTest`, como o seu `PersonControllerTest`.
- **Testcontainers:** um banco real em Docker durante os testes.

## 6. Segurança

- **Spring Security:** filter chain, autenticação vs autorização.
- **JWT** e **OAuth2/OIDC** (Resource Server).
- CORS, CSRF e senhas com BCrypt.

## 7. Tópicos avançados

- **AOP:** como `@Transactional` e `@Cacheable` funcionam por baixo, com proxies.
- **Cache:** `@Cacheable`, Redis.
- **Mensageria:** Kafka, RabbitMQ.
- **Clientes HTTP:** `RestClient` e HTTP Interfaces (`@HttpExchange`).
- **Assíncrono:** `@Async`, `@Scheduled` e virtual threads (Java 21+).
- **Reativo:** WebFlux. Estude só depois de dominar o MVC.
- **Observabilidade:** Micrometer, tracing e logs estruturados.
- **Microsserviços:** Spring Cloud (Gateway, Config, Resilience4j).
- **Deploy:** Docker, imagens nativas com GraalVM.
