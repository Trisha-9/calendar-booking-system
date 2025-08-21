# Calendar Booking System

## Setup Instructions
### Prerequisites
- Java 17+
- Maven 3.6+
- Git

## Assumptions
### Availability Window
Each calendar owner defines a daily availability window. This availability is assumed to remain consistent for all the days that the owner chooses to be available.

### Day-Based Scheduling
Availability is specified on a per-day-of-week basis. Invitees can only book slots on the days selected by the owner.

### Fixed Slot Duration
Appointments are restricted to fixed one-hour slots. Bookings can only start at the beginning of an hour. Partial-hour bookings are not supported.

### Data Storage
The system uses in-memory storage. This means data is available only while the application is running and is cleared once the application is restarted.

### Authentication
Authentication and user management are outside the scope of this implementation. It is assumed that the calendar owner is already authenticated in the system.

## API Documentation
Base URL: `http://localhost:8080`

---

### 1. Owner Management

#### Create Owner
**POST** `/api/owners`

**Request**
```json
{
  "id": "owner1",
  "name": "Rajesh Kumar",
  "email": "rajesh.kumar@example.com"
}
```
**Response**
```json
{
"id": "owner1",
"name": "Rajesh Kumar",
"email": "rajesh.kumar@example.com"
}
```

#### Create Invitee
**POST** `/api/invitees`

**Request**
```json
{
  "id": "invitee1",
  "name": "Anjali Verma",
  "email": "anjali.verma@example.com"
}
```
**Response**
```json
{
  "id": "invitee1",
  "name": "Anjali Verma",
  "email": "anjali.verma@example.com"
}
```

#### Availability Management
**POST** `/api/availability`

**Request**
```json
{
  "ownerId": "owner1",
  "daysOfWeek": ["MONDAY", "TUESDAY", "WEDNESDAY"],
  "startTime": "09:00",
  "endTime": "17:00",
  "timeZone": "Asia/Kolkata"
}
```
**Response**
```json
{
  "id": "68a75f192ad9088533785622",
  "ownerId": "owner1",
  "daysOfWeek": ["WEDNESDAY", "MONDAY", "TUESDAY"],
  "startTime": "09:00:00",
  "endTime": "17:00:00",
  "timeZone": "Asia/Kolkata"
}
```

#### Fetch All Availability
**GET** `/api/availability`

**Response**
```json
[
  {
    "id": "68a6ca3bbea85411cf16a6c9",
    "ownerId": "owner1",
    "daysOfWeek": ["WEDNESDAY", "MONDAY", "TUESDAY"],
    "startTime": "09:00:00",
    "endTime": "17:00:00",
    "timeZone": "Asia/Kolkata"
  }
]
```

#### Fetch All Availability
**GET** `/api/appointments/available?ownerId=owner1&date=2025-10-08`

**Response**
```json
[
  {"start": "09:00:00", "end": "10:00:00"},
  {"start": "10:00:00", "end": "11:00:00"},
  {"start": "11:00:00", "end": "12:00:00"}
]
```

#### Availability Management
**POST** `/api/appointments`

**Request**
```json
{
  "ownerId": "owner2",
  "inviteeId": "invitee1",
  "date": "2025-08-22",
  "startTime": "11:00",
  "inviteeEmail": "anjali.verma@example.com",
  "description": "Project discussion"
}
```

#### Availability Management
**GET** `/api/appointments/upcoming/owner3`

**Response**
```json
[
  {
    "id": "68a6dde8fdbb96fc71b0daec",
    "ownerId": "owner3",
    "ownerName": "Priya Gupta",
    "ownerEmail": "priya.gupta@example.com",
    "date": "2025-08-29",
    "startTime": "12:00:00",
    "endTime": "13:00:00",
    "inviteeId": "invitee5",
    "inviteeName": "Ravi Patel",
    "inviteeEmail": "ravi.patel@example.com",
    "notes": "appointment for testing"
  }
]
```



## Running Tests
### Run All Tests
You can run the complete test suite with:
```bash
mvn test
```

### Test Frameworks Used
- **JUnit 5** – for writing unit tests
- **Mockito** – for mocking dependencies (where applicable)

### Test Coverage
The tests include the following scenarios:
- **Owner availability setup**: verifies that availability is created and retrieved correctly.
- **Search available slots**: ensures correct generation of hourly slots within availability.
- **Valid appointment booking**: booking a free slot succeeds.
- **Double booking prevention**: booking an already reserved slot fails.
- **Invalid slot booking**: attempts to book partial-hour or out-of-range slots are rejected.
- **Upcoming appointments**: ensures correct listing of all future appointments for an owner.


## Design Notes

### Architecture
The application follows a layered architecture for separation of concerns:
- **Controller Layer**: Exposes REST APIs and handles HTTP requests/responses.
- **Service Layer**: Contains business logic such as slot validation, booking rules, and availability checks.
- **Repository Layer**: Provides in-memory data storage for owners, invitees, availability, and appointments.

### Design Patterns
- **Repository Pattern**: Used to abstract persistence logic. Currently in-memory, but can be extended to a database in the future.
- **Service Layer Abstraction**: Business rules are encapsulated in services, making the application easier to test and maintain.

### Data Model
- **Owner**: Represents calendar owners who define availability.
- **Invitee**: Represents users who can book appointments with owners.
- **Availability**: Defines recurring availability windows for owners on specific days of the week.
- **Appointment**: Represents booked slots between owners and invitees.

### Validation Rules
- Appointments are restricted to **hourly slots only**.
- Appointments must fall within the owner’s availability window.
- Double booking of the same slot for an owner is prevented.
- Only whole-hour slots are supported (e.g., 10:00–11:00, not 10:30–11:30).

### Error Handling
- Returns descriptive error messages (with status and timestamp) for invalid requests such as overlapping or unavailable slots.
- Ensures consistency by rejecting requests that fall outside defined availability.

### Extensibility
- **Persistence**: The in-memory repository can easily be replaced by a relational or NoSQL database.
- **Authentication**: Can be integrated using Spring Security to manage multiple users.
- **Custom Slot Durations**: Slot duration could be parameterized instead of fixed at one hour.
- **Recurring Appointments**: Support for recurring bookings can be added in future iterations.  

