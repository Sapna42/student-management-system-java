package student;

import java.io.IOException;
import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import DAO.StudentDAO;

@WebServlet("/Studentservlet")
public class Studentservlet extends HttpServlet {
    private StudentDAO dao = new StudentDAO();

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("list".equals(action)) {
            List<Student> list = dao.listofstudent();
            request.setAttribute("studentList", list);
            RequestDispatcher rd = request.getRequestDispatcher("student1.jsp");
            rd.forward(request, response);
        }
    }
}

