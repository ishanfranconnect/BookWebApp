package e.r.m;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editScreen")
public class EditScreenServlet extends HttpServlet{
	private static final String query="SELECT bookname,bookedition,BOOKPRICE from BOOKDATA where id=?";
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
		res.setContentType("text/html");
		PrintWriter po=res.getWriter();
		int id=Integer.parseInt(req.getParameter("id"));
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}  catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		try{
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/book","root","root123");
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			rs.next();
			po.println("<form action='editUrl?id="+id+"' method='post'>");
			po.println("<table>");

			po.println("<tr>");
			po.println("<td>Book Name</td>");
			po.println("<td><input type='text' name='bookName' value='"+rs.getString(1)+"'></td>");
			po.println("</tr>");

			po.println("<tr>");
			po.println("<td>Book Edition</td>");
			po.println("<td><input type='text' name='bookEdition' value='"+rs.getString(2)+"'></td>");
			po.println("</tr>");

			po.println("<tr>");
			po.println("<td>Book price</td>");
			po.println("<td><input type='text' name='bookPrice' value='"+rs.getFloat(3)+"'></td>");
			po.println("</tr>");

			po.println("<tr>");
			po.println("<td><input type='submit' value='Edit'></td>");
			po.println("<td><input type='reset' value='Cancel'></td>");
			po.println("</tr>");

			po.println("</table>");
			po.println("</form>");

			
		} catch(Exception e) {
			e.printStackTrace();
		}
		po.println("<a href='index.html'>Home</a>");
	}
}
