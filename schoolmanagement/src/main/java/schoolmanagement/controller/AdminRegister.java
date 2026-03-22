package schoolmanagement.controller;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/adminregister")
public class AdminRegister extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		 int id = Integer.parseInt(req.getParameter("id"));
	     String user = req.getParameter("username");
	     String email = req.getParameter("email");
	     String password = req.getParameter("password");
	     String confirmpswd = req.getParameter("confirmpassword");
	     System.out.println(id+" "+user+" "+email+" "+password+" "+confirmpswd);
	     
	     //db login to save admin data
	     
	     if(true)
	     {
	    	 RequestDispatcher dispatcher = req.getRequestDispatcher("login.jsp");
	    	 dispatcher.forward(req, resp);
	     }
	     else
	     {
	    	 resp.getWriter().print("<h1>ADMIN CREATION FAILED</h1>");
	     }
	}
}
