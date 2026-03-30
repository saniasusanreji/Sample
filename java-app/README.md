# ActivityPoint Java Web App

This is a Java servlet-based activity point management web application.

## Features
- Student login and advisor login
- Student can submit new activities with certificate upload
- Points are calculated automatically by level and participation type
- Advisor can approve or reject pending activity submissions
- Student dashboard shows group-wise progress and total progress
- Advisor dashboard shows all students with group and total points

## Setup
1. Create a MySQL database named `activitypoint`.
2. Run the root `schema.sql` file to create tables and sample users.
3. Update `java-app/src/main/java/com/activitypoint/dao/Database.java` with your MySQL credentials.
4. Build the project with Maven:
   - `cd java-app`
   - `mvn clean package`
5. Deploy the generated WAR file to a servlet container (Tomcat / Jetty) or use a Java IDE with support for web apps.

## Login
- Advisor: `advisor@example.com` / `password`
- Student: `student1@example.com` / `password`

## Notes
- Total progress is displayed in red until requirements are met.
- Progress turns green when total >= 120 and each group has at least 40.
- The advisor dashboard includes a searchable student list and approval controls.
