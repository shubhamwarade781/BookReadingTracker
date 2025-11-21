package com.booktracker.servlet;

import com.booktracker.dao.BookDAO;
import com.booktracker.model.Book;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
    throws ServletException, IOException {

        Book b = new Book();
        b.setTitle(request.getParameter("title"));
        b.setAuthor(request.getParameter("author"));
        b.setTotalPages(Integer.parseInt(request.getParameter("totalPages")));
        b.setPagesRead(Integer.parseInt(request.getParameter("pagesRead")));
        b.setStatus("Reading");

        try {
            new BookDAO().addBook(b);
        } catch (Exception e) { e.printStackTrace(); }

        response.sendRedirect("listBooks");
    }
}
