# OpenLearn LMS (2023 edition)
Free-course learning management system. Java 17, Spring Boot 3.1.5, Spring Security 6.1, JJWT 0.11.5, Hibernate 6.2, MySQL 8 or H2, React 18.2, Router 6.16 and Vite 4.4.9.

See SETUP_GUIDE.md for installation. Backend uses JPA EntityManager in a shared repository rather than separate Spring Data interfaces for each entity. API controller coordinates transactional business operations. Frontend uses React Router and fetch. No payment functionality.

## Demo accounts
All use `Demo1234!`.
- admin@lms.test — approve instructors, enable/disable users, manage categories and courses, view statistics.
- instructor@lms.test — create courses, sections, lessons, quizzes and assignments; download submissions.
- pending@lms.test — cannot create courses until approved.
- student@lms.test — enroll, learn, resume, complete lessons, take quizzes, upload work and review.

## Acceptance walkthrough
1. Login as pending instructor; verify creation unavailable. Login as admin and approve Pending. Login again as Pending and create a course.
2. Login as approved instructor, create a section and a TEXT lesson. Add a VIDEO embed URL and PDF HTTPS resource if desired. Edit and delete unused items. Create a quiz and assignment.
3. Login as student, search Java, enroll, open a lesson, mark complete. Open My Courses and resume; verify progress changes. Submit quiz before timer ends and inspect history. Upload a text file, download it, submit a review. Verify catalog rating and filters.
4. Login as instructor, open Java course editor and download the student submission. Admin can disable student; existing token should no longer authorize requests.

## Design and limitations
Demo data is seeded on an empty accounts table. H2 persists locally. Uploads are stored under backend/uploads when launched from backend. Course deletion is blocked once students enroll, to preserve history. Quiz attempts submitted after the deadline (with 2 seconds transport grace) score zero; abandoned attempts remain unsubmitted. Historical dependencies and demo credentials are unsuitable for public deployment. Before deployment upgrade dependencies, rotate secrets, remove demo seeding, add migrations, pagination, database foreign keys, concurrency controls, audit logs, upload malware scanning, rate limits and automated integration tests. Memory target is an estimate, not a measured benchmark. Source has not been end-to-end executed in the generation environment.
