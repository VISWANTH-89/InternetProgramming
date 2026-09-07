import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/urlrewrite")
public class URLRewriteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");

        out.println("<html>");
        out.println("<head>");
        out.println("<title>URL Rewriting</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h2>Session Tracking Using URL Rewriting</h2>");

        if (name == null) {

            out.println("<form action='urlrewrite' method='get'>");

            out.println("Enter your name: ");

            out.println("<input type='text' "
                    + "name='name' required>");

            out.println("<br><br>");

            out.println("<input type='submit' "
                    + "value='Submit'>");

            out.println("</form>");

        } else {

            out.println("<h3>Hello " + name + "!</h3>");

            String url =
                    response.encodeURL(
                            "visitor?name=" + name);

            out.println("<p>");
            out.println("<a href='" + url + "'>");
            out.println("Continue to Visitor Page");
            out.println("</a>");
            out.println("</p>");
        }

        out.println("<br>");

        out.println("<a href='index.html'>Home</a>");

        out.println("</body>");
        out.println("</html>");
    }
}