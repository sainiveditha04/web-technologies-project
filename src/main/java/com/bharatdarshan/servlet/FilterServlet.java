package com.bharatdarshan.servlet;

import com.bharatdarshan.data.HeritageDataStore;
import com.bharatdarshan.model.HeritageSite;
import com.google.gson.Gson;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class FilterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String state = req.getParameter("state");
        String category = req.getParameter("category");

        List<HeritageSite> sites = HeritageDataStore.getAll();

        if (state != null && !state.isEmpty())
            sites.removeIf(s -> !s.getState().equalsIgnoreCase(state));
        if (category != null && !category.isEmpty())
            sites.removeIf(s -> !s.getCategory().equalsIgnoreCase(category));

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        new Gson().toJson(sites, resp.getWriter());
    }
}