# spring-initial-setup

Projeto base de Spring Boot 4 com Java 21, pronto para ser desenvolvido dentro de um **Dev Container** no VS Code. Todo o ambiente (JDK, Maven, Gradle, extensões do VS Code e Claude Code) é criado automaticamente no container, então você não precisa instalar Java nem Maven na sua máquina.

## Pré-requisitos

Na sua máquina (host) você precisa de:

1. **Docker**: Docker Desktop (Windows/macOS) ou Docker Engine (Linux). Ele precisa estar rodando.
2. **VS Code**.
3. A extensão **Dev Containers** (`ms-vscode-remote.remote-containers`).
4. Os arquivos `~/.claude/` e `~/.claude.json` no seu diretório home. O container monta esses dois caminhos para compartilhar a configuração e o login do Claude Code. Se eles não existirem, o container não sobe. Para criá-los vazios:

   ```bash
   mkdir -p ~/.claude
   [ -f ~/.claude.json ] || echo '{}' > ~/.claude.json
   ```

> **Windows:** use o Docker Desktop com o backend WSL 2 e clone o projeto dentro do sistema de arquivos do WSL (ex.: `~/workspace`). Fica bem mais rápido do que em `C:\`.

## Abrindo o projeto no Dev Container

1. Clone o repositório e abra a pasta no VS Code:

   ```bash
   git clone <url-do-repositorio>
   cd spring-initial-setup
   code .
   ```

2. O VS Code detecta a pasta `.devcontainer` e mostra a notificação **"Reopen in Container"**. Clique nela.
   Se a notificação não aparecer, abra a paleta de comandos (`Ctrl+Shift+P` / `Cmd+Shift+P`) e execute **Dev Containers: Reopen in Container**.

3. Na primeira vez o VS Code baixa a imagem e instala as features, o que leva alguns minutos. Para acompanhar, clique em **"Show Log"** na notificação do canto inferior direito.

4. Quando terminar, o canto inferior esquerdo do VS Code mostra **"Dev Container: Java 21 (Spring Boot) Setup"**. A partir daí o terminal, o build e o debug rodam dentro do container.

Nas próximas vezes, basta abrir o projeto e escolher *Reopen in Container* de novo, ou abrir pelo menu **File > Open Recent**, onde ele aparece marcado como `[Dev Container]`.

## O que vem configurado no container

| Item | Detalhe |
|---|---|
| Imagem base | `mcr.microsoft.com/devcontainers/java:21-bookworm` |
| JDK | Java 21 (`/usr/lib/jvm/msopenjdk-current`) |
| Build | Maven e Gradle |
| Extensões | Java Extension Pack, Spring Boot Extension Pack, Gradle, XML, YAML, EditorConfig e Claude Code |
| Porta | `8080` redirecionada automaticamente para o host |
| Cache | `~/.m2` e `~/.gradle` ficam em volumes Docker (`devcontainer-m2-cache` e `devcontainer-gradle-cache`). As dependências não são baixadas de novo quando o container é recriado |
| Claude Code | CLI instalada, usando o `~/.claude` e o `~/.claude.json` do host |

A configuração completa está em [.devcontainer/devcontainer.json](.devcontainer/devcontainer.json).

## Rodando a aplicação

### Pelo VS Code (com debug)

1. Abra a aba **Run and Debug** (`Ctrl+Shift+D`).
2. Selecione **"Spring Boot - Application"**, definida em [.vscode/launch.json](.vscode/launch.json).
3. Pressione `F5`.

Também é possível usar o painel **Spring Boot Dashboard** na barra lateral.

### Pelo terminal do container

```bash
mvn spring-boot:run
```

Com a aplicação no ar, acesse <http://localhost:8080> no navegador do host. O VS Code avisa quando a porta é redirecionada, e ela aparece na aba **Ports**.

O projeto inclui o `spring-boot-devtools`, então a aplicação reinicia sozinha quando as classes são recompiladas.

## Testes

```bash
mvn test
```

Também dá para rodar os testes pela aba **Testing** (ícone de frasco) do VS Code.

Os testes usam um banco próprio, o `springdb_test`, e criam os dados com a `PersonFactory`. O seed (`seed-dev.sql`) só roda na aplicação.

O `springdb_test` é criado junto com o volume do Postgres. Se o seu volume já existia, crie o banco uma vez, a partir do host:

```bash
docker exec spring-initial-setup_devcontainer-db-1 createdb -U postgres springdb_test
```

### Testes de integração com Cucumber

Os cenários ficam em `src/test/resources/features/**/*.feature`. Eles rodam contra a aplicação inteira, que sobe numa porta aleatória.

| Arquivo | Papel |
|---|---|
| `features/person/save_person.feature` | cenários em Gherkin |
| `cucumber/CucumberTest.java` | runner (`@Suite`): é ele que o Maven e o VS Code executam |
| `cucumber/CucumberSpringConfiguration.java` | sobe o Spring Boot para os cenários (profile `cucumber`) |
| `cucumber/steps/*Steps.java` | implementação dos passos |
| `src/test/resources/junit-platform.properties` | plugins e relatórios do Cucumber |

Pelo terminal:

```bash
mvn test -Dtest=CucumberTest -Dsurefire.failIfNoSpecifiedTests=false                      # todos os cenários
mvn test -Dtest=CucumberTest -Dsurefire.failIfNoSpecifiedTests=false \
    -Dcucumber.features=src/test/resources/features/person/save_person.feature:7       # só o cenário da linha 7
mvn test -Dtest=CucumberTest -Dsurefire.failIfNoSpecifiedTests=false -Dcucumber.filter.tags="@person"
```

O relatório HTML fica em `target/cucumber-reports/cucumber.html`.

No VS Code:

- A extensão **Cucumber** (`CucumberOpen.cucumber-official`) dá autocomplete dos passos, `F12` para ir do passo até o método Java e sublinha os passos que ainda não têm implementação.
- **Terminal > Run Task** (`Ctrl+Shift+P` > *Tasks: Run Task*) tem as tarefas *Cucumber: todos os cenários*, *feature atual*, *cenário na linha do cursor* e *por tag*. Com um `.feature` aberto, `Ctrl+Shift+P` > *Tasks: Run Test Task* roda a feature atual.
- **Debug:** coloque breakpoints nos steps, abra o `.feature` e rode **"Cucumber - Debug feature atual"** na aba Run and Debug (`F5`).
- A classe `CucumberTest` também aparece na aba **Testing**.

Para criar um passo novo, escreva a frase no `.feature` e rode. O Cucumber falha mostrando o esqueleto do método, pronto para colar na classe de steps.

## Build

```bash
mvn clean package
java -jar target/spring-initial-setup-0.0.1-SNAPSHOT.jar
```

## Alterando o ambiente

Depois de editar o `.devcontainer/devcontainer.json` (por exemplo, para adicionar uma extensão ou uma feature), aplique a mudança com:

- **Dev Containers: Rebuild Container**: recria o container com a nova configuração.
- **Dev Containers: Rebuild Without Cache**: recria do zero, ignorando o cache do Docker.

Os volumes do Maven e do Gradle continuam existindo depois do rebuild. Para apagá-los:

```bash
docker volume rm devcontainer-m2-cache devcontainer-gradle-cache
```

## Problemas comuns

- **O container não sobe e o erro cita um mount de `.claude` ou `.claude.json`:** crie esses arquivos no host (veja os [Pré-requisitos](#pré-requisitos)).
- **"Cannot connect to the Docker daemon":** o Docker não está rodando no host.
- **A porta 8080 já está em uso:** outro processo no host está usando a porta. Encerre esse processo ou mude a porta com `server.port` em [application.yml](src/main/resources/application.yml).
- **O Java não é reconhecido pelo VS Code:** rode **Java: Clean Java Language Server Workspace** pela paleta de comandos e recarregue a janela.

## Estrutura

```
.devcontainer/      configuração do Dev Container
.vscode/            configuração de execução/debug
src/main/java/      código da aplicação
src/main/resources/ application.yml
src/test/java/      testes
pom.xml             dependências e build (Maven)
```




