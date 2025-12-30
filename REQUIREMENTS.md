# Java Spring Boot Development - Requirements & Setup Guide

## IDE Recommendations

### 1. IntelliJ IDEA (RECOMMENDED)
**Best choice for Spring Boot development**

- **Community Edition**: Free, fully featured for Java development
- **Ultimate Edition**: Paid, includes Spring Boot support and advanced features
- **Download**: https://www.jetbrains.com/idea/download/
- **Why IntelliJ IDEA?**
  - Excellent Spring Boot support
  - Built-in Maven/Gradle integration
  - Smart code completion
  - Great debugging tools
  - Spring Boot run configurations
  - Database tools included

**Installation Steps:**
1. Download IntelliJ IDEA Community Edition (free)
2. Install with default settings
3. Open IntelliJ IDEA
4. Install Spring Boot plugin (usually pre-installed)
5. Configure JDK: File → Project Structure → SDKs → Add JDK

### 2. Eclipse IDE (Alternative)
**Free and open-source**

- **Download**: https://www.eclipse.org/downloads/
- **Required**: Eclipse IDE for Enterprise Java and Web Developers
- **Additional**: Install Spring Tools 4 plugin
- **Why Eclipse?**
  - Free and open-source
  - Good Spring Boot support with Spring Tools
  - Large community

**Installation Steps:**
1. Download Eclipse IDE for Enterprise Java and Web Developers
2. Install Spring Tools 4: Help → Eclipse Marketplace → Search "Spring Tools 4"
3. Configure JDK: Window → Preferences → Java → Installed JREs

### 3. Visual Studio Code (Lightweight Option)
**Good for beginners, but less Spring Boot-specific features**

- **Download**: https://code.visualstudio.com/
- **Required Extensions**:
  - Extension Pack for Java (Microsoft)
  - Spring Boot Extension Pack (VMware)
- **Why VS Code?**
  - Lightweight and fast
  - Good for learning
  - Less Spring Boot-specific features than IntelliJ

## Required Software

### 1. Java Development Kit (JDK)
**Version: Java 17 LTS (Recommended) or Java 21 LTS**

- **Download**: 
  - Oracle JDK: https://www.oracle.com/java/technologies/downloads/#java17
  - OpenJDK (Free): https://adoptium.net/ (Recommended)
- **Why Java 17?**
  - Long Term Support (LTS)
  - Widely used in production
  - All Spring Boot 3.x features supported
- **Installation:**
  1. Download JDK 17 from Adoptium (Eclipse Temurin)
  2. Install with default settings
  3. Verify installation:
     ```bash
     java -version
     javac -version
     ```
  4. Set JAVA_HOME environment variable:
     - Windows: System Properties → Environment Variables → Add JAVA_HOME = `C:\Program Files\Eclipse Adoptium\jdk-17.x.x-hotspot`
     - Add to PATH: `%JAVA_HOME%\bin`

### 2. Apache Maven
**Build tool and dependency management (Similar to NuGet in .NET)**

- **Download**: https://maven.apache.org/download.cgi
- **Version**: 3.9.x or later
- **Installation:**
  1. Download Maven binary zip
  2. Extract to `C:\Program Files\Apache\maven` (or similar)
  3. Add to PATH: `C:\Program Files\Apache\maven\bin`
  4. Verify installation:
     ```bash
     mvn -version
     ```
- **Alternative**: Maven is often bundled with IDEs (IntelliJ, Eclipse)

### 3. Git (Optional but Recommended)
**Version control**

- **Download**: https://git-scm.com/download/win
- **Installation**: Use default settings

## Database Options

### For Learning (Day 1-7)
- **H2 Database**: In-memory database, no installation needed
  - Included in project dependencies
  - Perfect for learning and development
  - Web console available at `/h2-console`

### For Production-Like Practice (Optional)
- **PostgreSQL**: 
  - Download: https://www.postgresql.org/download/windows/
  - Free and open-source
  - Similar to SQL Server in .NET
- **MySQL**: 
  - Download: https://dev.mysql.com/downloads/installer/
  - Free and open-source

## Quick Setup Checklist

- [ ] Install Java JDK 17 (verify with `java -version`)
- [ ] Install IntelliJ IDEA Community Edition
- [ ] Install Maven (or use IDE's bundled version)
- [ ] Verify Maven (run `mvn -version`)
- [ ] Set JAVA_HOME environment variable
- [ ] (Optional) Install Git for version control

## IDE Setup for Spring Boot

### IntelliJ IDEA Setup:
1. **Create New Project:**
   - File → New → Project
   - Select "Spring Initializr"
   - Choose Java 17, Maven, Spring Boot 3.2.0
   - Add dependencies: Spring Web, Spring Data JPA, H2 Database

2. **Import Existing Project:**
   - File → Open
   - Select project folder (e.g., `day1-java-basics`)
   - IntelliJ will detect Maven project automatically

3. **Run Application:**
   - Right-click on `*Application.java` file
   - Select "Run 'Application'"
   - Or use Maven: `mvn spring-boot:run`

### Eclipse Setup:
1. **Import Maven Project:**
   - File → Import → Maven → Existing Maven Projects
   - Select project folder
   - Click Finish

2. **Run Application:**
   - Right-click on `*Application.java`
   - Run As → Spring Boot App

## Environment Variables (Windows)

Add these to your system environment variables:

```
JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.x.x-hotspot
MAVEN_HOME=C:\Program Files\Apache\maven
PATH=%JAVA_HOME%\bin;%MAVEN_HOME%\bin;%PATH%
```

## Verification Commands

Open PowerShell or Command Prompt and run:

```bash
# Check Java
java -version
# Should show: openjdk version "17.x.x"

# Check Maven
mvn -version
# Should show: Apache Maven 3.9.x

# Check Git (optional)
git --version
```

## Troubleshooting

### Java Not Found
- Verify JAVA_HOME is set correctly
- Restart terminal/IDE after setting environment variables
- Check PATH includes `%JAVA_HOME%\bin`

### Maven Not Found
- Verify Maven is installed or use IDE's bundled version
- Check PATH includes Maven bin directory

### IDE Not Detecting Spring Boot
- Install Spring Boot plugin (IntelliJ: usually pre-installed)
- For Eclipse: Install Spring Tools 4 from marketplace
- Refresh Maven project: Right-click project → Maven → Reload Project

## Comparison: .NET vs Java Spring Boot Tools

| .NET C# | Java Spring Boot |
|---------|------------------|
| Visual Studio / VS Code | IntelliJ IDEA / Eclipse |
| NuGet Package Manager | Maven / Gradle |
| .NET SDK | JDK (Java Development Kit) |
| appsettings.json | application.properties/yml |
| Entity Framework Core | Spring Data JPA / Hibernate |
| ASP.NET Core | Spring Boot |
| SQL Server / PostgreSQL | PostgreSQL / MySQL / H2 |

## Next Steps

1. Complete the setup checklist above
2. Start with Day 1 project: `day1-java-basics`
3. Follow the README in each project folder
4. Run each project and experiment with the code
5. Compare with your C# knowledge using the comments in the code

## Additional Resources

- **Spring Boot Official Docs**: https://spring.io/projects/spring-boot
- **Java Tutorials**: https://docs.oracle.com/javase/tutorial/
- **Maven Guide**: https://maven.apache.org/guides/
- **IntelliJ IDEA Guide**: https://www.jetbrains.com/help/idea/

