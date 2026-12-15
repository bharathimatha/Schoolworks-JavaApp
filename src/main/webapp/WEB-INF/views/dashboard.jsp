<%@ page contentType="text/html;charset=UTF-8" %>
<!doctype html><html><head><title>Dashboard</title><link rel="stylesheet" href="<%=request.getContextPath()%>/style.css"></head>
<body><main class="card wide"><header><h1>School Management</h1><form method="post" action="<%=request.getContextPath()%>/logout"><button class="secondary">Logout</button></form></header>
<h2>Welcome, <%=session.getAttribute("username")%></h2><p>Role: <strong><%=session.getAttribute("role")%></strong></p>
<nav><a class="tile" href="<%=request.getContextPath()%>/students">Manage Students</a>
<a class="tile" href="<%=request.getContextPath()%>/teachers">View Teachers</a></nav></main></body></html>
