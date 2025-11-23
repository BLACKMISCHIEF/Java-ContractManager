# springboot-contracts-api

Small Spring Boot project to manage `Contract` entities (JPA + REST).

**Prerequisites**
- Java 17+ (or the version your `pom.xml` targets)
- Maven
- (Optional) A database driver configured in `src/main/resources/application.properties` (H2, PostgreSQL, MySQL, etc.)
- Enable Lombok annotation processing in your IDE

**Build**
```powershell
mvn -U clean package
```

**Run**
```powershell
mvn spring-boot:run
# or
java -jar target/<artifact-id>-<version>.jar
```

**Notes**
- The project uses `jakarta.*` packages (Spring Boot 3+). Ensure your Spring Boot version in `pom.xml` is 3.x or compatible.
- If you use Lombok (`@Getter/@Setter`), install the Lombok plugin and enable annotation processing in your IDE.
- Keep sensitive configuration (credentials, secrets) out of `application.properties` or use environment-specific files and/or environment variables.

**Quick GitHub publish**
1. Create a repository on GitHub (do not initialize with README or .gitignore there if you're pushing an existing repo).
2. Run these commands from the project root (PowerShell):
```powershell
git init
git add .
git commit -m "Initial commit"
git branch -M main
# replace <your-repo-url> with the HTTPS repo URL from GitHub
git remote add origin https://github.com/<your-username>/<your-repo>.git
git push -u origin main
```

If you'd like, I can also:
- Add a `.github/workflows/maven.yml` CI workflow,
- Update `pom.xml` to ensure Lombok/validation/JPA dependencies exist,
- Change `amount` to `Double` and add `@NotNull` if you want stricter validation.

Continuous Integration
----------------------
A GitHub Actions workflow was added at `.github/workflows/maven.yml` that builds and verifies the project on pushes and pull requests to `main`.

Dependency changes
------------------
I added `spring-boot-starter-validation` and `lombok` to `pom.xml` to enable bean validation and Lombok annotations respectively. Lombok is currently added with `provided` scope; change to `compile` if you prefer it on the classpath at runtime or if your IDE/Maven setup requires it.
