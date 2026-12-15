<%@ page contentType="text/html;charset=UTF-8" %>
<!doctype html><html><head><title>School Management - Login</title><link rel="stylesheet" href="<%=request.getContextPath()%>/style.css"></head>
<body><main class="card"><h1>School Management</h1><h2>Login</h2>
<% if ("1".equals(request.getParameter("registered"))) { %><p class="success">Registration successful. Please log in.</p><% } %>
<% if (request.getAttribute("error") != null) { %><p class="error"><%=request.getAttribute("error")%></p><% } %>
<form method="post" action="<%=request.getContextPath()%>/login">
<label>Username<input name="username" required maxlength="50"></label>
<label>Password<input type="password" name="password" required></label>
<button type="submit">Login</button></form><p>New user? <a href="<%=request.getContextPath()%>/register">Register here</a></p></main></body></html>
