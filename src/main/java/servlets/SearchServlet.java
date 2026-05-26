package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String query = request.getParameter("query");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlinebookstore",
                    "root",
                    "Aafaq#21"
            );

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM books WHERE name LIKE ?"
            );

            ps.setString(1, "%" + query + "%");

            ResultSet rs = ps.executeQuery();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Search Results</title>");

            out.println(
                    "<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@4.4.1/dist/css/bootstrap.min.css'>"
            );

            out.println("</head>");

            out.println("<body style='padding:40px;'>");

            out.println("<h1>Search Results</h1>");
            out.println("<hr>");

            boolean found = false;

            while(rs.next()) {

                found = true;

                out.println("<div class='card mb-3'>");
                out.println("<div class='card-body'>");

                out.println("<h3>" +
                        rs.getString("name") +
                        "</h3>");

                out.println("<p><strong>Author:</strong> " +
                        rs.getString("author") +
                        "</p>");

                out.println("<p><strong>Price:</strong> ₹" +
                        rs.getInt("price") +
                        "</p>");

                out.println("<p><strong>Stock:</strong> " +
                        rs.getInt("quantity") +
                        "</p>");

                out.println("</div>");
                out.println("</div>");
            }

            if(!found) {
                out.println("<h3>No books found.</h3>");
            }

            out.println(
                    "<a href='index.html' class='btn btn-dark'>Back to Home</a>"
            );

            out.println("</body>");
            out.println("</html>");

            con.close();

        } catch(Exception e) {

            e.printStackTrace();

            out.println("<h2>Error occurred!</h2>");
        }
    }
}
