<%@ page contentType="text/html;charset=UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Subject Management | MentorMe</title><link rel="stylesheet" href="css/style.css"></head><body>
<%@ include file="includes/header.jspf" %><main class="container">
<div class="hero"><span class="eyebrow">INFORMATION MANAGEMENT · CRUD</span><h1>Manage subjects</h1><p>Create, view, update and delete subject records.</p></div>
<c:if test="${not empty error}"><div class="error">${error}</div></c:if>
<c:if test="${sessionScope.currentUser.role == 'ADMIN'}"><form class="card form" method="post" action="subjects">
<h2>Add a subject</h2><label>Subject code</label><input name="subjectCode" maxlength="20" required>
<label>Subject name</label><input name="subjectName" maxlength="100" required>
<label>Faculty ID</label><input type="number" name="facultyId" min="1" required><button type="submit">Add subject</button>
<p class="muted">Use a faculty_id that exists in the Faculty table.</p></form></c:if>
<div class="card"><h2>Subject records</h2><table><thead><tr><th>ID</th><th>Code</th><th>Subject</th><th>Faculty ID</th><c:if test="${sessionScope.currentUser.role == 'ADMIN'}"><th>Action</th></c:if></tr></thead><tbody>
<c:forEach var="s" items="${subjects}"><tr><td>${s.subjectId}</td><td>${s.subjectCode}</td><td>${s.subjectName}</td><td>${s.facultyId}</td><c:if test="${sessionScope.currentUser.role == 'ADMIN'}"><td>
<form method="post" action="subjects" class="inline"><input type="hidden" name="subjectId" value="${s.subjectId}"><input name="subjectCode" value="${s.subjectCode}" maxlength="20" required><input name="subjectName" value="${s.subjectName}" maxlength="100" required><input type="number" name="facultyId" value="${s.facultyId}" min="1" required><button class="small" type="submit">Update</button></form>
<form method="post" action="subjects" class="inline"><input type="hidden" name="action" value="delete"><input type="hidden" name="subjectId" value="${s.subjectId}"><button class="small danger" type="submit" onclick="return confirm('Delete this subject?')">Delete</button></form>
</td></c:if></tr></c:forEach></tbody></table></div>
</main></body></html>
