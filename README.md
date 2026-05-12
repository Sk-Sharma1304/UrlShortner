URL Shortner - My First Full-Stack Project
Hi there! I'm Sumit, and this is my first complete full-stack application. URL Hugger is a tool designed to make links more manageable by shortening them and providing a rich metadata preview (title, description, and image) from the target website.

Features
1.Link Shortening: Instantly convert long, cumbersome URLs into clean 6-character short links.
2.Smart Metadata Extraction: Automatically scrapes the web to find the Page Title, Description, and Open Graph (OG) Images.
3.Dual-Theme UI: A beautiful toggle between Light and Dark modes with smooth transitions.
4.Responsive Design: Works perfectly on desktops and mobile devices thanks to a "Glassmorphism" card layout.
5.Redirection Engine: A working backend logic that takes your short code and sends you to the original destination.

Tech Stack

Frontend: HTML5, CSS3 (using Modern CSS Variables), and Vanilla JavaScript (ES6+).
Backend: Java 17+ with Spring Boot.
Web Scraping: Jsoup library for parsing HTML metadata.
Data Handling: RESTful API architecture with JSON requests/responses.
Build Tool: Maven.

Visual Structure

This project is organized to keep the frontend and backend separate but connected:

UrlShortner/
├── src/main/java/com/sk/UrlShortner/
│   ├── controller/      # API Endpoints & Redirection Logic
│   ├── service/         # The "Brain": Scrapes data & generates codes
│   ├── dto/             # Request & Response data structures
│   └── UrlShortnerApplication.java  # Main Entry Point
├── src/main/resources/
│   └── static/          # Frontend Web Assets
│       ├── css/         # Style sheets (Dark/Light mode logic)
│       ├── js/          # Frontend logic & fetch() calls
│       └── index.html   # The single-page UI
└── pom.xml              # Project dependencies (Spring, Jsoup, Lombok)


Quick Start

To get this running on your local machine:
1.Clone the Repository: Download the project files.
2.Open in IDE: Open the folder in IntelliJ IDEA or Eclipse.
3.Run the Backend: Find UrlShortnerApplication.java, right-click, and select Run.
4.Verify Server: Ensure the console says Started UrlShortnerApplication on port 8080.
5.Open the App: Navigate to http://localhost:8080/index.html in your browser.
6.Hug a Link: Paste a URL (e.g., https://github.com) and watch the magic happen!

Learning Reflection

Building this project taught me several key concepts in software development:
a. Full-Stack Connection: Learned how to send data from a browser to a Java server using the fetch API.
b. Cross-Origin Resource Sharing (CORS): Solved the common "Port Mismatch" error between the frontend and backend.
c. DOM Manipulation: Used JavaScript to dynamically update the page without refreshing it.
d. State Management: Managed user preferences (Dark Mode) using localStorage.
e. API Design: Understood the importance of structured Request and Response objects (DTOs).

Developed by Sumit Kumar
