<%@ page contentType="text/html;charset=UTF-8" %>
<!doctype html><html><head><title>Register</title><link rel="stylesheet" href="<%=request.getContextPath()%>/style.css"></head>
<body><main class="card"><h1>Create account</h1>
<% if (request.getAttribute("error") != null) { %><p class="error"><%=request.getAttribute("error")%></p><% } %>
<form method="post" action="<%=request.getContextPath()%>/register">
<label>Username<input name="username" required maxlength="50"></label>
<label>Password (minimum 8 characters)<input type="password" name="password" required minlength="8"></label>
<label>Role<select name="role"><option value="teacher">Teacher</option><option value="admin">Admin</option></select></label>
<button type="submit">Register</button></form><p><a href="<%=request.getContextPath()%>/login">Back to login</a></p></main></body></html>
