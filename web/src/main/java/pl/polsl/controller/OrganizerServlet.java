
package pl.polsl.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import pl.polsl.model.Organizer;
import pl.polsl.model.OrganizerException;
import pl.polsl.model.Task;

/**
 *
 * @author yarek
 */
@WebServlet("/organizer")
public class OrganizerServlet extends HttpServlet {
    
    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession();
        Organizer organizer = (Organizer) session.getAttribute("organizer");
        if (organizer == null) {
            organizer = new Organizer();
            session.setAttribute("organizer", organizer);
        }
        
        String message = "";
        String action = request.getParameter("action");
        try {
            if ("addTask".equals(action)) {
                organizer.addTask(request.getParameter("description"),
                        Integer.parseInt(request.getParameter("priority")));
            }
        } catch (OrganizerException ex) {
            message = ex.getMessage();
        }

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Organizer</title></head><body>");
        out.println("<h1>Organizer</h1>");
        out.println("<p>" + message + "</p>");

        out.println("<h2>Tasks</h2>");
        out.println("<table border=\"1\">");
        out.println("<tr><th>Nr</th><th>Description</th><th>Priority</th></tr>");
        List<Task> tasks = organizer.getTasks();
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            out.println("<tr><td>" + i + "</td><td>" + task.description()
                    + "</td><td>" + task.priority() + "</td></tr>");
        }
        out.println("</table>");

        out.println("<p><a href=\"index.html\">Back to forms</a></p>");
        out.println("</body></html>");
    }
      @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    
     @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
