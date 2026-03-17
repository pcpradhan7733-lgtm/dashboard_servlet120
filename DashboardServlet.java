import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
                         throws IOException {

        PrintWriter out = res.getWriter();
        String name = req.getParameter("name");

        out.println("<h2>Welcome " + name + "</h2>");
        out.println("<h2>Hii Boss,Thanks for back</h2>");
    }
}