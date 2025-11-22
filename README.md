# Task 2 – REST API Client (Java)

This project is a simple Java console application that consumes a **public REST API** (Open-Meteo)
to fetch **current weather data** and display it in a structured format.

It demonstrates:
- Making HTTP GET requests in Java
- Reading response streams
- Parsing JSON text (basic parsing without external libraries)
- Displaying clean, structured output

## ✅ Requirements

- Java 8 or later
- Internet connection

## 📥 Files

- `WeatherApiClient.java` – main Java source code
- `README.md` – documentation

## ▶️ How to Compile and Run

Open a terminal/command prompt in the project folder.

### 1. Compile:

```bash
javac WeatherApiClient.java
```

### 2. Run (using default Hyderabad coordinates):

```bash
java WeatherApiClient
```

### 3. Run with custom latitude and longitude:

```bash
java WeatherApiClient 17.3850 78.4867
```

The program will:
- Print the API URL used
- Show a truncated piece of the raw JSON response
- Parse and display:
  - Timezone
  - Current temperature
  - Wind speed

## 🧠 Notes

- This example avoids external JSON libraries to keep deployment simple.
- For real-world projects, consider using libraries like **Gson** or **Jackson** for robust JSON parsing.

## 📄 Assignment Mapping

- **Task Name:** REST API Client  
- **Requirement:** "WRITE A JAVA APPLICATION THAT CONSUMES A PUBLIC REST API AND DISPLAYS THE DATA IN A STRUCTURED FORMAT."  
- **Deliverable:** A Java program that handles HTTP requests and parses JSON responses.
