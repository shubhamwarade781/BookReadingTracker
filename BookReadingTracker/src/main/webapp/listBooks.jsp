<%@ page import="java.util.*,com.booktracker.model.*" %>

<html>
<body>
<h2>All Books</h2>

<table border="1" cellpadding="8">
<tr>
<th>Title</th>
<th>Author</th>
<th>Pages</th>
<th>Read</th>
<th>Status</th>
<th>Actions</th>
</tr>

<%
List<Book> list = (List<Book>) request.getAttribute("books");
for (Book b : list) {
%>

<tr>
<td><%=b.getTitle()%></td>
<td><%=b.getAuthor()%></td>
<td><%=b.getTotalPages()%></td>
<td><%=b.getPagesRead()%></td>
<td><%=b.getStatus()%></td>

<td>
<a href="updateBook.jsp?id=<%=b.getId()%>">Edit</a> |
<a href="deleteBook?id=<%=b.getId()%>">Delete</a> |
<a href="markCompleted?id=<%=b.getId()%>">Mark Completed</a>
</td>
</tr>

<% } %>

</table>

</body>
</html>
