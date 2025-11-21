package com.booktracker.dao;

import java.sql.*;
import java.util.*;
import com.booktracker.model.Book;

public class BookDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/booktracker";
    private static final String USER = "root";
    private static final String PASS = "Shubham@2003";

    private Connection connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // ➤ Add new book
    public void addBook(Book b) throws Exception {
        Connection con = connect();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO books(title, author, total_pages, pages_read, status) VALUES (?, ?, ?, ?, ?)"
        );

        ps.setString(1, b.getTitle());
        ps.setString(2, b.getAuthor());
        ps.setInt(3, b.getTotalPages());
        ps.setInt(4, b.getPagesRead());
        ps.setString(5, b.getStatus());

        ps.executeUpdate();
        con.close();
    }

    // ➤ Internal method (used by getAllBooks)
    public List<Book> listBooks() throws Exception {
        List<Book> list = new ArrayList<>();

        Connection con = connect();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM books");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Book b = new Book();
            b.setId(rs.getInt("id"));
            b.setTitle(rs.getString("title"));
            b.setAuthor(rs.getString("author"));
            b.setTotalPages(rs.getInt("total_pages"));
            b.setPagesRead(rs.getInt("pages_read"));
            b.setStatus(rs.getString("status"));
            list.add(b);
        }

        con.close();
        return list;
    }

    // ✅ ➤ This is the method your servlet needs
    public List<Book> getAllBooks() throws Exception {
        return listBooks();     // Calls your existing method
    }

    // ➤ Get book by ID
    public Book getBookById(int id) throws Exception {
        Connection con = connect();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        Book b = null;

        if (rs.next()) {
            b = new Book();
            b.setId(rs.getInt("id"));
            b.setTitle(rs.getString("title"));
            b.setAuthor(rs.getString("author"));
            b.setTotalPages(rs.getInt("total_pages"));
            b.setPagesRead(rs.getInt("pages_read"));
            b.setStatus(rs.getString("status"));
        }

        con.close();
        return b;
    }

    // ➤ Update a book
    public void updateBook(Book b) throws Exception {
        Connection con = connect();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE books SET title=?, author=?, total_pages=?, pages_read=? WHERE id=?"
        );

        ps.setString(1, b.getTitle());
        ps.setString(2, b.getAuthor());
        ps.setInt(3, b.getTotalPages());
        ps.setInt(4, b.getPagesRead());
        ps.setInt(5, b.getId());

        ps.executeUpdate();
        con.close();
    }

    // ➤ Delete book
    public void deleteBook(int id) throws Exception {
        Connection con = connect();
        PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    // ➤ Mark book as completed
    public void markCompleted(int id) throws Exception {
        Connection con = connect();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE books SET status='Completed' WHERE id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
