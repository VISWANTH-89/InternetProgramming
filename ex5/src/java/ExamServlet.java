import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ExamServlet")
public class ExamServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final Map<String, String> answers = new HashMap<>();
    static {
        answers.put("q1", "def");
        answers.put("q2", "print()");
        answers.put("q3", "bool");
        answers.put("q4", "#");
        answers.put("q5", "[1, 2, 3]");
        answers.put("q6", "**");
        answers.put("q7", "input()");
        answers.put("q8", "for");
        answers.put("q9", "5");
        answers.put("q10", "if");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        int score = 0;

        for (String q : answers.keySet()) {
            String studentAnswer = request.getParameter(q);
            if (studentAnswer != null && studentAnswer.trim().equalsIgnoreCase(answers.get(q))) {
                score++;
            }
        }

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Assessment Result</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f2f2f2; margin: 0; padding: 20px; }");
        out.println(".container { max-width: 600px; margin: auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1); text-align: center; }");
        out.println("#result { margin-top: 20px; padding: 15px; font-size: 20px; font-weight: bold; background-color: #e8f5e9; color: #2e7d32; border-radius: 5px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>Assessment Report</h2>");
        out.println("<div id='result'>Completed assessment successfully!<br><br>Score: " + score + " / 10</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}