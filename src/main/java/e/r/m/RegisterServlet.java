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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	
	private static final String query="INSERT INTO BOOKDATA(bookname,bookedition,BOOKPRICE) Values(?,?,?)";
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException {
		res.setContentType("text/html");
		PrintWriter po=res.getWriter();
		String bookName=req.getParameter("bookName");
		String bookEdition=req.getParameter("bookEdition");
		float bookPrice=Float.parseFloat(req.getParameter("bookPrice"));
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}  catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		try{
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/book","root","root123");
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,bookName);
			ps.setString(2, bookEdition);
			ps.setFloat(3, bookPrice);
			int count=ps.executeUpdate();
			if(count==1) {
				po.println("<h2>Record is Registerd successfully</h2>");
			} else {
				po.println("Record is not Registerd successfully");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		po.println("<a href='index.html'>Home</a>");
		po.println("<br>");
		po.println("<a href='bookList'>Book List</a>");
	}
}
