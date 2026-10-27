# Lecture 034 – Configuring IntelliJ IDEA on Linux

These notes summarize the steps for creating a Java project and configuring IntelliJ IDEA on Linux to improve code readability, productivity, and the overall development experience.

## 1. Create a New Java Project

1. Launch **IntelliJ IDEA**.
2. Select **New Project**.
3. Choose **Java** as the programming language.
4. Configure the **JDK (Java Development Kit)**:
    - Select **JDK 17** from the available JDK versions.
    - If JDK 17 is not detected:
        - Click **Add JDK** or **Add JDK from Disk**.
        - Navigate to the installed JDK directory.
        - On Ubuntu, JDK installations are commonly located under `/usr/lib/jvm/`.
        - Select the appropriate JDK 17 directory.
    - If JDK 17 is not installed, install or download a compatible JDK first.
5. Select **IntelliJ** as the **Build System** for a basic Java project.
6. Specify the project name and location.
7. Click **Create**.

**Note:** JDK 17 provides the Java compiler, runtime, and development tools needed to compile and execute Java applications.

## 2. Customize IntelliJ IDEA Settings

On Linux, open:

**File → Settings**

Alternatively, use the keyboard shortcut `Ctrl + Alt + S`.

### A. Appearance and Behavior

Navigate to:

**Settings → Appearance & Behavior → Appearance**

- Choose your preferred IDE theme, such as **Dark** or **Light**.
- Select whichever theme provides the most comfortable development experience.

### B. Configure Automatic Imports

Navigate to:

**Settings → Editor → General → Auto Import**

Under the Java section, enable:

- **Add unambiguous imports on the fly**
    - Automatically inserts import statements when IntelliJ can identify the required class without ambiguity.
    - Reduces manual work when using classes from other packages.

- **Optimize imports on the fly**
    - Automatically removes unused imports and organizes import statements according to the IDE's import settings.
    - Keeps the source code clean and maintainable.

**Example:**

When using `ArrayList`, IntelliJ can automatically add the required import:

```java
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Java");

        System.out.println(names);
    }
}
```

### C. Configure Code Folding

Navigate to:

**Settings → Editor → General → Code Folding**

Code folding allows IntelliJ IDEA to collapse sections of source code.

For beginners, keeping important sections expanded makes Java syntax easier to understand.

Disable the following automatic folding options, where available:

**General:**
- File header
- Imports

**Java:**
- One-line methods
- Closures
- Generic constructors and methods

**Why disable these options?**

- **File header:** Keeps file header comments visible.
- **Imports:** Keeps import statements expanded so you can see which packages and classes are being used.
- **One-line methods:** Keeps short method implementations visible.
- **Closures:** Helps keep relevant Java expressions expanded rather than automatically folded.
- **Generic constructors and methods:** Makes generic declarations easier to inspect.

These settings are especially useful when learning Java because they prevent IntelliJ from automatically hiding code you may want to study.

### D. Display Line Numbers

Navigate to:

**Settings → Editor → General → Appearance**

Enable:

- **Show line numbers**

**Why is this useful?**

Line numbers help you:

- Identify the exact location of compilation errors.
- Navigate through large source files.
- Set and inspect breakpoints when debugging.
- Reference specific lines when discussing code with other developers.

## 3. Final Configuration Checklist

Before starting your Java programming exercises, verify that:

- [ ] IntelliJ IDEA is installed and running on Linux.
- [ ] JDK 17 is installed and selected.
- [ ] A Java project has been created.
- [ ] IntelliJ is selected as the build system.
- [ ] A preferred appearance theme is selected.
- [ ] Add unambiguous imports on the fly is enabled.
- [ ] Optimize imports on the fly is enabled.
- [ ] File header folding is disabled.
- [ ] Import folding is disabled.
- [ ] Unnecessary Java code folding is disabled.
- [ ] Line numbers are visible.

## 4. Optional: Verify the JDK Installation on Linux

Open a terminal and execute:

```bash
java -version
```

Expected output for a Java 17 installation (exact build and vendor may vary):

```text
openjdk version "17.x.x"
```

Then verify the Java compiler:

```bash
javac -version
```

Expected output:

```text
javac 17.x.x
```

If both commands report Java 17, your terminal can access a Java 17 runtime and compiler.

You can also inspect installed JDK directories using:

```bash
ls /usr/lib/jvm/
```

**Note:** The JDK used by your terminal is not necessarily the same JDK selected for your IntelliJ project. Verify the project's SDK in **File → Project Structure → Project**.

## Key Takeaway

Properly configuring IntelliJ IDEA helps create a more productive and beginner-friendly Java development environment.

The most important settings are:

**JDK 17 configuration, automatic imports, visible line numbers, and reduced automatic code folding.**

These settings make Java programs easier to read, understand, debug, and maintain throughout the course.

*Note: Some settings and labels may differ depending on your IntelliJ IDEA version.*