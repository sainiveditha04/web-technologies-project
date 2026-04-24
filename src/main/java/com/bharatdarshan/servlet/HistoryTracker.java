package com.bharatdarshan.servlet;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

public class HistoryTracker {

    public static void addToHistory(HttpSession session, String siteId, String siteName, String category) {
        List<String[]> history = (List<String[]>) session.getAttribute("browsingHistory");
        if (history == null)
            history = new ArrayList<>();

        // Remove duplicate if already visited
        history.removeIf(entry -> entry[0].equals(siteId));

        // Add to front (most recent first)
        history.add(0, new String[] { siteId, siteName, category,
                String.valueOf(System.currentTimeMillis()) });

        // Keep only last 20
        if (history.size() > 20)
            history = history.subList(0, 20);

        session.setAttribute("browsingHistory", history);
    }
}
