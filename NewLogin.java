import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class NewLogin extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws IOException {
        String user = req.getParameter("user");

        if (user != null && !user.isEmpty()) {
            res.sendRedirect("Dashboard?name=" + user);
        } else {
            res.sendRedirect("login5.html");
        }
    }

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
                         throws IOException {
        doPost(req, res); // delegate GET to POST
    }
}