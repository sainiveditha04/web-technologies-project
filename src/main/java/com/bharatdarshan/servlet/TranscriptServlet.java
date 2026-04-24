package com.bharatdarshan.servlet;

import com.bharatdarshan.data.HeritageDataStore;
import com.bharatdarshan.model.HeritageSite;
import com.google.gson.Gson;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TranscriptServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String writer = req.getParameter("writer");
        String place = req.getParameter("place");

        List<HeritageSite> withT = new ArrayList<>();
        for (HeritageSite s : HeritageDataStore.getAll()) {
            if (s.getTranscript() == null || s.getTranscript().isEmpty())
                continue;
            if (writer != null && !writer.isEmpty()
                    && !s.getBuiltBy().toLowerCase().contains(writer.toLowerCase()))
                continue;
            if (place != null && !place.isEmpty()
                    && !s.getName().toLowerCase().contains(place.toLowerCase()))
                continue;
            withT.add(s);
        }

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        new Gson().toJson(withT, resp.getWriter());
    }
}