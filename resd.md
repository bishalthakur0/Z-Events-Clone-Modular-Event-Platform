# Z-Events Clone – Modular Event Platform (Inspired by Zuddl)

**Tech Stack:** ReactJS, Spring Boot, PostgreSQL, JWT, Docker, AWS

## 1. Objective
To develop a scalable, modular full-stack event management platform that allows users to create, manage, and attend events. The system supports multiple roles (admin, organizer, speaker, attendee), secure authentication, and flexible modules such as registration, speaker management, scheduling, and feedback.

## 2. Key Features

### Modular Components:
*   **Registration Module:** User sign-up for events with custom forms.
*   **Speaker Management:** CRUD operations for speakers, with session allocation.
*   **Event Scheduling:** Admins/Organizers define event timelines and session details.
*   **Feedback Collection:** Attendees submit ratings and comments post-event.

### Authentication & Authorization:
*   JWT-based secure login.
*   Role-based access control (RBAC) for Admin, Organizer, Speaker, Attendee.

### API & Database:
*   RESTful APIs built using Spring Boot.
*   PostgreSQL integrated with JPA/Hibernate for dynamic schema mapping.

### Deployment & DevOps:
*   Dockerized backend and frontend.
*   Nginx reverse proxy setup for seamless routing.
*   Hosted on AWS EC2 with HTTPS configuration.

## 3. User Roles

| Role       | Permissions                                      |
| :--------- | :----------------------------------------------- |
| **Admin**  | Create/manage all events, users, and modules     |
| **Organizer** | Create events, assign speakers, schedule sessions, view feedback |
| **Speaker** | View and manage their own session info, receive feedback |
| **Attendee** | Register for events, view schedule, submit feedback |

## 4. Non-Functional Requirements

*   **Scalability:** Supports multiple concurrent users and modular scaling.
*   **Security:** JWT, HTTPS, secure API access, input validation.
*   **Performance:** Optimized database queries and component loading.
*   **Maintainability:** Microservice-ready architecture for future expansion.

## 5. Deployment Architecture

*   **Frontend:** ReactJS (Dockerized)
*   **Backend:** Spring Boot REST APIs (Dockerized)
*   **Database:** PostgreSQL
*   **Proxy & Routing:** Nginx reverse proxy
*   **Cloud Hosting:** AWS EC2 (Ubuntu), HTTPS enabled via Let’s Encrypt