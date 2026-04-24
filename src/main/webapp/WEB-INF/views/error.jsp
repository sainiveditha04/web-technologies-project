<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>Not Found — Bharatdarshan</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Cinzel:wght@400;700&family=EB+Garamond:wght@400&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/main.css">
</head>
<body>
<nav class="navbar">
  <div class="nav-wrap">
    <a href="<%=request.getContextPath()%>/index.jsp" class="nav-brand">
      <div class="nav-brand-icon">🏛</div>Bharatdarshan
    </a>
    <div class="nav-links">
      <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link">🏠 Home</a>
      <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link">🗺 Explore</a>
      <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link">🕐 History</a>
      <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link">🔖 Saved</a>
    </div>
  </div>
</nav>
<div style="min-height:90vh;display:flex;align-items:center;justify-content:center;text-align:center;padding:2rem;margin-top:72px">
  <div>
    <div style="font-size:5rem;margin-bottom:1rem">🏚</div>
    <h1 style="font-family:'Cinzel',serif;font-size:5rem;color:#6B1A1A;opacity:0.3;line-height:1">404</h1>
    <h2 style="font-family:'Cinzel',serif;font-size:1.5rem;color:#4A0F0F;margin:1rem 0 0.5rem">Heritage Site Not Found</h2>
    <p style="color:#7A7A7A;font-style:italic;font-size:1.05rem;margin-bottom:2rem">The page you're looking for has been lost to the sands of time.</p>
    <a href="<%=request.getContextPath()%>/index.jsp" class="btn btn-primary">← Return Home</a>
    <a href="<%=request.getContextPath()%>/explore.jsp" class="btn btn-outline" style="margin-left:1rem;color:#6B1A1A;border-color:#6B1A1A">🗺 Explore Sites</a>
  </div>
</div>
<script src="<%=request.getContextPath()%>/js/main.js"></script>
</body>
</html>