# Java 21.0.10 setup and verification

The Maven build targets Java 21 (not the patch number 21.0.10). In STS, add your installed JDK 21.0.10 under Window > Preferences > Java > Installed JREs and select it. Set the project Java Build Path / JRE System Library to JavaSE-21. Update Maven project (Alt+F5). Start XAMPP MySQL and import database/homeexa_db.sql if needed. See XAMPP_SETUP.md for credentials and admin setup.

From a terminal with Maven installed, run `java -version`, `mvn -version`, `mvn clean verify`, then `mvn spring-boot:run`. Maven must report Java 21. Open http://localhost:8080.

Verification performed: JDK 21.0.12.1 compiler parser with --release 21 on all Java source files; Maven XML parsing; JavaScript syntax check; ZIP integrity. These are syntax checks, not a dependency-resolved compilation. Maven and Spring dependencies were unavailable and Maven Central could not be reached. No live XAMPP server was available. Exact JDK 21.0.10 runtime was not available. No guarantee of zero build or runtime errors is made. Spring Boot 3.3.5 and the existing MySQL connector were retained to minimize changes. External photos and online payment placeholder remain as before.
