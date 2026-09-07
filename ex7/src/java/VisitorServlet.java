import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/visitor")
public class VisitorServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {

        ServletContext context = getServletContext();

        if (context.getAttribute("visitorCount") == null) {
            context.setAttribute("visitorCount", 0);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        displayVisitor(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        displayVisitor(request, response);
    }

    private void displayVisitor(HttpServletRequest request,
                                HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession();

        ServletContext context = getServletContext();

        Boolean counted =
                (Boolean) session.getAttribute("counted");

        /*
         * Count the visitor only once per session.
         */
        if (counted == null || !counted) {

            synchronized (context) {

                Integer count =
                        (Integer) context.getAttribute(
                                "visitorCount");

                if (count == null) {
                    count = 0;
                }

                count++;

                context.setAttribute(
                        "visitorCount", count);
            }

            session.setAttribute("counted", true);
        }

        Integer visitorCount =
                (Integer) context.getAttribute(
                        "visitorCount");

        String name = request.getParameter("name");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Unique Visitor Counter</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h1>Particular Page</h1>");

        if (name != null && !name.isEmpty()) {
            out.println("<h2>Welcome, " + name + "!</h2>");
        }

        out.println("<hr>");

        out.println("<h2>Unique Visitor Count</h2>");

        out.println("<h1>" + visitorCount + "</h1>");

        out.println("<p>");
        out.println("Number of unique visitors who accessed "
                + "this page: " + visitorCount);
        out.println("</p>");

        out.println("<br>");

        out.println("<a href='index.html'>Back to Home</a>");

        out.println("</body>");
        out.println("</html>");
    }
}