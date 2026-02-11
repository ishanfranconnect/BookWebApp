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

@WebServlet("/editUrl")
public class EditServlet extends HttpServlet {

    private static final String query =
        "UPDATE BOOKDATA SET bookname=?, bookedition=?, BOOKPRICE=? WHERE id=?";

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html");
        PrintWriter po = res.getWriter();

        int id = Integer.parseInt(req.getParameter("id"));
        String bookName = req.getParameter("bookName");
        String bookEdition = req.getParameter("bookEdition");
        float bookPrice = Float.parseFloat(req.getParameter("bookPrice"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/book", "root", "root123");

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, bookName);
            ps.setString(2, bookEdition);
            ps.setFloat(3, bookPrice);
            ps.setInt(4, id);

            int count = ps.executeUpdate();

            if (count == 1) {
                po.println("<h2>Record Edited Successfully</h2>");
            } else {
                po.println("<h2>Edit Failed</h2>");
            }

            po.println("<a href='bookList'>Book List</a>");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
