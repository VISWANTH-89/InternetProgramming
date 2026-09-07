import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/MovieServlet")
public class MovieServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Get form values
        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String movie = request.getParameter("movie");
        String theater = request.getParameter("theater");
        String date = request.getParameter("date");
        String time = request.getParameter("time");
        String seatType = request.getParameter("seatType");
        String ticketsStr = request.getParameter("tickets");
        String payment = request.getParameter("payment");

        // Convert tickets to integer
        int tickets = Integer.parseInt(ticketsStr);

        // Set response type
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Display booking confirmation in a table
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Booking Confirmation</title>");

        out.println("<style>");
        out.println("body {");
        out.println("font-family: Arial, sans-serif;");
        out.println("background-color: #f2f2f2;");
        out.println("padding: 20px;");
        out.println("}");

        out.println(".container {");
        out.println("width: 600px;");
        out.println("max-width: 100%;");
        out.println("margin: 30px auto;");
        out.println("background: white;");
        out.println("padding: 25px;");
        out.println("border-radius: 10px;");
        out.println("box-shadow: 0 0 10px gray;");
        out.println("}");

        out.println("h1 { color: green; text-align: center; margin-bottom: 20px; }");
        out.println("h3 { color: #333; margin-top: 25px; margin-bottom: 10px; text-align: center; }");
        
        out.println("table {");
        out.println("width: 100%;");
        out.println("border-collapse: collapse;");
        out.println("margin-bottom: 15px;");
        out.println("}");

        out.println("th, td {");
        out.println("border: 1px solid #ddd;");
        out.println("padding: 10px;");
        out.println("text-align: left;");
        out.println("}");

        out.println("th {");
        out.println("background-color: transparent;");
        out.println("color: #333;");
        out.println("}");

        out.println("</style>");
        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<h1>Booking Successful!</h1>");

        // Main details table
        out.println("<table>");
        out.println("<tr><th>Field</th><th>Details</th></tr>");
        out.println("<tr><td>Name</td><td>" + name + "</td></tr>");
        out.println("<tr><td>Mobile Number</td><td>" + mobile + "</td></tr>");
        out.println("<tr><td>Movie</td><td>" + movie + "</td></tr>");
        out.println("<tr><td>Theater Name</td><td>" + theater + "</td></tr>");
        out.println("<tr><td>Date</td><td>" + date + "</td></tr>");
        out.println("<tr><td>Show Time</td><td>" + time + "</td></tr>");
        out.println("<tr><td>Seat Type</td><td>" + seatType + "</td></tr>");
        out.println("<tr><td>Number of Tickets</td><td>" + tickets + "</td></tr>");
        out.println("<tr><td>Payment Method</td><td>" + payment + "</td></tr>");
        out.println("</table>");

        // Booked show title
        out.println("<h3>Booked Show Summary</h3>");

        // Row table showing booked show and ticket holder details
        out.println("<table>");
        out.println("<tr><th>Row ID</th><th>Show / Movie</th><th>Booked By</th><th>Contact</th><th>Show Details</th></tr>");
        out.println("<tr>");
        out.println("<td>1</td>");
        out.println("<td>" + movie + "</td>");
        out.println("<td>" + name + "</td>");
        out.println("<td>" + mobile + "</td>");
        out.println("<td>" + date + " at " + time + " | " + tickets + " " + seatType + " Ticket(s)</td>");
        out.println("</tr>");
        out.println("</table>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("index.html");
    }
}