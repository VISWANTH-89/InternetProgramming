
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/hidden")
public class HiddenFieldServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Hidden Form Field</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h2>Session Tracking Using Hidden Form Field</h2>");

        out.println("<form action='hidden' method='post'>");

        out.println("Enter your name: ");

        out.println("<input type='text' name='name' required>");

        // Hidden field
        out.println("<input type='hidden' "
                + "name='sessionData' "
                + "value='HiddenFormField'>");

        out.println("<br><br>");

        out.println("<input type='submit' value='Submit'>");

        out.println("</form>");

        out.println("<br>");

        out.println("<a href='index.html'>Home</a>");

        out.println("</body>");
        out.println("</html>");
    }

   
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String sessionData =
                request.getParameter("sessionData");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Hidden Field Result</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h2>Hidden Form Field Result</h2>");

        out.println("<p>Welcome, " + name + "!</p>");

        out.println("<p>Data received from hidden field: "
                + sessionData + "</p>");

        out.println("<form action='visitor' method='post'>");

        out.println("<input type='hidden' "
                + "name='name' value='" + name + "'>");

        out.println("<input type='submit' "
                + "value='Go To Visitor Page'>");

        out.println("</form>");

        out.println("<br>");

        out.println("<a href='index.html'>Home</a>");

        out.println("</body>");
        out.println("</html>");
    }
}