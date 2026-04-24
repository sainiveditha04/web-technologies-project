package com.bharatdarshan.servlet;

import com.bharatdarshan.data.HeritageDataStore;
import com.bharatdarshan.model.HeritageSite;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class CategoryServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String type = req.getParameter("type");
        String state = req.getParameter("state");

        List<HeritageSite> sites = (type != null && !type.isEmpty())
                ? HeritageDataStore.getByCategory(type)
                : HeritageDataStore.getAll();

        if (state != null && !state.isEmpty())
            sites.removeIf(s -> !s.getState().equalsIgnoreCase(state));

        req.setAttribute("sites", sites);
        req.setAttribute("category", type != null ? type : "all");
        req.setAttribute("states", HeritageDataStore.getAllStates());
        req.getRequestDispatcher("/WEB-INF/views/category.jsp").forward(req, resp);
    }
}