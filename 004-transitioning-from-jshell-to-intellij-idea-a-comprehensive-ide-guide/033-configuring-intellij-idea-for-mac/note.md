# Lecture 033 – Configuring IntelliJ IDEA on macOS

These notes summarize the steps for creating a Java project in IntelliJ IDEA and configuring the IDE to improve code readability, organization, and productivity.

## 1. Create a New Java Project

1. Launch **IntelliJ IDEA**.
2. Select **New Project**.
3. Choose **Java** as the programming language.
4. Configure the **JDK (Java Development Kit)**:
    - Select an installed JDK from the dropdown menu.
    - If the JDK is not detected automatically:
        - Click **Add JDK** (or **Add JDK from Disk**, depending on the IDE version).
        - Navigate to the directory where the JDK is installed.
        - Select the appropriate JDK home directory.
5. Under **Build System**, select **IntelliJ**.
6. Specify the project name and location.
7. Click **Create**.

**Note:** The JDK provides the tools required to compile and run Java applications. The IntelliJ build system is suitable for basic Java projects and learning exercises.

## 2. Customize IntelliJ IDEA Settings

On macOS, open:

**IntelliJ IDEA → Settings (Preferences)**

You can also use the shortcut `⌘ + ,`.

### A. Appearance and Behavior

Navigate to:

**Settings → Appearance & Behavior → Appearance**

- Choose your preferred IDE theme, such as Light or Dark.
- Select whichever theme provides the most comfortable reading experience.

### B. Configure Automatic Imports

Navigate to:

**Settings → Editor → General → Auto Import**

Enable the following options under Java:

- **Add unambiguous imports on the fly**

    - Automatically adds required import statements when IntelliJ can identify the correct class without ambiguity.
    - Reduces the need to write imports manually.

- **Optimize imports on the fly**

    - Automatically removes unused imports and organizes import statements.
    - Helps keep the source code clean and maintainable.

### C. Display Line Numbers

Navigate to:

**Settings → Editor → General → Appearance**

Enable:

- **Show line numbers**

**Why is this useful?**

Line numbers make it easier to locate errors, navigate through source code, and reference specific lines during debugging.

### D. Configure Code Folding

Navigate to:

**Settings → Editor → General → Code Folding**

Code folding allows IntelliJ IDEA to collapse certain sections of code automatically.

For learning purposes, it is useful to keep important code structures expanded so you can see their complete syntax.

Disable the following options where available:

**General:**

- File header
- Imports

**Java:**

- One-line methods
- Closures
- Generic constructors and methods

**Why disable these options?**

- File headers remain visible.
- Import statements can be inspected without expanding them.
- Short methods remain fully visible.
- Lambda expressions and related code structures are easier to examine.
- Generic type declarations and method signatures remain visible.

This is particularly helpful for beginners because it allows them to see the actual Java syntax instead of relying on IntelliJ's collapsed representations.

## 3. Final Configuration Checklist

Before starting the Java course exercises, verify that:

- [ ] IntelliJ IDEA is installed and running.
- [ ] A compatible JDK is configured.
- [ ] The project uses Java and the IntelliJ build system.
- [ ] The preferred appearance theme is selected.
- [ ] Automatic import suggestions are enabled.
- [ ] Import optimization is enabled.
- [ ] Line numbers are visible.
- [ ] Unnecessary automatic code folding is disabled.

## Key Takeaway

Configuring IntelliJ IDEA properly from the beginning creates a more comfortable learning environment.

The most important settings for beginners are **JDK configuration, automatic imports, visible line numbers, and reduced code folding**.

These settings make Java code easier to read, understand, debug, and maintain.

*Note: Setting names and their locations may differ slightly depending on the IntelliJ IDEA version.*
