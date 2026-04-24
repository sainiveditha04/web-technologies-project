package com.bharatdarshan.servlet;

import com.bharatdarshan.model.HistoryEntry;
import com.google.gson.Gson;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HistoryServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);

        // Handle clear
        if ("true".equals(req.getParameter("clear")) && session != null) {
            session.removeAttribute("bd_history");
            resp.setContentType("application/json");
            resp.getWriter().write("[]");
            return;
        }

        List<HistoryEntry> history = new ArrayList<>();
        if (session != null) {
            @SuppressWarnings("unchecked")
            List<HistoryEntry> h = (List<HistoryEntry>) session.getAttribute("bd_history");
            if (h != null)
                history = h;
        }
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        new Gson().toJson(history, resp.getWriter());
    }
}