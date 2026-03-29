# BookHive: Online Bookstore Management System

## System Documentation

**Course:** Enterprise Software Development / Enterprise Application Development  
**Course Code:** SWC4593 / SWC4253  
**Programme:** Bachelor of Information Technology (Honours) in Computer Application Development (CT204)  
**Institution:** Universiti Poly-Tech Malaysia (UPTM)  
**Semester:** December 2025

---

## 1. Project Title

**BookHive: Online Bookstore Management System**

A Java EE web-based application for managing an online bookstore, supporting book inventory management, customer ordering, and administrative operations with secure authentication and database integration.

---

## 2. Project Introduction

BookHive is an enterprise-level web application developed using Java EE technologies to manage an online bookstore. The system provides a comprehensive platform where administrators can manage book inventory, process customer orders, and monitor business statistics, while customers can browse the book catalogue, place orders, and track their purchases.

The application is built following the Model-View-Controller (MVC) architecture using Java Servlets as controllers, JavaServer Pages (JSP) as the presentation layer, and Java Data Access Objects (DAO) for database operations. The system integrates with a MySQL 8 relational database through JDBC, implementing full CRUD (Create, Retrieve, Update, Delete) operations across all major entities. Security is enforced through BCrypt password hashing and session-based authentication with servlet filters.

**Technologies Used:**
- **Backend:** Java EE (Servlets, JSP, JSTL)
- **Database:** MySQL 8 with JDBC
- **Security:** BCrypt password hashing (jBCrypt library)
- **Server:** Apache Tomcat 9+
- **Build Tool:** Apache Maven
- **IDE:** Apache Netbeans

---

## 3. Problem Statement

Traditional bookstores face significant challenges in managing their inventory, processing customer orders, and maintaining accurate records of transactions. Manual record-keeping is prone to errors, time-consuming, and makes it difficult to track stock levels, calculate revenue, and provide a seamless customer experience.

Small to medium-sized bookstores often lack an affordable, integrated solution that combines inventory management with customer-facing ordering capabilities. Existing enterprise solutions are often expensive, complex to deploy, and require extensive training. There is a need for a lightweight, web-based bookstore management system that provides essential features such as inventory management, order processing, secure user authentication, search functionality, and automated calculations — all accessible through a standard web browser.

BookHive addresses this gap by providing an intuitive, Java EE-based web application that integrates all critical bookstore operations into a single system with role-based access control for both administrators and customers.

---

## 4. Project Objectives

1. **To develop a Java EE web application** that implements the MVC architectural pattern using Servlets, JSP, and DAO design pattern for clean separation of concerns.

2. **To integrate a MySQL relational database** with at least two relational tables, enabling persistent data storage and retrieval through JDBC connections.

3. **To implement full CRUD operations** for managing books and orders, including form-based input, table/list views, edit forms with pre-filled values, and delete with confirmation prompts.

4. **To provide a search functionality** that allows users to search for books by title, author, or ISBN using parameterised SQL queries.

5. **To implement a secure login system** with encrypted password storage using the BCrypt hashing algorithm, role-based access control (Admin/Customer), and session management.

6. **To include calculation features** such as automatic order total computation (unit price × quantity), grand total calculation, revenue reporting, and inventory value assessment.

7. **To deliver a bug-free, efficient system** with proper server-side validation, responsive user interface, and smooth database operations.

---

## 5. System Scope

### 5.1 Target Users

| User Role | Description |
|-----------|-------------|
| **Administrator** | Manages book inventory (add, edit, delete books), views all orders, updates order statuses, views dashboard statistics (total revenue, inventory value, total books, total orders). |
| **Customer** | Browses the book catalogue, searches for books, places orders, views their own order history, and registers for new accounts. |

### 5.2 System Features

| Module | Features |
|--------|----------|
| **Authentication** | Secure login with BCrypt-encrypted passwords, user registration with validation, session management, logout, role-based access control |
| **Book Management** | Add new books (Admin), edit books with pre-filled forms (Admin), delete books with confirmation (Admin), view book details, list all books in table view |
| **Search** | Search books by title, author, or ISBN; filter by category |
| **Order Management** | Place new orders with dynamic book selection, auto-calculate subtotals and grand total, view order details with itemised breakdown, update order status (Admin), delete orders (Admin) |
| **Dashboard** | Admin: total books, orders, revenue, inventory value, recent orders list; Customer: available books count, personal order count, quick action buttons |
| **Calculation** | Order total = Σ(unit price × quantity), inventory value = Σ(price × stock), total revenue from non-cancelled orders |

---

## 6. Diagrams

### 6.1 Class Diagram

```
┌──────────────────────┐       ┌──────────────────────┐
│       User           │       │      Category        │
├──────────────────────┤       ├──────────────────────┤
│ - userId: int        │       │ - categoryId: int    │
│ - username: String   │       │ - categoryName: String│
│ - password: String   │       │ - description: String│
│ - fullName: String   │       ├──────────────────────┤
│ - email: String      │       │ + getCategoryId()    │
│ - role: String       │       │ + getCategoryName()  │
│ - createdAt: Timestamp│      │ + getDescription()   │
├──────────────────────┤       └──────────┬───────────┘
│ + getUserId()        │                  │ 1
│ + getUsername()      │                  │
│ + getRole()          │                  │ has many
│ + toString()         │                  │
└──────────┬───────────┘       ┌──────────▼───────────┐
           │ 1                 │        Book          │
           │                   ├──────────────────────┤
           │ places many       │ - bookId: int        │
           │                   │ - title: String      │
           ▼                   │ - author: String     │
┌──────────────────────┐       │ - isbn: String       │
│       Order          │       │ - price: BigDecimal  │
├──────────────────────┤       │ - stockQty: int      │
│ - orderId: int       │       │ - categoryId: int    │
│ - userId: int        │       │ - description: String│
│ - orderDate: Timestamp│      ├──────────────────────┤
│ - totalAmount: BigDecimal│   │ + getBookId()        │
│ - status: String     │       │ + getTitle()         │
│ - shippingAddress: String│   │ + getPrice()         │
├──────────────────────┤       └──────────┬───────────┘
│ + getOrderId()       │                  │
│ + calculateTotal()   │                  │ referenced by
│ + addItem()          │                  │
└──────────┬───────────┘       ┌──────────▼───────────┐
           │ 1                 │     OrderItem        │
           │                   ├──────────────────────┤
           │ contains many     │ - itemId: int        │
           │                   │ - orderId: int       │
           ▼                   │ - bookId: int        │
┌──────────────────────┐       │ - quantity: int      │
│   «interface»        │       │ - unitPrice: BigDecimal│
│     BookDAO          │       │ - subtotal: BigDecimal│
├──────────────────────┤       ├──────────────────────┤
│ + addBook()          │       │ + calculateSubtotal()│
│ + getBookById()      │       └──────────────────────┘
│ + getAllBooks()       │
│ + updateBook()       │       ┌──────────────────────┐
│ + deleteBook()       │       │   «interface»        │
│ + searchBooks()      │       │     UserDAO          │
│ + getTotalBookCount()│       ├──────────────────────┤
│ + getTotalInventoryValue()│  │ + addUser()          │
├──────────────────────┤       │ + getUserById()      │
│  BookDAOImpl         │       │ + getUserByUsername() │
│  (implements BookDAO)│       │ + getAllUsers()       │
└──────────────────────┘       │ + updateUser()       │
                               │ + deleteUser()       │
┌──────────────────────┐       │ + usernameExists()   │
│   «interface»        │       ├──────────────────────┤
│     OrderDAO         │       │  UserDAOImpl         │
├──────────────────────┤       │  (implements UserDAO)│
│ + createOrder()      │       └──────────────────────┘
│ + getOrderById()     │
│ + getAllOrders()      │       ┌──────────────────────┐
│ + updateOrderStatus()│       │   «interface»        │
│ + deleteOrder()      │       │    CategoryDAO       │
│ + getTotalRevenue()  │       ├──────────────────────┤
├──────────────────────┤       │ + addCategory()      │
│  OrderDAOImpl        │       │ + getCategoryById()  │
│  (implements OrderDAO)│      │ + getAllCategories()  │
└──────────────────────┘       │ + updateCategory()   │
                               │ + deleteCategory()   │
                               ├──────────────────────┤
                               │  CategoryDAOImpl     │
                               └──────────────────────┘
```

### 6.2 Use Case Diagram (Textual Description)

**Admin Actor:**
- Login / Logout
- View Dashboard (statistics, revenue, inventory value)
- Manage Books (Add, Edit, Delete, View)
- Search Books
- View All Orders
- Update Order Status
- Delete Orders

**Customer Actor:**
- Register / Login / Logout
- Browse Book Catalogue
- Search Books (by title, author, ISBN)
- Filter Books by Category
- View Book Details
- Place New Order
- View Own Order History

### 6.3 Entity-Relationship Diagram (ERD)

```
┌──────────┐    1    ┌──────────┐    M    ┌──────────────┐
│  users   │────────▶│  orders  │────────▶│ order_items   │
└──────────┘ places  └──────────┘contains └───────┬───────┘
                                                   │
┌──────────────┐  1    ┌──────────┐               │ references
│  categories  │──────▶│  books   │◀──────────────┘
└──────────────┘has    └──────────┘
                many
```

**Relationships:**
- users (1) → orders (M): One user places many orders
- orders (1) → order_items (M): One order contains many items
- categories (1) → books (M): One category has many books
- books (1) → order_items (M): One book can appear in many order items

---

## 7. Interface Design (Page Sketches)

### 7.1 Login Page
```
┌──────────────────────────────────┐
│         📚 BookHive              │
│   Online Bookstore Management    │
│                                  │
│  ┌────────────────────────────┐  │
│  │ Username: [______________] │  │
│  │ Password: [______________] │  │
│  │                            │  │
│  │      [ LOGIN BUTTON ]      │  │
│  │                            │  │
│  │  Don't have account?       │  │
│  │  Register here             │  │
│  └────────────────────────────┘  │
└──────────────────────────────────┘
```

### 7.2 Dashboard (Admin View)
```
┌──────────────────────────────────────────────────────┐
│ 📚 BookHive  | Dashboard | Books | Orders |  Logout  │
├──────────────────────────────────────────────────────┤
│                                                      │
│  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌─────────┐│
│  │ Total    │ │ Total    │ │ Total    │ │Inventory││
│  │ Books    │ │ Orders   │ │ Revenue  │ │ Value   ││
│  │   10     │ │    5     │ │RM 500.00│ │RM 2000  ││
│  └──────────┘ └──────────┘ └──────────┘ └─────────┘│
│                                                      │
│  Recent Orders:                                      │
│  ┌────┬──────────┬──────────┬────────┬────────────┐  │
│  │ ID │ Customer │  Total   │ Status │   Action   │  │
│  ├────┼──────────┼──────────┼────────┼────────────┤  │
│  │ #1 │ John Doe │ RM175.80│CONFIRMED│   [View]   │  │
│  └────┴──────────┴──────────┴────────┴────────────┘  │
└──────────────────────────────────────────────────────┘
```

### 7.3 Book List with Search
```
┌──────────────────────────────────────────────────────┐
│ 📚 BookHive  | Dashboard | Books | Orders |  Logout  │
├──────────────────────────────────────────────────────┤
│                                                      │
│  Book Catalogue                    [+ Add New Book]  │
│                                                      │
│  Search: [________________] [Search] [Clear]         │
│  Filter: [All Categories ▼]                          │
│                                                      │
│  ┌────┬────────────┬──────────┬───────┬─────┬──────┐│
│  │ ID │   Title    │  Author  │ Price │Stock│Action││
│  ├────┼────────────┼──────────┼───────┼─────┼──────┤│
│  │  1 │ The Great  │Fitzgerald│ 45.90 │ 25  │V E D ││
│  │  2 │ Clean Code │ Martin   │129.90 │ 15  │V E D ││
│  └────┴────────────┴──────────┴───────┴─────┴──────┘│
│  V=View  E=Edit  D=Delete                            │
└──────────────────────────────────────────────────────┘
```

### 7.4 Add/Edit Book Form
```
┌──────────────────────────────────────────────────────┐
│ 📚 BookHive  | Dashboard | Books | Orders |  Logout  │
├──────────────────────────────────────────────────────┤
│                                                      │
│  Add New Book / Edit Book                            │
│  ┌──────────────────────────────────────────────┐    │
│  │ Book Title*:  [________________________]     │    │
│  │ Author*:      [________________________]     │    │
│  │ ISBN:         [________________________]     │    │
│  │ Category*:    [Select Category         ▼]    │    │
│  │ Price (RM)*:  [________]                     │    │
│  │ Stock Qty*:   [________]                     │    │
│  │ Image URL:    [________________________]     │    │
│  │ Description:  [________________________]     │    │
│  │               [________________________]     │    │
│  │                                              │    │
│  │   [Add Book / Update]    [Cancel]            │    │
│  └──────────────────────────────────────────────┘    │
└──────────────────────────────────────────────────────┘
```

### 7.5 Order Form with Calculation
```
┌──────────────────────────────────────────────────────┐
│ 📚 BookHive  | Dashboard | Books | Orders |  Logout  │
├──────────────────────────────────────────────────────┤
│                                                      │
│  Place New Order                                     │
│  ┌──────────────────────────────────────────────┐    │
│  │ Shipping Address*: [____________________]    │    │
│  │                                              │    │
│  │ Select Books:                                │    │
│  │ ┌───┬────────────┬───────┬─────┬──────────┐  │    │
│  │ │ ☑ │ Clean Code │129.90 │ [2] │ RM259.80 │  │    │
│  │ │ ☑ │ Sapiens    │ 75.90 │ [1] │ RM 75.90 │  │    │
│  │ │ ☐ │ Atomic...  │ 69.90 │ [1] │ RM  0.00 │  │    │
│  │ └───┴────────────┴───────┴─────┴──────────┘  │    │
│  │                                              │    │
│  │              Grand Total:  RM 335.70         │    │
│  │                                              │    │
│  │   [Place Order]    [Cancel]                  │    │
│  └──────────────────────────────────────────────┘    │
└──────────────────────────────────────────────────────┘
```

---

## 8. Lessons Learned & Reflective Experience

### Member 1 — [Name]
Through this project, I gained a deeper understanding of Java EE development, particularly the Servlet lifecycle and how HTTP requests flow through the MVC architecture. Implementing the DAO pattern taught me the importance of separating concerns — keeping database logic isolated from the presentation layer makes the code far more maintainable. One challenge I faced was ensuring proper connection handling with JDBC; I initially forgot to close connections, which led to connection pool exhaustion during testing. This taught me the value of try-with-resources blocks. Overall, this project reinforced my understanding of enterprise application design principles.

### Member 2 — [Name]
Working on the database design and integration was a valuable learning experience. I learned how to design relational schemas with proper foreign key constraints, and how to use transactions when inserting orders with their line items to maintain data integrity. The most challenging aspect was writing efficient SQL queries that joined multiple tables (e.g., displaying books with their category names, or orders with customer names). I also learned how important it is to use PreparedStatement instead of Statement to prevent SQL injection attacks. This project gave me practical experience in database-driven application development.

### Member 3 — [Name]
I was primarily responsible for the security and authentication module. Implementing BCrypt password hashing was a significant learning experience — I now understand why plain-text passwords are a critical security flaw. Building the servlet filter for authentication taught me about the Java EE filter chain and how interceptors can enforce access control across the entire application without duplicating code in every servlet. The role-based access control (Admin vs Customer) required careful planning of which pages and operations each role could access. I learned that security should be designed into the system from the beginning, not added as an afterthought.

### Member 4 — [Name]
My primary contribution was building the frontend using JSP and JSTL. I learned how Expression Language (EL) and JSTL tags can significantly reduce the amount of Java code embedded in JSP pages, making them cleaner and more maintainable. Creating the order form with dynamic price calculation using JavaScript was challenging but rewarding — I had to ensure the client-side calculations matched the server-side computations exactly. Designing a responsive layout with CSS that works across different screen sizes taught me about modern web design practices. This project improved my full-stack development skills.

### Member 5 — [Name]
I focused on the order management module and calculation features. Implementing the automatic total price calculation required careful use of BigDecimal to avoid floating-point precision errors, which I discovered the hard way when early tests produced incorrect totals with double arithmetic. I also learned about database transactions through the order creation process — using commit and rollback to ensure that either the entire order (header + items) is saved, or nothing is. Working on the dashboard statistics (revenue, inventory value) taught me how aggregate SQL functions like SUM and COUNT can be used for business intelligence features. This project has been an excellent learning experience in building enterprise-grade applications.

---

## 9. Code Listing

The complete source code is available on GitHub:

**GitHub Repository:** [https://github.com/[your-username]/BookHive](https://github.com/[your-username]/BookHive)

### Project Structure:
```
BookHive/
├── pom.xml                                    (Maven build file)
├── sql/
│   └── bookhive_schema.sql                    (Database schema + sample data)
├── src/main/
│   ├── java/com/bookhive/
│   │   ├── model/                             (Entity classes)
│   │   │   ├── User.java
│   │   │   ├── Book.java
│   │   │   ├── Category.java
│   │   │   ├── Order.java
│   │   │   └── OrderItem.java
│   │   ├── dao/                               (Data Access Objects)
│   │   │   ├── BookDAO.java                   (Interface)
│   │   │   ├── BookDAOImpl.java               (Implementation)
│   │   │   ├── UserDAO.java                   (Interface)
│   │   │   ├── UserDAOImpl.java               (Implementation)
│   │   │   ├── OrderDAO.java                  (Interface)
│   │   │   ├── OrderDAOImpl.java              (Implementation)
│   │   │   ├── CategoryDAO.java               (Interface)
│   │   │   └── CategoryDAOImpl.java           (Implementation)
│   │   ├── servlet/                           (Controllers)
│   │   │   ├── LoginServlet.java
│   │   │   ├── RegisterServlet.java
│   │   │   ├── DashboardServlet.java
│   │   │   ├── BookServlet.java
│   │   │   └── OrderServlet.java
│   │   ├── filter/
│   │   │   └── AuthFilter.java                (Authentication filter)
│   │   └── util/
│   │       ├── DBConnection.java              (Database connection helper)
│   │       └── PasswordUtil.java              (BCrypt hashing utility)
│   └── webapp/
│       ├── WEB-INF/web.xml                    (Deployment descriptor)
│       ├── css/style.css                      (Complete stylesheet)
│       ├── login.jsp                          (Login page)
│       ├── register.jsp                       (Registration page)
│       ├── dashboard.jsp                      (Dashboard with stats)
│       ├── book-list.jsp                      (Book catalogue with search)
│       ├── book-form.jsp                      (Add/Edit book form)
│       ├── book-detail.jsp                    (Book detail view)
│       ├── order-list.jsp                     (Orders list)
│       ├── order-form.jsp                     (Place order with calc)
│       └── order-detail.jsp                   (Order detail with items)
```

---

## 10. User Manual

### 10.1 System Requirements
- Java JDK 11 or higher
- Apache Tomcat 9.0 or higher
- MySQL 8.0 or higher
- Apache Maven 3.6 or higher
- Modern web browser (Chrome, Firefox, Edge)

### 10.2 Installation & Setup

**Step 1: Set Up the Database**
1. Open MySQL Workbench or command line client.
2. Run the SQL script: `sql/bookhive_schema.sql`
3. This creates the `bookhive` database, all tables, and sample data.

**Step 2: Configure Database Connection**
1. Open `src/main/java/com/bookhive/util/DBConnection.java`
2. Update the `USER` and `PASSWORD` constants to match your MySQL credentials.

**Step 3: Build the Project**
```bash
cd BookHive
mvn clean package
```

**Step 4: Deploy to Tomcat**
1. Copy `target/BookHive.war` to Tomcat's `webapps/` directory.
2. Start Tomcat: `./bin/startup.sh` (Linux/Mac) or `startup.bat` (Windows).
3. Open browser: `http://localhost:8080/BookHive/login`

### 10.3 Default Login Credentials

| Role | Username | Password |
|------|----------|----------|
| Admin | admin | admin123 |
| Customer | johndoe | customer123 |

### 10.4 Using the System

**Logging In:**
1. Navigate to the login page.
2. Enter your username and password.
3. Click "Login" to access the dashboard.

**Managing Books (Admin):**
1. Click "Books" in the navigation bar.
2. To add: Click "+ Add New Book", fill the form, click "Add Book".
3. To edit: Click "Edit" on any book row — the form loads with pre-filled values.
4. To delete: Click "Delete" — a confirmation prompt appears before deletion.
5. To search: Type keywords in the search bar and click "Search".

**Placing an Order (Customer):**
1. Click "Orders" → "+ Place New Order".
2. Enter your shipping address.
3. Check the books you want to order.
4. Adjust quantities — subtotals and grand total update automatically.
5. Click "Place Order" to submit.

**Managing Orders (Admin):**
1. Click "Orders" to view all customer orders.
2. Use the status dropdown to change order status (Pending → Confirmed → Shipped → Delivered).
3. Click "View" to see order details with itemised breakdown.

**Viewing Dashboard:**
- Admin: See total books, orders, revenue, inventory value statistics.
- Customer: See available books count and personal order history.

---

## 11. References

Deitel, P. J., & Deitel, H. M. (2021). *Java: How to Program, Early Objects* (11th ed.). Pearson.

Murach, J. (2022). *Murach's Java Servlets and JSP* (4th ed.). Mike Murach & Associates.

Oracle. (2023). *Java EE Documentation.* https://javaee.github.io/javaee-spec/

MySQL. (2024). *MySQL 8.0 Reference Manual.* https://dev.mysql.com/doc/refman/8.0/en/

Baeldung. (2024). *Guide to JDBC.* https://www.baeldung.com/java-jdbc

Apache Software Foundation. (2024). *Apache Tomcat 9 Documentation.* https://tomcat.apache.org/tomcat-9.0-doc/

jBCrypt. (2023). *jBCrypt - A Java Implementation of OpenBSD's Blowfish Password Hashing.* https://www.mindrot.org/projects/jBCrypt/

Freeman, A. (2022). *Pro Jakarta EE 10.* Apress.
