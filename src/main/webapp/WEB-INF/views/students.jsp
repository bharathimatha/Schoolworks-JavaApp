<%@ page contentType="text/html;charset=UTF-8" %><%@ page import="java.util.List,com.school.Student" %>
<!doctype html><html><head><title>Students</title><link rel="stylesheet" href="<%=request.getContextPath()%>/style.css"></head><body><main class="card wide">
<header><h1>Students</h1><a href="<%=request.getContextPath()%>/dashboard">Dashboard</a></header>
<h2>Add student</h2><form method="post" action="<%=request.getContextPath()%>/students">
<input type="hidden" name="action" value="add"><div class="grid">
<label>Name<input name="name" required></label><label>Age<input type="number" name="age" min="1" max="120" required></label>
<label>Class<input name="className"></label><label>Email<input type="email" name="email"></label><label>Phone<input name="phone"></label></div><button>Add student</button></form>
<h2>Student list</h2><table><tr><th>ID</th><th>Name</th><th>Age</th><th>Class</th><th>Email</th><th>Phone</th><th>Action</th></tr>
<% for (Student.StudentRecord s : (List<Student.StudentRecord>)request.getAttribute("students")) { %>
<tr><td><%=s.id()%></td><td><%=s.name()%></td><td><%=s.age()==null?"":s.age()%></td><td><%=s.className()==null?"":s.className()%></td><td><%=s.email()==null?"":s.email()%></td><td><%=s.phone()==null?"":s.phone()%></td><td>
<form method="post" action="<%=request.getContextPath()%>/students" onsubmit="return confirm('Delete this student?')"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="<%=s.id()%>"><button class="danger">Delete</button></form></td></tr><% } %>
</table></main></body></html>
