package com.booktracker.servlet;

import com.booktracker.dao.BookDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/markCompleted")
public class MarkCompletedServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String idParam = request.getParameter("id");
        if (idParam == null) {
            throw new ServletException("Missing book id");
        }

        try {
            int id = Integer.parseInt(idParam);
            BookDAO dao = new BookDAO();
            dao.markCompleted(id);
        } catch (NumberFormatException e) {
            throw new ServletException("Invalid book id: " + idParam, e);
        } catch (Exception e) {
            throw new ServletException("Unable to mark book as completed", e);
        }

        response.sendRedirect(request.getContextPath() + "/listBooks");
    }
}
