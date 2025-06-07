# Dokumentation
## 1. GIT
### 1.1 Branches
- Main-Branch
  - Vorzeigefähiger Stand der Software
  - stabiler, produktionsreifer Code
<br>
- Dev-Branch
  - Code, der getestet, integriert und für den nächsten Release vorbereitet wird
<br>
- Feature/*-Branch
  - enthält neue oder experimentelle Features, ohne dass sie den Rest stören

## 2. Spring-Boot Anwendung
### 2.1 Voraussetzungen
- Installation Java 21
- Erstellung einer "application-dev.properties" Datei
  - wird durch gitignore nicht gepusht **(sonst leak)**
  - Setzen folgender Variablen:
    - url (URL der ServiceNow Instanz)
    - username (Benutzer der ServiceNow Instanz)
    - password (zugehörig zum Benutzer)

### 2.2 Start der Anwendung
> ./mvnw spring-boot:run 
>
oder

Installation der Spring Boot Dashboard Erweiterung und Start darüber