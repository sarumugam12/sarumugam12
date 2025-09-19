import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class StudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String name = request.getParameter("name");
        String className = request.getParameter("class");
        String dept = request.getParameter("dept");
        String phone = request.getParameter("phone");
        String regno = request.getParameter("regno");
        String email = request.getParameter("email");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", "root", "Arumugam");

            String sql = "INSERT INTO students (name, class, dept, phone, regno, email) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, className);
            ps.setString(3, dept);
            ps.setString(4, phone);
            ps.setString(5, regno);
            ps.setString(6, email);

            ps.executeUpdate();
            out.println("<h3>Student Saved Successfully!</h3>");
            out.println("<a href='index.html'>Go Back</a>");

            ps.close();
            con.close();
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
