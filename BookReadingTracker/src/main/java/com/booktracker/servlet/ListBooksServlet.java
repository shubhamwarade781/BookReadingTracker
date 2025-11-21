package com.booktracker.servlet;

import com.booktracker.dao.BookDAO;
import com.booktracker.model.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/listBooks")
public class ListBooksServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            BookDAO dao = new BookDAO();

            // ✅ FIXED → Your DAO uses listBooks(), not getAllBooks()
            List<Book> books = dao.listBooks();  

            request.setAttribute("books", books);
            request.getRequestDispatcher("listBooks.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to load books", e);
        }
    }
}
