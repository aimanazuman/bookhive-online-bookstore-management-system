# BookHive - NetBeans IDE Setup & Execution Guide

## Prerequisites (Install These First)

### 1. Java JDK 17
- Download: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
- Install it, then verify in Command Prompt:
  ```
  java -version
  ```

### 2. Apache NetBeans 21 (or latest)
- Download: https://netbeans.apache.org/front/main/download/
- Choose the full installer
- During install, it will detect your JDK automatically

### 3. Apache Tomcat 9.0
- Download: https://tomcat.apache.org/download-90.cgi
- Under "Binary Distributions" → Core → download the zip file
- Extract to: C:\apache-tomcat-9 (or any folder you prefer)
- IMPORTANT: Use Tomcat 9, NOT Tomcat 10+ (Tomcat 10 uses jakarta.* instead of javax.*)

### 4. MySQL 8
- Download: https://dev.mysql.com/downloads/installer/
- Install MySQL Server + MySQL Workbench
- Set a root password during installation (remember it!)


---

## STEP 1: Set Up the Database

1. Open MySQL Workbench
2. Connect to your local MySQL server (root account)
3. Click File → Open SQL Script
4. Browse to BookHive/sql/bookhive_schema.sql and open it
5. Click the lightning bolt button to execute the entire script
6. In the left panel under "Schemas", you should now see "bookhive" database
7. Expand it — you should see 5 tables: books, categories, order_items, orders, users


---

## STEP 2: Register Tomcat in NetBeans

1. Open NetBeans
2. Go to Tools → Servers
3. Click Add Server...
4. Select Apache Tomcat or TomEE
5. Click Next
6. Browse to your Tomcat folder (e.g., C:\apache-tomcat-9)
7. Enter username: admin, password: admin
8. Click Finish


---

## STEP 3: Open the Project in NetBeans

1. Unzip BookHive.zip to a folder (e.g., Desktop)
2. In NetBeans, go to File → Open Project...
3. Navigate to the BookHive folder (the one containing pom.xml)
4. NetBeans should show it with a Maven icon — select it and click Open Project
5. Wait for NetBeans to download Maven dependencies (bottom-right progress bar)


---

## STEP 4: Configure Database Password

1. In NetBeans Project Explorer, expand:
   Source Packages → com.bookhive.util → DBConnection.java
2. Double-click to open it
3. Find this line (around line 14):
   private static final String PASSWORD = "";
4. Change it to YOUR MySQL root password:
   private static final String PASSWORD = "your_mysql_password_here";
5. Save the file (Ctrl+S)


---

## STEP 5: Run the Project

1. Right-click the BookHive project in the project explorer
2. Click Run
3. If prompted, select Apache Tomcat as the server
4. NetBeans will build, deploy, and open the browser automatically
5. If the browser doesn't open, go to:
   http://localhost:8080/BookHive/login


---

## Default Login Accounts

| Role     | Username | Password     |
|----------|----------|--------------|
| Admin    | admin    | admin123     |
| Customer | johndoe  | customer123  |


---

## Troubleshooting

"Cannot resolve symbol javax.servlet"
→ Make sure Tomcat 9 is registered in Tools → Servers

"Table bookhive.books doesn't exist"
→ Run the SQL script first (Step 1)

"Access denied for user root"
→ Wrong password in DBConnection.java

"Port 8080 already in use"
→ Close other apps using port 8080, or change port in Tomcat conf/server.xml

"ClassNotFoundException: com.mysql.cj.jdbc.Driver"
→ Right-click project → Clean and Build to re-download Maven dependencies
