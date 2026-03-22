package schoolmanagement.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
	     String user = req.getParameter("username");
	     String password = req.getParameter("password");
	     
	     //db login to check admin is valid
	     
	     boolean valid = true;
	     
	     if(valid)
	     {
	    	 HttpSession session = req.getSession();
	    	 session.setAttribute("user", user);
	    	 System.out.print("Session Created");
	    	 resp.sendRedirect("index.jsp");
	     }
	     else
	     {
	    	 resp.getWriter().print("<h1>SESSION FAILED</h1>");
	     }
	}
}