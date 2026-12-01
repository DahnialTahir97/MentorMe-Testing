<%@ page contentType="text/html;charset=UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Book a Session | MentorMe</title><link rel="stylesheet" href="css/style.css"></head><body>
<%@ include file="includes/header.jspf" %><main class="container narrow">
<div class="hero"><span class="eyebrow">BOOKING</span><h1>Request a mentoring session</h1><p>Select a tutor and your preferred date. The request will be saved with PENDING status.</p></div>
<c:if test="${not empty error}"><div class="error">${error}</div></c:if>
<form class="card form" method="post" action="booking">
<label>Tutor</label><select name="tutorProfileId" required><option value="">Choose a tutor</option><c:forEach var="t" items="${tutors}"><option value="${t.tutorProfileId}">${t.fullName} — RM ${t.hourlyRate}/hour</option></c:forEach></select>
<label>Availability ID (optional)</label><input type="number" name="availabilityId" min="1" placeholder="Enter availability ID if provided">
<label>Session date</label><input type="date" name="sessionDate" required><button type="submit">Send booking request</button>
</form></main></body></html>
