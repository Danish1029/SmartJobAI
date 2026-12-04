<div align="center">

# SmartJob AI

**A Java-first automation foundation for an AI-assisted job discovery and application platform.**

![Java 17](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk)
![Selenium](https://img.shields.io/badge/Selenium-4.43.0-43B02A?style=flat-square&logo=selenium)
![TestNG](https://img.shields.io/badge/TestNG-7.12.0-FF6C37?style=flat-square)
![Cucumber](https://img.shields.io/badge/Cucumber-7.27.2-23D96C?style=flat-square&logo=cucumber)
![Docker](https://img.shields.io/badge/Docker-Selenium_Grid-2496ED?style=flat-square&logo=docker)

</div>

## Project Vision

SmartJob AI is an in-development project intended to simplify job discovery and application management. The long-term concept is a centralized assistant that can discover relevant vacancies, analyze job descriptions against a candidate profile, identify duplicate listings and help manage application workflows.

**The current repository is primarily an automation foundation.** Full job-portal integrations, AI matching, application submission workflows and cloud/mobile services are roadmap items, not completed product capabilities.

## Current Implementation

The repository currently focuses on reusable Java browser automation infrastructure.

| Component | Current state |
|---|---|
| Java 17 and Maven project | Implemented |
| Selenium WebDriver 4.43.0 | Implemented |
| DriverFactory and DriverManager | Implemented |
| ThreadLocal WebDriver | Implemented |
| BrowserContext | Implemented |
| Chrome, Firefox and Edge configuration | Implemented |
| Cucumber BDD and TestNG integration | Implemented |
| Page Object Model | Implemented |
| Cucumber Hooks | Implemented |
| Parallel execution foundation | Implemented |
| Selenium Grid and Docker Compose setup | Implemented |
| Log4j2 logging | Implemented |
| Centralized configuration | Implemented |
| `JobListing` and `JobSearchCriteria` models | Implemented |
| `JobPortal` abstraction | Implemented |

## Planned Product Capabilities

| Planned area | Intended capability |
|---|---|
| Job discovery | Connect to supported job sources and collect relevant listings |
| Portal adapters | Add maintainable integrations for supported portals |
| Job normalization | Convert listings into a common model |
| Duplicate detection | Identify repeated vacancies |
| Candidate profile | Store skills, experience, location and preferences |
| Job matching | Compare job requirements with candidate profiles |
| AI job analysis | Summarize job descriptions and explain match factors |
| Resume management | Manage candidate resumes and versions |
| Application assistance | Help prepare application forms and answers |
| Application tracking | Record application status and outcomes |
| Backend | Add Spring Boot services and APIs |
| Persistence | Store job and application data in MySQL |
| Scheduling | Run searches in a cloud environment |
| Notifications | Notify users about relevant opportunities |
| Mobile access | Provide Android and iOS interfaces |

Portal integrations and automation must follow each platform's terms, supported APIs and access policies.

## Technology Stack

### Current repository

- Java 17
- Maven
- Selenium WebDriver 4.43.0
- TestNG 7.12.0
- Cucumber 7.27.2
- Page Object Model
- ThreadLocal WebDriver
- Selenium Grid and Docker Compose
- Log4j2 2.24.3
- Jackson 2.19.2

### Planned technologies

- Spring Boot backend
- MySQL persistence
- AI/LLM-based job description analysis
- Cloud scheduling and background processing
- Mobile application technology

These planned technologies should not be interpreted as currently integrated modules.

## Current Automation Architecture

```text
SmartJobAI
│
├── Configuration
│   └── ConfigReader
├── Driver Management
│   ├── BrowserContext
│   ├── DriverFactory
│   └── DriverManager
├── Models
│   ├── JobListing
│   └── JobSearchCriteria
├── Page Objects
│   ├── BasePage
│   └── JobSearchPage
├── Portal Abstraction
│   └── JobPortal
└── Test Automation
    ├── Hooks
    ├── TestRunner
    ├── JobSearchSteps
    └── job_search.feature
```

### Test execution flow

```text
TestNG Suite -> Cucumber Runner -> Cucumber Engine
      -> Hooks -> Step Definitions -> Page Objects
      -> DriverFactory / DriverManager
      -> Selenium WebDriver -> Local Browser or Grid
```

### Architecture notes

- **DriverFactory:** centralizes browser creation and execution-mode configuration.
- **DriverManager:** uses `ThreadLocal<WebDriver>` to maintain a separate driver reference per parallel thread.
- **BrowserContext:** keeps browser-specific execution context isolated by thread.
- **Page Object Model:** separates browser interactions from test steps.
- **Cucumber Hooks:** provide scenario-level setup and teardown, including failure handling where configured.
- **TestNG/Cucumber:** integrates scenarios through the Cucumber TestNG runner.

## Cross-Browser and Grid Execution

The automation foundation is configured for Chrome, Firefox and Microsoft Edge. Docker Compose provisions a Selenium Grid environment with a Hub and browser nodes.

```text
              TestNG / Cucumber
                     |
              Selenium Client
                     |
                Selenium Hub
                 Port 4444
                     |
             +-------+-------+
             |               |
        Chrome Node       Edge Node
```

## Project Structure

```text
SmartJobAI/
├── src/
│   ├── main/java/com/smartjobai/
│   │   ├── config/
│   │   ├── driver/
│   │   ├── models/
│   │   ├── pages/
│   │   └── portals/
│   ├── main/resources/
│   │   ├── config.properties
│   │   └── log4j2.xml
│   └── test/
│       ├── java/com/smartjobai/
│       │   ├── hooks/
│       │   ├── runners/
│       │   └── stepdefinitions/
│       └── resources/features/
├── docker-compose.yml
├── pom.xml
├── testng.xml
├── testng-grid.xml
└── README.md
```

## Getting Started

**Prerequisites:** JDK 17+, Maven 3.9+, Git, browser(s) and Docker Desktop for Grid execution.

```bash
git clone https://github.com/Danish1029/SmartJobAI.git
cd SmartJobAI
mvn clean compile
```

### Run local tests

```bash
mvn clean test
```

### Start Selenium Grid

```bash
docker compose up -d
docker compose ps
```

Grid console: `http://localhost:4444`

### Run the Grid suite

```bash
mvn clean test -DsuiteXmlFile=testng-grid.xml -DexecutionMode=remote -DgridUrl=http://localhost:4444
```

### Stop Grid

```bash
docker compose down
```

Confirm the exact Maven property names in the current project configuration if your local branch uses different names.

## Configuration

Execution settings are maintained in `src/main/resources/config.properties`.

```properties
browser=chrome
url=https://www.google.com
executionMode=local
gridUrl=http://localhost:4444
headless=false
explicitWait=15
```

System properties can override configuration values where supported by the framework.

## Development Roadmap

1. **Automation foundation:** Java, Selenium, TestNG, Cucumber, POM, ThreadLocal and Grid.
2. **Job-source integration:** supported portal adapters, listing extraction and normalization.
3. **Job intelligence:** candidate profiles, resume processing, job-description analysis and relevance scoring.
4. **Application management:** application assistance, status tracking and outcome verification.
5. **Backend and cloud:** Spring Boot APIs, persistence, secure credentials and scheduled execution.
6. **Mobile experience:** Android/iOS access, application history and notifications.

## Security and Responsible Automation

- Respect the terms of service, access policies and rate limits of external platforms.
- Prefer official APIs and explicitly authorized integration methods.
- Do not bypass CAPTCHA, OTP, MFA or other access controls.
- Protect candidate personal information and credentials.
- Never invent candidate skills, experience, employment history or application answers.
- Require user review for uncertain application responses and final submission.
- Verify outcomes before recording an application as submitted.

## Project Status

**Status: Active Development**

The current repository provides the Java browser-automation foundation, Cucumber and TestNG integration, browser management, cross-browser configuration and Docker-based Selenium Grid setup.

Job-portal connectors, AI matching, application workflows, Spring Boot services, persistent application tracking, cloud scheduling and mobile applications remain planned development.

## Author

**Danish Akhtar Ansari** · Automation Test Engineer

[GitHub](https://github.com/Danish1029) · [LinkedIn](https://www.linkedin.com/in/danish-akhtar-ansari-mob917004033922/)
