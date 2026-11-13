
# Smart Medical Backend

A Java backend project organized into separate packages for controllers, services, repositories, models, security, configuration, and supporting utilities.

The controller layer is divided into modules for administration, authentication, appointments, doctors, notifications, patients, prescriptions, and users.

## Project Modules

The controller package contains the following classes:

| Controller | Module |
|---|---|
| AdminController.java | Administration |
| AppointmentController.java | Appointments |
| AuthController.java | Authentication |
| DoctorController.java | Doctors |
| NotificationController.java | Notifications |
| PatientController.java | Patients |
| PrescriptionController.java | Prescriptions |
| UserController.java | User Management |

## Project Structure

```text
smart-medical-backend/
└── src/
    └── main/
        └── java/
            └── <base-package>/
                ├── config/
                ├── controller/
                │   ├── AdminController.java
                │   ├── AppointmentController.java
                │   ├── AuthController.java
                │   ├── DoctorController.java
                │   ├── NotificationController.java
                │   ├── PatientController.java
                │   ├── PrescriptionController.java
                │   └── UserController.java
                ├── dto/
                ├── email/
                ├── enums/
                ├── exception/
                ├── model/
                ├── repository/
                ├── security/
                ├── service/
                └── util/
```

## Package Responsibilities

- **config** – Application configuration classes.
- **controller** – Handles incoming application requests.
- **dto** – Data Transfer Objects used to transfer data.
- **email** – Email-related classes and functionality.
- **enums** – Enum definitions used in the application.
- **exception** – Custom exceptions and exception handling.
- **model** – Application domain models.
- **repository** – Data access layer.
- **security** – Security-related implementation.
- **service** – Business logic and application operations.
- **util** – Reusable utility and helper classes.

## Main Modules

- Admin Management
- User Management
- Authentication
- Doctor Management
- Patient Management
- Appointment Management
- Prescription Management
- Notification Management

## Technology Stack

- **Programming Language:** Java
- **Backend Framework:** To be confirmed
- **Database:** To be confirmed
- **Build Tool:** To be confirmed
- **API Style:** To be confirmed

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/Elango-cmd-dev/smart-medical-backend.git
```

### 2. Open the Project

Open the cloned project in your preferred Java IDE, such as IntelliJ IDEA, Eclipse, or Spring Tool Suite.

### 3. Configure the Application

Review the project configuration files and provide any required environment-specific settings, such as database connection details and credentials.

### 4. Install Dependencies

Use the build tool configured in the project to install dependencies.

### 5. Run the Application

Run the application using your IDE or the appropriate build command for the project.

## API Documentation

The application contains separate controllers for its main modules.

Detailed API endpoints, HTTP methods, request formats, and response examples will be added after reviewing the controller mappings.

## Future Improvements to This Documentation

- Add verified framework and dependency versions.
- Add database configuration instructions.
- Document authentication and authorization.
- Add API endpoint details.
- Add sample API requests and responses.
- Add testing instructions.

## Security Note

Never commit passwords, API keys, database credentials, or other sensitive information to GitHub. Use environment variables or local configuration files for secrets.

## GitHub Repository

[Smart Medical Backend](https://github.com/Elango-cmd-dev/smart-medical-backend)
