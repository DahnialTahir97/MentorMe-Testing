<%@ page contentType="text/html;charset=UTF-8" %><!DOCTYPE html><html><head><title>Register | MentorMe</title><link rel="stylesheet" href="css/style.css"></head><body>
<main class="auth"><div class="logo">MentorMe</div><h1>Create your account</h1><p>Join the peer learning community.</p>
<% if(request.getAttribute("error")!=null){ %><div class="error">${error}</div><% } %>
<form method="post" action="register"><label>Full name</label><input name="fullName" maxlength="100" required>
<label>Email</label><input type="email" name="email" maxlength="100" required>
<label>Password (minimum 6 characters)</label><input type="password" name="password" minlength="6" required>
<label>Role</label><select name="role" required><option value="STUDENT">Student</option><option value="TUTOR">Tutor</option><option value="PARENT">Parent</option></select>
<label>Faculty ID (optional)</label><input type="number" name="facultyId" min="1" placeholder="e.g. 1">
<button type="submit">Create account</button></form><p>Already registered? <a href="login">Log in</a></p></main></body></html>
