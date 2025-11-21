package com.booktracker.servlet;

import com.booktracker.dao.BookDAO;
import com.booktracker.model.Book;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/updateBook")
public class UpdateBookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        Book b = new Book();
        b.setId(Integer.parseInt(request.getParameter("id")));
        b.setTitle(request.getParameter("title"));
        b.setAuthor(request.getParameter("author"));
        b.setTotalPages(Integer.parseInt(request.getParameter("totalPages")));
        b.setPagesRead(Integer.parseInt(request.getParameter("pagesRead")));

        try {
            new BookDAO().updateBook(b);
        } catch (Exception ex) { ex.printStackTrace(); }

        response.sendRedirect("listBooks");
    }
}
