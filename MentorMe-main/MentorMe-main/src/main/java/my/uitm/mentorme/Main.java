package my.uitm.mentorme;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class Main extends HttpServlet {

    static {
        System.out.println("=== MentorMe Application ===");
    }

    public static void main(String[] args) {
        System.out.println("Starting MentorMe application...");
    }

    @Override
    public void init() throws ServletException {
        System.out.println("MentorMe servlet initialized");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.getWriter().println("MentorMe Running");
    }
}
