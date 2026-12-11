# Cipher Algos

Educational Java console application that implements four classical encryption algorithms: Atbash, Caesar, Rail Fence, and Vigenère. The project is built with Maven, covered by JUnit 5 tests, and integrated with a Jenkins CI job.

This is a four-person student team project. It is intended for learning cryptography basics, unit testing, Maven builds, and CI — not for protecting real data.

## Project objectives

- Implement well-known classical ciphers in clear, beginner-friendly Java
- Provide a simple console menu to encrypt and decrypt text
- Verify behaviour with JUnit 5
- Build and test the project with Maven
- Run the same build and test steps in Jenkins

## Features

- Interactive console menu for all four ciphers
- Encryption and decryption for Caesar, Rail Fence, and Vigenère
- Atbash uses the same mapping for encryption and decryption
- Letters keep their original case; spaces, digits, and punctuation are preserved in the plaintext
- Input validation for null text, invalid rail counts, and invalid Vigenère keys
- Maven build, JUnit 5 unit tests, and Jenkins CI stages

## Encryption algorithms

| Algorithm | How it works | Key |
|-----------|----------------|-----|
| **Atbash** | Maps each letter to its reverse in the alphabet (`A↔Z`, `B↔Y`). Applying the cipher twice restores the original text. | None |
| **Caesar** | Shifts every letter by a fixed number of positions, wrapping from `Z` back to `A`. | Integer shift (may be negative or larger than 26) |
| **Rail Fence** | Writes the text in a zigzag down and up across a number of rails, then reads each rail left to right. | Number of rails (at least 1) |
| **Vigenère** | Shifts each letter by the corresponding letter of a repeating keyword. Non-letters do not consume a key character. | Keyword containing at least one letter |

These are historical teaching ciphers. They are not secure against modern cryptanalysis.

## Technology stack

| Tool | Role |
|------|------|
| Java 11+ | Language (verified on JDK 17) |
| Maven | Build, test, and run the console app |
| JUnit 5 (Jupiter 5.9.2) | Unit tests |
| Jenkins | CI job with build and test stages |
| Git and GitHub | Version control |

## Project directory structure

```text
Cipher-Algos/
├── Jenkinsfile
├── pom.xml
├── README.md
├── .gitignore
└── src
    ├── main/java
    │   ├── Main.java              # Console menu
    │   ├── AtbashCipher.java
    │   ├── CaesarCipher.java
    │   ├── RailFence.java
    │   └── VigenereCipher.java
    └── test/java
        ├── AtbashCipherTest.java
        ├── CaesarCipherTest.java
        ├── RailFenceTest.java
        └── VigenereCipherTest.java
```

Classes live in the default package so existing Maven configuration and method calls stay unchanged.

## Prerequisites

- JDK 11 or later (`java -version`)
- Apache Maven 3.6 or later (`mvn -version`)
- Git (optional, for cloning)

## Installation

```bash
git clone https://github.com/sanika52/Cipher-Algos.git
cd Cipher-Algos
```

## Maven build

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

## Run the console application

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

## Sample input and output

| Cipher | Input | Key | Operation | Output |
|--------|-------|-----|-----------|--------|
| Atbash | `ABCXYZ` | — | process | `ZYXCBA` |
| Atbash | `Hello 123!` | — | process | `Svool 123!` |
| Caesar | `Hello World` | shift `3` | encrypt | `Khoor Zruog` |
| Caesar | `Khoor` | shift `3` | decrypt | `Hello` |
| Caesar | `ABC` | shift `29` | encrypt | `DEF` (29 ≡ 3 mod 26) |
| Rail Fence | `attack at once` | rails `2` | encrypt | `atc toctaka ne` |
| Rail Fence | `atc toctaka ne` | rails `2` | decrypt | `attack at once` |
| Vigenère | `ATTACKATDAWN` | `LEMON` | encrypt | `LXFOPVEFRNHR` |
| Vigenère | `Hello, World!` | `KEY` | encrypt | `Rijvs, Uyvjn!` |

## Unit testing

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

### JUnit test coverage summary

Tests assert expected ciphertext, round-trip encrypt/decrypt, case handling, spaces and punctuation, and invalid inputs.

| Test class | What it covers |
|------------|----------------|
| `AtbashCipherTest` | Case, digits/symbols, empty string, involution (apply twice), null input |
| `CaesarCipherTest` | Encrypt/decrypt, wrap-around, zero/negative/large shifts, round trip, null input |
| `RailFenceTest` | Known vectors, wrapper output, empty/single character, one rail, rails greater than length, invalid rails |
| `VigenereCipherTest` | Classic `LEMON` example, mixed case, symbols, long input, empty/invalid keys |

Run `mvn test` locally for the current pass/fail counts. This README does not claim a coverage percentage because JaCoCo (or similar) is not part of the build.

## Jenkins CI workflow

The pipeline is defined in `Jenkinsfile` (Pipeline as Code). Jenkins should use **Pipeline script from SCM** and load that file from this repository.

The job expects Jenkins tool names **Maven** and **JDK17**. `bat` is used because the Jenkins agent is Windows.

| Stage | What it runs |
|-------|----------------|
| **Tool Install** | Jenkins installs/uses the `Maven` and `JDK17` tools from the `tools` block (not a named `stage`) |
| **Clone Code** | `git` checkout of `https://github.com/sanika52/Cipher-Algos.git`, branch `main` |
| **Build** | `mvn clean compile` |
| **Unit Test** | `mvn test` |
| **API Test** | `echo API Test Stage` — placeholder only; this project has no HTTP API |
| **Post Actions** | On success or failure: log a message and, if configured, send email with the Email Extension plugin |

This is continuous integration (build and test). It does not deploy the application.

### Point Jenkins at the Jenkinsfile

1. Open the existing Pipeline job.
2. Under **Pipeline**, set **Definition** to **Pipeline script from SCM**.
3. **SCM:** Git. **Repository URL:** `https://github.com/sanika52/Cipher-Algos.git`.
4. **Script Path:** `Jenkinsfile`.
5. Save, then run the job once. Keep the old pasted script until that run is green.

Optional build emails: add a job (or global) environment variable `BUILD_NOTIFICATION_EMAIL` with the address to notify. If it is unset, the pipeline skips `emailext` so a personal address is not stored in Git.

## Limitations

- Classical ciphers only; not suitable for real secrets
- Console application; no HTTP API in this repository
- Default Java package (no `com.cipher...` package names)
- Rail count of 1 returns the original text (valid edge case, not a typical classroom example)
- Vigenère keys must contain at least one letter; other key characters are ignored
- **API Test** is a placeholder (`echo`); there is no application API to test

## Future improvements

- Move classes into a named package (for example `com.cipher`)
- Replace the API Test placeholder if a real API is added
- Optional code-coverage report in CI
- Richer console error messages without changing cipher APIs

## Contributors

Team members, from the Git history of this repository:

- [Sanika Kolhe](https://github.com/sanika52)
- [Gauri Dipak Bansode](https://github.com/GauriDipakBansode)
- [Samruddhi Kalbhor](https://github.com/Samruddhikalbhor)
- [Arya Halmare](https://github.com/AryaHalmare)

Repository: [https://github.com/sanika52/Cipher-Algos](https://github.com/sanika52/Cipher-Algos)
