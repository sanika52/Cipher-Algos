# Cipher Algos

Educational Java console application that implements four classical encryption algorithms: Atbash, Caesar, Rail Fence, and Vigenère. The project is built with Maven, covered by JUnit 5 tests, and integrated with a Jenkins CI pipeline.

**Repository:** [https://github.com/sanika52/Cipher-Algos](https://github.com/sanika52/Cipher-Algos)

This is a four-person student team project. It is intended for learning cryptography basics, unit testing, Maven builds, and CI — not for protecting real data.

## Project Objectives

- Implement well-known classical ciphers in clear, beginner-friendly Java.
- Provide a simple console menu to encrypt and decrypt text.
- Verify behaviour with JUnit 5.
- Build and test the project with Maven.
- Automate build and test steps using Jenkins.

## Features

- Interactive console menu for all four ciphers.
- Encryption and decryption for Caesar, Rail Fence, and Vigenère.
- Atbash uses the same mapping for encryption and decryption.
- Letters keep their original case; spaces, digits, and punctuation are preserved.
- Input validation for null text, invalid rail counts, and invalid Vigenère keys.
- Maven build, JUnit 5 unit tests, and Jenkins CI integration.

## Encryption Algorithms

| Algorithm | How it works | Key |
|---|---|---|
| **Atbash** | Maps each letter to its reverse in the alphabet (`A↔Z`, `B↔Y`). Applying the cipher twice restores the original text. | None |
| **Caesar** | Shifts every letter by a fixed number of positions, wrapping from `Z` back to `A`. | Integer shift |
| **Rail Fence** | Writes the text in a zigzag down and up across a number of rails, then reads each rail left to right. | Number of rails |
| **Vigenère** | Shifts each letter by the corresponding letter of a repeating keyword. Non-letters do not consume a key character. | Keyword containing at least one letter |

These are historical teaching ciphers. They are not secure against modern cryptanalysis.

## Technology Stack

| Tool | Role |
|---|---|
| Java 11+ | Programming language (verified on JDK 17) |
| Apache Maven | Build, test, and run the console application |
| JUnit 5 (Jupiter 5.9.2) | Unit testing |
| Jenkins | Continuous Integration pipeline |
| Git and GitHub | Version control and source code management |

## Project Directory Structure

```text
Cipher-Algos/
├── Jenkinsfile
├── pom.xml
├── README.md
├── .gitignore
│
├── screenshots/
│   ├── JenkinsBuildSuccess.png
│   ├── JenkinsPipelineStages.png
│   └── JenkinsEmailNotification.png
│
└── src/
    ├── main/java/
    │   ├── Main.java
    │   ├── AtbashCipher.java
    │   ├── CaesarCipher.java
    │   ├── RailFence.java
    │   └── VigenereCipher.java
    │
    └── test/java/
        ├── AtbashCipherTest.java
        ├── CaesarCipherTest.java
        ├── RailFenceTest.java
        └── VigenereCipherTest.java
```


## Prerequisites

- JDK 11 or later (`java -version`)
- Apache Maven 3.6 or later (`mvn -version`)
- Git (optional, for cloning)

## Installation

Clone the repository:

```bash
git clone https://github.com/sanika52/Cipher-Algos.git
cd Cipher-Algos
```

## Maven Build

Compile the project:

```bash
mvn compile
```

Clean previous output and rebuild:

```bash
mvn clean compile
```

Package a JAR (tests run first):

```bash
mvn package
```

## Run the Console Application

```bash
mvn compile exec:java
```

Example session:

```text
===== CIPHER ALGORITHMS MENU =====
1. Atbash Cipher
2. Caesar Cipher
3. Rail Fence Cipher
4. Vigenere Cipher
0. Exit
Enter your choice: 2
Enter text: Hello
Enter shift key: 3
1. Encrypt
2. Decrypt
Choose operation: 1
Encrypted Text: Khoor
```

Enter `0` to exit.

## Sample Input and Output

| Cipher | Input | Key | Operation | Output |
|---|---|---|---|---|
| Atbash | `ABCXYZ` | — | Process | `ZYXCBA` |
| Atbash | `Hello 123!` | — | Process | `Svool 123!` |
| Caesar | `Hello World` | Shift `3` | Encrypt | `Khoor Zruog` |
| Caesar | `Khoor` | Shift `3` | Decrypt | `Hello` |
| Caesar | `ABC` | Shift `29` | Encrypt | `DEF` |
| Rail Fence | `attack at once` | Rails `2` | Encrypt | `atc toctaka ne` |
| Rail Fence | `atc toctaka ne` | Rails `2` | Decrypt | `attack at once` |
| Vigenère | `ATTACKATDAWN` | `LEMON` | Encrypt | `LXFOPVEFRNHR` |
| Vigenère | `Hello, World!` | `KEY` | Encrypt | `Rijvs, Uyvjn!` |

## Unit Testing

The project uses JUnit 5 to verify the correctness of the encryption and decryption algorithms.

Run all tests:

```bash
mvn test
```

Clean rebuild and test:

```bash
mvn clean test
```

Run one test class:

```bash
mvn -Dtest=CaesarCipherTest test
```

### JUnit Test Coverage Summary

Tests assert expected ciphertext, round-trip encryption/decryption, case handling, spaces and punctuation, and invalid inputs.

| Test Class | What It Covers |
|---|---|
| `AtbashCipherTest` | Case, digits/symbols, empty string, involution, null input |
| `CaesarCipherTest` | Encrypt/decrypt, wrap-around, zero/negative/large shifts, round trip, null input |
| `RailFenceTest` | Known vectors, wrapper output, empty/single character, one rail, rails greater than length, invalid rails |
| `VigenereCipherTest` | Classic `LEMON` example, mixed case, symbols, long input, empty/invalid keys |

**Jenkins Unit Test Results:**

- Total tests executed: **[INSERT ACTUAL TEST COUNT]**
- Passed: **[INSERT ACTUAL PASSED COUNT]**
- Failures: 0
- Errors: 0
- Skipped: 0

*Update these values using the actual Maven Surefire summary from Jenkins Build #16 → Console Output.*

The project does not currently claim a code coverage percentage because JaCoCo or a similar coverage tool is not configured.

---

# Jenkins Continuous Integration (CI) Pipeline

This project integrates **Jenkins** to automate Java compilation and unit testing through a declarative Jenkins pipeline.

The pipeline is defined in the `Jenkinsfile`, following the Pipeline as Code approach.

### Pipeline Architecture

The following diagram illustrates how GitHub and Jenkins work together to execute the project's CI workflow.

```mermaid
flowchart TD
    A["Developer / Source Code"] --> B["GitHub Repository"]
    B --> C["Jenkins Pipeline Job"]
    C --> D["Read Jenkinsfile from SCM"]
    D --> E["Checkout Source Code"]
    E --> F["Configure JDK 17 and Maven"]
    F --> G["Build Stage: mvn clean compile"]
    G --> H["Unit Test Stage: mvn test"]
    H --> I["API Test Stage: Placeholder"]
    I --> J{"Pipeline Result"}
    J -->|Success| K["Build Successful"]
    J -->|Failure| L["Build Failed"]
    K --> M["Email Notification (If Configured)"]
    L --> M
```

### How Jenkins Integrates with GitHub

Jenkins is configured to retrieve the pipeline definition directly from the GitHub repository using **Pipeline script from SCM**.

The integration works as follows:

1. The project source code and `Jenkinsfile` are maintained in GitHub.
2. Jenkins connects to the repository using the Git SCM configuration.
3. Jenkins retrieves the `Jenkinsfile` from the `main` branch.
4. The Jenkinsfile defines the stages and commands to execute.
5. Jenkins checks out the project source code.
6. Maven compiles the Java application and executes JUnit 5 tests.
7. Jenkins reports the final build status and sends an email notification if configured.

**Repository:** [Cipher-Algos on GitHub](https://github.com/sanika52/Cipher-Algos)

**Branch:** `main`

**Pipeline Definition:** `Jenkinsfile`

### Jenkins Pipeline Stages

| Stage | Description |
|---|---|
| **Checkout SCM** | Retrieves the Jenkinsfile from the configured GitHub repository. |
| **Tool Install** | Configures the required Maven and JDK 17 installations through Jenkins. |
| **Clone Code** | Checks out the source code from the GitHub `main` branch. |
| **Build** | Executes `mvn clean compile` to compile the Java application. |
| **Unit Test** | Executes `mvn test` to run automated JUnit 5 test cases. |
| **API Test** | Placeholder stage (`echo API Test Stage`). The project currently has no HTTP API. |
| **Post Actions** | Displays the build result and sends an email notification when configured. |

### Jenkins Configuration

The Jenkins Pipeline job uses the following configuration:

| Configuration | Value |
|---|---|
| Job Name | `my pipeline` |
| Definition | Pipeline script from SCM |
| SCM | Git |
| Repository URL | `https://github.com/sanika52/Cipher-Algos.git` |
| Branch | `*/main` |
| Script Path | `Jenkinsfile` |
| JDK Tool | `JDK17` |
| Maven Tool | `Maven` |

The Jenkins agent runs on Windows, which is why Windows batch commands (`bat`) are used in the Jenkinsfile.


All displayed pipeline stages completed successfully, including source checkout, tool installation, compilation, unit testing, and post-build actions.

#### 1. Jenkins Build Status

This screenshot shows the successful Jenkins build and the associated GitHub revision.

![Jenkins Build Success](screenshots/JenkinsBuildSuccess.png)

#### 2. Jenkins Pipeline Stage Execution

The pipeline visualization shows successful execution of all stages.

![Jenkins Pipeline Stages](screenshots/JenkinsEmailNotification.png)

#### 3. Automated Email Notification

Jenkins sends an email notification after a successful build when email notifications are configured.

![Jenkins Email Notification](screenshots/JenkinsPipelineStages.png)

### Build Notifications

The Jenkinsfile uses the Email Extension Plugin (`emailext`) for build notifications.

- Success notification is sent when the pipeline completes successfully.
- Failure notification is sent when the pipeline fails.
- The recipient is configured through the `BUILD_NOTIFICATION_EMAIL` environment variable.

If the variable is not configured, the email notification step is skipped.

### Continuous Integration vs Continuous Deployment

The current implementation demonstrates **Continuous Integration (CI)**.

It automates:

- Source code checkout from GitHub.
- Java application compilation.
- Automated unit testing.
- Build status reporting.
- Optional email notifications.

**Continuous Deployment (CD) is not implemented.** The pipeline does not currently deploy the application to a server or production environment.

---

## Limitations

- Classical ciphers only; not suitable for real secrets.
- Console application; no HTTP API in this repository.
- Default Java package (no `com.cipher...` package names).
- Rail count of 1 returns the original text (valid edge case).
- Vigenère keys must contain at least one letter; other key characters are ignored.
- API Test is currently a placeholder because there is no application API to test.
- Jenkins pipeline currently focuses on CI and does not include automated deployment.

## Future Improvements

- Move classes into a named package (for example, `com.cipher`).
- Replace the API Test placeholder if a real API is added.
- Add optional code coverage reporting using JaCoCo.
- Improve console error messages without changing cipher APIs.
- Configure GitHub webhooks for automatic Jenkins builds after code pushes.
- Introduce a deployment stage when a deployment target is available.

## Contributors

- [Sanika Kolhe](https://github.com/sanika52)
- [Gauri Dipak Bansode](https://github.com/GauriDipakBansode)
- [Samruddhi Kalbhor](https://github.com/Samruddhikalbhor)
- [Arya Halmare](https://github.com/AryaHalmare)

**GitHub Repository:** [Cipher-Algos](https://github.com/sanika52/Cipher-Algos)
