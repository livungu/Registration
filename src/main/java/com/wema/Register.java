package com.wema;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Register extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // --- DATABASE CONFIGURATION ---
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";       
    private static final String DB_PASS = "your_password"; 

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("index.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Grab the data from the HTML form
        String firstName = request.getParameter("fname");
        String secondName = request.getParameter("sname");
        String email = request.getParameter("email");

        // 2. Setup Database Variables
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 3. Load the MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 4. Connect to the database
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);

            // 5. THE STRING SQL GOES HERE! (Inside Eclipse, not Workbench)
            String sql = "INSERT INTO registration (fname, sname, email) VALUES (?, ?, ?)";
            
            pstmt = conn.prepareStatement(sql);

            // 6. Insert the form data into the SQL placeholders (?)
            pstmt.setString(1, firstName);
            pstmt.setString(2, secondName);
            pstmt.setString(3, email);

            // 7. Execute the INSERT command
            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                // Database save was successful! Set attributes for success.jsp
                request.setAttribute("fname", firstName);
                request.setAttribute("sname", secondName);
                request.setAttribute("email", email);

                // 8. Forward the user to the success page
                request.getRequestDispatcher("success.jsp").forward(request, response);
            }

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            response.getWriter().println("Error: MySQL Driver not found. Did you add the JAR to WEB-INF/lib?");
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Database connection failed. Check your password and database name.");
        } finally {
            // 9. Close connections
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}