<%@ page import="com.booktracker.dao.*,com.booktracker.model.*" %>

<%
int id = Integer.parseInt(request.getParameter("id"));
Book b = new BookDAO().getBookById(id);
%>

<html>
<body>
<h2>Update Book</h2>

<form action="updateBook" method="post">
<input type="hidden" name="id" value="<%=b.getId()%>">

Title: <input name="title" value="<%=b.getTitle()%>"><br>
Author: <input name="author" value="<%=b.getAuthor()%>"><br>
Total Pages: <input name="totalPages" value="<%=b.getTotalPages()%>"><br>
Pages Read: <input name="pagesRead" value="<%=b.getPagesRead()%>"><br>

<button type="submit">Update</button>
</form>

</body>
</html>
