package com.bharatdarshan.servlet;

import com.bharatdarshan.data.HeritageDataStore;
import com.bharatdarshan.model.HeritageSite;
import com.bharatdarshan.model.HistoryEntry;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DetailsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String id = req.getParameter("id");
        HeritageSite site = (id != null) ? HeritageDataStore.getById(id) : null;

        if (site == null) {
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
            return;
        }

        // ── Record in session history ──
        HttpSession session = req.getSession(true);
        @SuppressWarnings("unchecked")
        List<HistoryEntry> history = (List<HistoryEntry>) session.getAttribute("bd_history");
        if (history == null)
            history = new ArrayList<>();

        // Remove if already in list (move to top)
        history.removeIf(e -> e.getSiteId().equals(site.getId()));
        history.add(0, new HistoryEntry(
                site.getId(), site.getName(), site.getImageUrl(), site.getCategory()));
        // Keep only last 10
        if (history.size() > 10)
            history = history.subList(0, 10);
        session.setAttribute("bd_history", history);

        req.setAttribute("site", site);
        req.getRequestDispatcher("/WEB-INF/views/details.jsp").forward(req, resp);
    }
}