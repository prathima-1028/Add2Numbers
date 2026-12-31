
package com.Practice;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/add")
public class AddServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    public void service(HttpServletRequest req,
                        HttpServletResponse res)
                        throws ServletException, IOException {

        String a = req.getParameter("a");
        String b = req.getParameter("b");

        res.setContentType("text/html");

        if (a == null || b == null ||
            a.trim().isEmpty() || b.trim().isEmpty()) {

            res.getWriter().println("Please enter both numbers.");
            return;
        }

        int num1 = Integer.parseInt(a);
        int num2 = Integer.parseInt(b);

        int result = num1 + num2;

        res.getWriter().println(
            "<h2>Addition Result: " + result + "</h2>"
        );
    }
}
