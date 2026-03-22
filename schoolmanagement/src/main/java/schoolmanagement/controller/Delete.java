package schoolmanagement.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import schoolmanagement.entity.Student;
import schoolmanagement.service.StudentService;

@WebServlet("/delete")
public class Delete extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
       
        StudentService service = new StudentService();
        int res = service.delete(id);
        if(res != 0)
        {
        	resp.sendRedirect("index.jsp");
        }
        else
        {
        	resp.getWriter().print("<h1>DATA NOT SAVED!!</h1>");
        }
    }
}