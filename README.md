# Addition Application – Java Servlet

## Project Description
A simple Dynamic Web Application developed using Java Servlets. It accepts two numbers from the user, processes the addition on the server side, and displays the result in the browser.

## Technologies Used
- Java
- Java Servlets
- HTML
- Apache Tomcat 9
- Eclipse IDE
- Maven (if applicable)

## Project Structure
```text
Demo/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── Practice/
│       │           └── AddServlet.java
│       └── webapp/
│           ├── My.html
│           ├── web.xml
│           └── META-INF/
│               └── MANIFEST.MF
├── .gitignore
└── README.md
```

## How It Works
1. The user enters two numbers in the HTML form.
2. The form sends the values to the `/add` servlet.
3. The servlet retrieves the numbers using `request.getParameter()`.
4. The input strings are converted into integers.
5. The servlet calculates their sum.
6. The result is displayed in the browser.

## Servlet Mapping
```java
@WebServlet("/add")
```

## How to Run
1. Clone this repository:
   ```bash
   git clone https://github.com/prathima-1028/Add2Numbers.git
   ```
2. Import the project into Eclipse IDE.
3. Configure Apache Tomcat 9.
4. Run the project on the Tomcat server.
5. Open the HTML page in the browser.
6. Enter two numbers and click the Add button.

## Example

**Input:**
- First Number: 10
- Second Number: 20

**Output:**
```text
Addition Result: 30
```

## Concepts Practised
- HTML Forms
- HTTP Request and Response
- Java Servlets
- `request.getParameter()`
- Servlet URL Mapping
- Server-side processing
- Handling user input

## Author
Prathima Koyilada

GitHub: https://github.com/prathima-1028
