# MentorMe — JavaBean, JSP, Servlet MVC

MentorMe ialah aplikasi web peer-mentoring menggunakan Java MVC.

## MVC structure (untuk penerangan assignment)
- **Model / JavaBean:** `model/` — `User`, `Student`, `Tutor`, `Booking`, `Availability`, `Review`, `Subject`, `Faculty`, `TutorSubject`. Setiap class mewakili data dan mempunyai private fields serta getter/setter.
- **View / JSP:** `login.jsp`, `register.jsp`, `dashboard.jsp`, `booking.jsp`, `tutors.jsp`, `subjects.jsp`. JSP memaparkan borang, jadual dan maklumat kepada pengguna.
- **Controller / Servlet:** `LoginServlet`, `RegisterServlet`, `DashboardServlet`, `BookingServlet`, `TutorServlet`, `SubjectServlet`, `BookingStatusServlet`, `LogoutServlet`. Servlet menerima request, membuat validation, memanggil DAO dan memilih JSP/redirect.
- **DAO:** `dao/` — SQL dan operasi pangkalan data diasingkan daripada Servlet.
- **Database:** `database/schema.sql` — lapan jadual yang sepadan dengan ERD.

## ERD mapping
| ERD table | JavaBean / DAO |
|---|---|
| users | `User`, `Student`, `UserDAO` |
| tutor_profile | `Tutor`, `TutorDAO` |
| booking | `Booking`, `BookingDAO` |
| review | `Review` |
| availability | `Availability` |
| tutor_subject | `TutorSubject` |
| subject | `Subject`, `SubjectDAO` |
| faculty | `Faculty` |

`booking.student_id` references `users.user_id` for a user with role `STUDENT`, as shown in the supplied ERD. `tutor_profile.user_id` references the tutor's user account.

## Required storyboard pages
1. **Login / Logout:** `login.jsp`, `LogoutServlet`.
2. **User registration:** `register.jsp`, required-field validation in `RegisterServlet`.
3. **Information Management (CRUD):** `subjects.jsp` and `SubjectServlet` demonstrate Create, Read, Update and Delete for subject records (ADMIN role).
4. **Dashboard:** `dashboard.jsp` shows the logged-in user, role and booking overview.

These JSP files are HTML-based page mockups backed by Servlet routes; they are not screenshots.

## Run locally
Requirements: JDK 17, Maven 3.8+, MySQL 8+, Apache Tomcat 10.1+.

1. Import this folder as a Maven project in NetBeans.
2. Run `database/schema.sql` in MySQL/phpMyAdmin.
3. Configure MySQL using environment variables (optional):
   - `MENTORME_DB_URL` (default `jdbc:mysql://localhost:3306/mentorme_db?useSSL=false&serverTimezone=UTC`)
   - `MENTORME_DB_USER` (default `root`)
   - `MENTORME_DB_PASSWORD` (default empty)
4. Build with `mvn clean package`.
5. Deploy `target/MentorMe.war` to Tomcat 10.1+.
6. Open `http://localhost:8080/MentorMe/`.

## Notes
- Tutor registration automatically creates a `tutor_profile` row.
- Passwords are hashed with BCrypt for new registrations. Existing plain-text records are accepted temporarily by the login check; migrate them to BCrypt before production.
- Subject CRUD is restricted to ADMIN. To test, create an ADMIN user manually in the `users` table after registering, or update a test account's role.
- Availability and review JavaBeans are included to represent the ERD entities; their full user-facing management workflows can be developed as an extension.
