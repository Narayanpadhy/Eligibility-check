package eligibilityCheck;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EligibilityServ")
public class EligibilityServ extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
        String gender = req.getParameter("gender");
        String country = req.getParameter("country");
        String adhar = req.getParameter("adharNumber");
        int age = Integer.parseInt(req.getParameter("age"));

        String message = "";

        if (gender.equals("Male")) {
            if (age > 21 && age < 60) {
                message = "Mr. " + name + " - Eligible for marriage. Think one more time before taking decision.";
            req.getRequestDispatcher("data.jsp").forward(req, resp);
            }else {
                message = "Mr. " + name + " - Not eligible for marriage. Stay happy, don't be in a hurry.";
                req.getRequestDispatcher("index.html").include(req, resp);
        }} else if (gender.equals("Female")) {
            if (age > 18 && age < 60) {
                message = "Ms. " + name + " - Eligible for marriage. Think one more time before taking decision.";
            req.getRequestDispatcher("data.jsp").forward(req, resp);
            }else
                message = "Ms. " + name + " - Not eligible for marriage. Stay happy, don't be in a hurry.";
            req.getRequestDispatcher("index.html").include(req, resp);
        }
//        req.setAttribute("name", name);
//        req.setAttribute("age", age);
//        req.setAttribute("country", country);
//        req.setAttribute("adhar", adhar);
//        req.setAttribute("message", message);
        
	}

}
