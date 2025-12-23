package eligibilityCheck;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ValidationServlet")
public class validationServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter pw=resp.getWriter();
		resp.setContentType("text/html");
		String name = req.getParameter("name");
	     String ageStr = req.getParameter("age");
	     String adhar = req.getParameter("adharNumber");
	     boolean valid=true;
	     String errorMessage="";
	     if(name==null || name.isEmpty()) 
	     {
	    	 valid=false;
	    	 errorMessage = "Name cannot be empty.";
	     }
	     else if(adhar==null || adhar.length()!=12)
	     {
	    	 valid=false;
	    	 errorMessage = "Adhar number must be 12 digits and not zero.";
	     }
	     if(valid)
	     {
	    	 req.getRequestDispatcher("EligibilityServ").forward(req, resp);
	     }
	     else{
	    	 pw.print(errorMessage);
	    	 
	    	 req.getRequestDispatcher("index.html").include(req, resp); 
	     }
	     
	}
}
