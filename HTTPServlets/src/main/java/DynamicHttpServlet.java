import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/login")
public class DynamicHttpServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
                res.setContentType("html/text");
        PrintWriter out=res.getWriter();
        out.println("<h2>Hello buddy</h2>");
        out.println("<p>Contact us 7846874994</p>");

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String email=req.getParameter("email");
        String pass=req.getParameter("password");

        res.setContentType("html/text");
        PrintWriter out=res.getWriter();
        out.println("<h3>The email address is "+email+"</h3>");
        out.println("<h3>The password is "+pass+"</h3>");

    }
}
