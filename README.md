# Desktop Password Generator

A lightweight desktop app built in Java with Swing that generates cryptographically secure passwords and evaluates password strength in real time.

Originally started as an early learning project for core Java and GUI programming, **v2.0.0** overhauls the app with cryptographic generation (`SecureRandom`), entropy-based strength analysis (`zxcvbn4j`), a modernized FlatLaf UI with Light/Dark mode, and a standalone Windows executable.

---

## Features

**Generate tab**
* Choose the password length
* Toggle uppercase letters, numbers, and special characters
* Cryptographically secure generation using `SecureRandom` with guaranteed character-type inclusion and secure shuffling
* 5-tier strength indicator and estimated offline crack time powered by `zxcvbn4j`
* One-click copy to the system clipboard

**Check tab**
* Type in any password to get a 5-tier strength rating, colored progress bar, and estimated crack time

**UI & Usability**
* Modern FlatLaf styling with a live Light/Dark mode toggle

**Tech Stack**
* Java 23
* Java Swing + [FlatLaf](https://www.formdev.com/flatlaf/)
* [zxcvbn4j](https://github.com/nulab/zxcvbn4j)
* `jpackage` (Windows self-contained app-image)

---

## How to Run

### Option 1: Windows Executable (Recommended — No Java Required)
1. Go to the [Releases](../../releases/latest) page of this repository.
2. Download and extract `PasswordGenerator-v2.0.0-windows.zip`.
3. Double-click `PasswordGenerator.exe`.

### Option 2: Cross-Platform JAR (Java 23+)
1. Download `PasswordGenerator-v2.0.0.jar` from the [Releases](../../releases/latest) page.
2. Double-click the file, or run:
   ```bash
   java -jar PasswordGenerator-v2.0.0.jar
   
### Option 3: Build from Source
1. Clone the repo:
   ```bash
   git clone [https://github.com/dawensly/password-generator-desktop.git](https://github.com/dawensly/password-generator.git)
2. Open the project in IntelliJ IDEA with JDK 23. 
3. Ensure FlatLaf and zxcvbn4j are added to your project dependencies. 
4. Run Main.java, or build a fat JAR via Build → Build Artifacts.

## Project Structure

| File | Purpose                                               |
|------|-------------------------------------------------------|
| `Main.java` | Entry point and FlatLaf initialization                |
| `UserInterface.java` | Swing UI for both tabs, live theme toggling, and event handling         |
| `PasswordGenerator.java` | SecureRandom pool-based generation and zxcvbn4j strength evaluation |

## Planned

- [ ] Replace the text length input with a JSlider
- [ ] Replace the copy confirmation popup with an inline "Copied!" button state
- [ ] Live password strength checking as you type on the Check tab
- [ ] Persist theme preference between sessions
- [ ] Mask the password field on the Check tab (with a show/hide toggle)
- [ ] Optional breached-password check using the Have I Been Pwned API

## What I Learned

- Structuring a Java project into UI and logic classes
- Building a tabbed Swing interface with event handling and custom styling
- Using SecureRandom and zxcvbn4j for cryptographic generation and realistic strength estimation
- Working with the system clipboard
- Packaging an executable JAR and a self-contained Windows .exe with jpackage