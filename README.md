# 🚀 SmartJob AI
### Intelligent Job Discovery, Matching & Application Automation Platform

**SmartJob AI** is an ambitious AI-powered job discovery and application automation platform designed to simplify and streamline the job search process.

The long-term vision is to build a cloud-based intelligent assistant that searches across multiple job portals, analyzes job descriptions, identifies relevant opportunities, evaluates candidate-job compatibility, and assists with application workflows through a centralized platform.

The project is being developed using a Java-first automation architecture, with Selenium WebDriver, Cucumber BDD, TestNG, Selenium Grid, Docker, and AI-powered capabilities planned for future development.

---

## 🎯 Project Vision

Job seekers often spend significant time searching multiple job portals, comparing job descriptions, checking eligibility, filling application forms, and tracking application statuses.

SmartJob AI aims to bring these activities together into one intelligent platform.

### Target Capabilities

- Multi-portal job discovery.
- Intelligent job matching based on candidate profiles.
- Automated job description analysis.
- Duplicate job detection.
- Resume and candidate profile management.
- AI-assisted application form completion.
- Application status tracking.
- Cloud-based scheduled job searches.
- Centralized dashboard and mobile access.
- Notifications for relevant job opportunities.

**Long-term objective:** Build an intelligent job-search assistant that can operate independently in the cloud without requiring the user's computer or mobile device to remain switched on.

---

## 🏗️ Current Implementation

The project currently focuses on building a scalable and reusable browser automation foundation.

### Implemented Features

| Feature | Description | Status |
|---|---|---|
| Java 17 | Primary development language | Implemented |
| Selenium WebDriver | Browser automation | Implemented |
| DriverFactory | Centralized browser creation | Implemented |
| ThreadLocal WebDriver | Thread-safe browser management | Implemented |
| BrowserContext | Thread-specific browser configuration | Implemented |
| Cross-browser testing | Chrome, Firefox and Edge | Implemented |
| Cucumber BDD | Feature-based test scenarios | Implemented |
| TestNG Integration | Test execution and suite management | Implemented |
| Page Object Model | Reusable page interaction methods | Implemented |
| Cucumber Hooks | Browser setup, teardown and screenshots | Implemented |
| Parallel execution | Concurrent browser execution | Implemented |
| Selenium Grid | Remote browser execution | Implemented |
| Docker Compose | Selenium Grid infrastructure | Implemented |
| Log4j2 | Application and execution logging | Implemented |
| Configuration management | Centralized execution settings | Implemented |
| Job data models | JobListing and JobSearchCriteria | Implemented |
| JobPortal abstraction | Foundation for portal integrations | Implemented |

### Planned Features

| Feature | Description | Status |
|---|---|---|
| Naukri integration | Job discovery through supported access methods | Planned |
| LinkedIn integration | Job discovery through supported access methods | Planned |
| Additional job portals | Extensible portal adapters | Planned |
| Job matching engine | Match jobs against candidate profiles | Planned |
| AI job analysis | Analyze job descriptions and requirements | Planned |
| Duplicate detection | Identify duplicate job listings | Planned |
| Resume management | Manage multiple candidate resumes | Planned |
| Application automation | Assist with application workflows | Planned |
| Application tracking | Track application progress and outcomes | Planned |
| MySQL persistence | Store job listings and application history | Planned |
| Spring Boot backend | Centralized REST API and orchestration | Planned |
| Cloud scheduling | Run searches independently of local devices | Planned |
| Mobile application | Android and iOS access | Planned |
| Notifications | Alert users about relevant opportunities | Planned |

---

## 🧰 Technology Stack

### Backend and Programming
- Java 17
- Maven
- Spring Boot (planned)
- MySQL (planned persistence layer)

### Automation
- Selenium WebDriver 4.43.0
- TestNG 7.12.0
- Cucumber BDD 7.27.2
- Page Object Model
- ThreadLocal
- Selenium Grid

### Infrastructure
- Docker
- Docker Compose
- Selenium Hub
- Chrome Node
- Edge Node

### Logging and Data Processing
- Apache Log4j2 2.24.3
- Jackson 2.19.2

### Future Development
- AI-powered job matching
- REST API integrations
- Cloud infrastructure
- Mobile application development
- Intelligent automation workflows

---

## 🏛️ Current Architecture

The existing project follows a layered automation architecture.

```text
SmartJobAI
│
├── Configuration Layer
│   └── ConfigReader
│
├── Driver Management Layer
│   ├── DriverFactory
│   ├── DriverManager
│   └── BrowserContext
│
├── Page Object Layer
│   ├── BasePage
│   └── JobSearchPage
│
├── Model Layer
│   ├── JobListing
│   └── JobSearchCriteria
│
├── Portal Abstraction Layer
│   └── JobPortal
│
└── Test Automation Layer
    ├── Hooks
    ├── TestRunner
    ├── JobSearchSteps
    └── job_search.feature
```

### Execution Flow

```text
TestNG Suite
     |
     v
TestRunner
     |
     v
Cucumber Engine
     |
     v
Hooks
     |
     v
Step Definitions
     |
     v
Page Objects
     |
     v
DriverFactory
     |
     v
DriverManager
     |
     v
Selenium WebDriver
     |
     v
Browser / Selenium Grid
```

### Architecture Highlights

**1. DriverFactory**

Responsible for browser initialization and configuration.

Supports local browser execution and remote execution through Selenium Grid.

**2. DriverManager**

Uses `ThreadLocal<WebDriver>` to maintain independent WebDriver instances for parallel execution threads.

**3. BrowserContext**

Maintains browser selection separately for each execution thread.

**4. Page Object Model**

Encapsulates browser interactions into reusable page classes.

**5. Cucumber Hooks**

Handles scenario-level browser initialization, teardown, and failure screenshots.

**6. TestNG and Cucumber Integration**

Uses `AbstractTestNGCucumberTests` to execute Cucumber scenarios through TestNG.

---

## 🌐 Cross-Browser and Parallel Execution

SmartJob AI's automation foundation supports execution across multiple browsers.

The default TestNG suite is configured for:

- Google Chrome
- Mozilla Firefox
- Microsoft Edge

The framework uses TestNG parallel execution and ThreadLocal browser management to isolate browser sessions.

### Selenium Grid Architecture

Docker Compose is used to provision the Selenium Grid infrastructure.

```text
                 TestNG Runner
                      |
                      |
                Selenium Client
                      |
                      v
                Selenium Hub
                 Port: 4444
                      |
             -------------------
             |                 |
             v                 v
        Chrome Node        Edge Node
```

The current Docker configuration includes:

- Selenium Hub
- Chrome Node
- Edge Node
- Dedicated Docker network
- Browser session limits

The Grid suite is configured separately from local browser execution.

---

## 📁 Project Structure

```text
SmartJobAI/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/smartjobai/
│   │   │       ├── config/
│   │   │       │   └── ConfigReader.java
│   │   │       │
│   │   │       ├── driver/
│   │   │       │   ├── BrowserContext.java
│   │   │       │   ├── DriverFactory.java
│   │   │       │   └── DriverManager.java
│   │   │       │
│   │   │       ├── models/
│   │   │       │   ├── JobListing.java
│   │   │       │   └── JobSearchCriteria.java
│   │   │       │
│   │   │       ├── pages/
│   │   │       │   ├── BasePage.java
│   │   │       │   └── JobSearchPage.java
│   │   │       │
│   │   │       └── portals/
│   │   │           └── JobPortal.java
│   │   │
│   │   └── resources/
│   │       ├── config.properties
│   │       └── log4j2.xml
│   │
│   └── test/
│       ├── java/
│       │   └── com/smartjobai/
│       │       ├── hooks/
│       │       │   └── Hooks.java
│       │       │
│       │       ├── runners/
│       │       │   └── TestRunner.java
│       │       │
│       │       └── stepdefinitions/
│       │           └── JobSearchSteps.java
│       │
│       └── resources/
│           └── features/
│               └── job_search.feature
│
├── docker-compose.yml
├── pom.xml
├── testng.xml
├── testng-grid.xml
└── README.md
```

---

## ⚙️ Prerequisites

Install the following software:

- JDK 17 or later
- Apache Maven 3.9+
- Google Chrome
- Mozilla Firefox
- Microsoft Edge
- Docker Desktop
- Git

An IDE such as Eclipse or IntelliJ IDEA is recommended.

---

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/Danish1029/SmartJobAI.git
```

### 2. Navigate to the Project

```bash
cd SmartJobAI
```

### 3. Build the Project

```bash
mvn clean compile
```

### 4. Run Local Cross-Browser Tests

```bash
mvn clean test
```

The default TestNG suite is `testng.xml`.

### 5. Start Selenium Grid

```bash
docker compose up -d
```

Check the running containers:

```bash
docker compose ps
```

Open the Selenium Grid interface:

```text
http://localhost:4444
```

### 6. Run Tests Through Selenium Grid

```bash
mvn clean test -DsuiteXmlFile=testng-grid.xml -DexecutionMode=remote -DgridUrl=http://localhost:4444
```

### 7. Stop Selenium Grid

```bash
docker compose down
```

---

## ⚙️ Configuration

Execution settings are maintained in:

```text
src/main/resources/config.properties
```

Example:

```properties
# Browser selection
browser=chrome

# Application URL
url=https://www.google.com

# Execution mode: local or remote
executionMode=local

# Selenium Grid URL
gridUrl=http://localhost:4444

# Browser settings
headless=false

# Explicit wait timeout
explicitWait=15
```

System properties can override configuration values during Maven execution.

---

## 🛣️ Development Roadmap

SmartJob AI is being developed incrementally.

### Phase 1: Automation Foundation
- Java and Maven project setup
- Selenium WebDriver architecture
- ThreadLocal browser management
- Cucumber BDD integration
- TestNG integration
- Cross-browser execution
- Selenium Grid and Docker

### Phase 2: Job Portal Integration
- Portal adapter architecture
- Authorized job-source integrations
- Job discovery and extraction
- Job listing normalization
- Duplicate detection

### Phase 3: Intelligent Job Matching
- Candidate profile management
- Resume processing
- Job description analysis
- Skill and experience matching
- Job relevance scoring

### Phase 4: Application Management
- Application workflow automation
- Form field identification
- AI-assisted form completion
- Application status tracking
- Submission verification

### Phase 5: Backend and Cloud
- Spring Boot REST API
- Database integration
- Cloud-based scheduling
- Background job execution
- Secure credential management

### Phase 6: Mobile Application
- Android application
- iOS application
- Job search dashboard
- Application history
- Notifications

---

## 🔐 Security and Responsible Automation

SmartJob AI is intended to operate within the rules and access policies of supported platforms.

Important principles:

- Respect website terms of service and rate limits.
- Use authorized APIs and supported access methods.
- Do not bypass CAPTCHA, OTP, MFA, or other security controls.
- Protect candidate information and account credentials.
- Never fabricate candidate qualifications or employment history.
- Require user confirmation for sensitive or ambiguous application answers and final submission where appropriate.
- Verify application outcomes before marking an application as submitted.

---

## 👨‍💻 Development Philosophy

The project follows these engineering principles:

- Modular architecture
- Reusable components
- Separation of concerns
- Thread-safe execution
- Scalable browser automation
- Configuration-driven execution
- Maintainable code
- Responsible automation
- Incremental feature development

Java is the primary development language. TypeScript and Python may be introduced where they provide a practical advantage for future application and AI components.

---

## 📌 Current Project Status

**Development Status:** Active Development

The current repository contains the Java-based automation foundation, Cucumber BDD and TestNG integration, browser management, cross-browser execution configuration, and Docker-based Selenium Grid setup.

Job portal integrations, AI matching, application workflows, backend services, cloud deployment, and mobile applications are part of the planned development roadmap.

---

## 📫 Repository

**GitHub:** https://github.com/Danish1029/SmartJobAI

**Project:** SmartJob AI

**Primary Language:** Java

**Category:** Test Automation | AI-Assisted Job Search | Browser Automation | Cloud Automation

---

⭐ If you find this project interesting, feel free to explore the repository and follow its development.
