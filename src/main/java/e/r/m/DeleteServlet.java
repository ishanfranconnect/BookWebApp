package e.r.m;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteurl")
public class DeleteServlet extends HttpServlet{
	private static final String query =
	        "Delete from BOOKDATA WHERE id=?";

	    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

	        res.setContentType("text/html");
	        PrintWriter po = res.getWriter();

	        int id = Integer.parseInt(req.getParameter("id"));
	      

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            Connection con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/book", "root", "root123");

	            PreparedStatement ps = con.prepareStatement(query);
	            ps.setInt(1,id);
	            int count = ps.executeUpdate();

	            if (count == 1) {
	                po.println("<h2>Record Deleted Successfully</h2>");
	            } else {
	                po.println("<h2>Deleted Failed</h2>");
	            }
	            po.println("<a href='index.html'>Home</a>");
	            po.println("<a href='bookList'>Book List</a>");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
}
