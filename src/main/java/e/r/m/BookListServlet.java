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

@WebServlet("/bookList")
public class BookListServlet extends HttpServlet{
	private static final String query="SELECT id,bookname,bookedition,BOOKPRICE from BOOKDATA";
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
		res.setContentType("text/html");
		PrintWriter po=res.getWriter();
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}  catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		try{
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/book","root","root123");
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			po.println("<table>");
			po.println("<tr>");
			po.println("<th>Book Id</th>");
			po.println("<th>Book Name</th>");
			po.println("<th>Book Edition</th>");
			po.println("<th>Book Price</th>");
			po.println("<th>Edit</th>");
			po.println("<th>Delete</th>");
			po.println("</tr>");
			while(rs.next()) {
				po.println("<tr>");
				po.println("<td>"+rs.getInt(1)+"</td>");
				po.println("<td>"+rs.getString(2)+"</td>");
				po.println("<td>"+rs.getString(3)+"</td>");
				po.println("<td>"+rs.getInt(4)+"</td>");
				po.println("<td><a href='editScreen?id="+rs.getInt(1)+"'>Edit</a></td>");
				po.println("<td><a href='deleteurl?id="+rs.getInt(1)+"'>Delete</a></td>");
				po.println("</tr>");
			}
			po.println("</table>");
		} catch(Exception e) {
			e.printStackTrace();
		}
		po.println("<a href='index.html'>Home</a>");
		
	}
}
