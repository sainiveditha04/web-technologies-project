package com.bharatdarshan.servlet;

import com.bharatdarshan.data.HeritageDataStore;
import com.bharatdarshan.model.HeritageSite;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class SearchServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String query = req.getParameter("q");
        List<HeritageSite> results = null;

        if (query != null && !query.trim().isEmpty())
            results = HeritageDataStore.search(query.trim());

        req.setAttribute("results", results);
        req.setAttribute("query", query);
        req.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(req, resp);
    }
}