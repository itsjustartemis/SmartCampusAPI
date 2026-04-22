Smart Campus REST API

Overview

This project implements a Smart Campus REST API using JAX-RS and an embedded Grizzly HTTP server.
The API allows management of rooms, sensors, and sensor readings.

It follows REST principles:

* Resource-based URLs
* Proper HTTP methods (GET, POST, DELETE)
* JSON data exchange
* Appropriate HTTP status codes

All data is stored in memory using Java collections, as required.

---

How to Run

1. Open the project in NetBeans
2. Run the main class:
   SmartCampusAPI.java
3. The server will start at:
   http://localhost:8081/api/v1/
4. Use Postman or curl to test endpoints

---

API Endpoints

Rooms

* GET /rooms – Get all rooms
* POST /rooms – Create a room
* GET /rooms/{id} – Get a specific room
* DELETE /rooms/{id} – Delete a room

Sensors

* GET /sensors – Get all sensors
* GET /sensors?type=Temperature – Filter sensors
* POST /sensors – Create a sensor

Sensor Readings

* GET /sensors/{id}/readings – Get readings
* POST /sensors/{id}/readings – Add reading

---

Example curl Commands

Create Room

curl -X POST http://localhost:8081/api/v1/rooms -H "Content-Type: application/json" -d "{\"id\":\"LIB-301\",\"name\":\"Library\",\"capacity\":40}"

Get Rooms

curl http://localhost:8081/api/v1/rooms

Create Sensor

curl -X POST http://localhost:8081/api/v1/sensors -H "Content-Type: application/json" -d "{\"id\":\"TEMP-001\",\"type\":\"Temperature\",\"status\":\"ACTIVE\",\"currentValue\":21.5,\"roomId\":\"LIB-301\"}"

Get Sensors

curl http://localhost:8081/api/v1/sensors

Add Reading

curl -X POST http://localhost:8081/api/v1/sensors/TEMP-001/readings -H "Content-Type: application/json" -d "{\"value\":23.5}"

---

Conceptual Questions

JAX-RS Lifecycle

JAX-RS resource classes are instantiated per request by default.
Each HTTP request creates a new instance of the resource class, ensuring thread safety.

---

HATEOAS

HATEOAS allows clients to navigate an API using links provided in responses.
In this project, the discovery endpoint provides links to available resources such as /rooms and /sensors.

---

DELETE Idempotency

DELETE is idempotent because calling it multiple times produces the same result.
Deleting a resource that is already deleted does not change the system state.

---

PathParam vs QueryParam

@PathParam is used to identify a specific resource:
/rooms/{id}

@QueryParam is used for filtering:
/sensors?type=Temperature

---

HTTP 422 vs 404

404 Not Found means the resource does not exist.

422 Unprocessable Entity means the request is valid but contains invalid data, such as referencing a non-existent room.

---

ExceptionMapper

ExceptionMapper is used to separate error handling from business logic.
It converts exceptions into HTTP responses in a clean and reusable way.

---

Logging vs System.out.println

Logging frameworks are preferred over System.out.println because they support log levels, formatting, and configuration.

---

Design Decisions

* In-memory storage using HashMaps
* Sub-resource locator pattern for sensor readings
* Centralized error handling using ExceptionMapper
* Logging implemented using JAX-RS filters

---

Conclusion

This project demonstrates a complete RESTful API with proper structure, validation, error handling, and logging.
It satisfies all coursework requirements.
