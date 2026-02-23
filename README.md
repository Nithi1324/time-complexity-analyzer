# Time Complexity Analyzer

A full-stack web application that analyzes the time complexity of code snippets. Built with Spring Boot for the backend and plain HTML, CSS, and JavaScript for the frontend.

## Features

- Analyzes time complexity for multiple programming languages (Java, Python, JavaScript, C, C++)
- Detects various complexity patterns:
  - **O(1)** - Constant time (no loops)
  - **O(n)** - Linear time (single loop or simple recursion)
  - **O(n²)** - Quadratic time (two nested loops)
  - **O(n³)** - Cubic time (three nested loops)
  - **O(log n)** - Logarithmic time (halving pattern)
  - **O(n log n)** - Linearithmic time (loop with halving)
  - **O(2^n)** - Exponential time (binary recursion)
- Clean and responsive user interface
- Real-time error handling
- CORS enabled for cross-origin requests

## Project Structure

```
time-complexity-analyzer/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── complexity/
│                   └── analyzer/
│                       ├── TimeComplexityAnalyzerApplication.java
│                       ├── controller/
│                       │   └── AnalyzerController.java
│                       ├── service/
│                       │   └── ComplexityAnalyzerService.java
│                       └── model/
│                           ├── AnalyzeRequest.java
│                           └── AnalyzeResponse.java
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
├── pom.xml
├── .gitignore
└── README.md
```

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Web browser (Chrome, Firefox, Safari, Edge)

## Installation and Running

### Backend Setup

1. Navigate to the project root directory:
```bash
cd time-complexity-analyzer
```

2. Build the project:
```bash
mvn clean install
```

3. Run the Spring Boot application:
```bash
mvn spring-boot:run
```

The backend server will start on `http://localhost:8080`

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Open `index.html` in your web browser, or use a simple HTTP server:

**Using Python:**
```bash
python -m http.server 5500
```

**Using Node.js (http-server):**
```bash
npx http-server -p 5500
```

3. Open your browser and navigate to:
```
http://localhost:5500
```

## API Endpoints

### POST /api/analyze

Analyzes the time complexity of provided code.

**Request:**
```json
{
  "code": "for (int i = 0; i < n; i++) { }",
  "language": "java"
}
```

**Response:**
```json
{
  "complexity": "O(n)",
  "explanation": "Linear time - Single loop or simple recursion detected"
}
```

### GET /api/health

Health check endpoint to verify the API is running.

**Response:**
```
Time Complexity Analyzer API is running
```

## Usage Examples

### Example 1: Single Loop (O(n))
```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}
```

### Example 2: Nested Loops (O(n²))
```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + j);
    }
}
```

### Example 3: Halving Pattern (O(log n))
```java
for (int i = n; i > 0; i /= 2) {
    System.out.println(i);
}
```

### Example 4: Binary Recursion (O(2^n))
```java
int fibonacci(int n) {
    if (n <= 1) return n;
    return fibonacci(n-1) + fibonacci(n-2);
}
```

## Technologies Used

### Backend
- Spring Boot 3.2.0
- Java 17
- Maven

### Frontend
- HTML5
- CSS3
- Vanilla JavaScript
- Fetch API

## Configuration

### CORS Configuration

The backend is configured with `@CrossOrigin(origins = "*")` to allow requests from any origin. For production, update this to specific allowed origins.

### Port Configuration

Default ports:
- Backend: 8080
- Frontend: 5500

To change the backend port, create `application.properties` in `src/main/resources/`:
```properties
server.port=8080
```

## Troubleshooting

### Backend Issues

**Issue:** Port 8080 already in use
**Solution:** Stop the process using port 8080 or change the port in application.properties

**Issue:** Maven build fails
**Solution:** Ensure Java 17+ is installed and JAVA_HOME is set correctly

### Frontend Issues

**Issue:** CORS error when making requests
**Solution:** Ensure the backend is running and CORS is properly configured

**Issue:** Cannot connect to backend
**Solution:** Verify the backend is running on http://localhost:8080 and check the API_URL in script.js

## License

MIT License

## Author

Built with Spring Boot and Vanilla JavaScript
