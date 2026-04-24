<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>Explore — Bharatdarshan</title>

  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Cinzel+Decorative:wght@400;700;900&family=Cinzel:wght@400;500;600;700&family=EB+Garamond:ital,wght@0,400;0,500;0,600;1,400;1,500&family=Nunito:wght@300;400;500;600;700&display=swap" rel="stylesheet">

  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/main.css">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/pages.css">
</head>

<body>

<!-- ══ NAVBAR ══ -->
<nav class="navbar">
  <div class="nav-wrap">

    <a href="<%=request.getContextPath()%>/index.jsp" class="nav-brand">
      <div class="nav-brand-icon">🏛</div>Bharatdarshan
    </a>

    <div class="nav-links">
      <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link">🏠 Home</a>
      <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link active">🗺 Explore</a>
      <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link">🕐 History</a>
      <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link">🔖 Saved</a>
    </div>

    <div class="nav-search-wrap">
      <form action="<%=request.getContextPath()%>/search" method="get">
        <input class="nav-search-input" type="text" name="q" placeholder="Search…">
        <button class="nav-search-btn" type="submit">🔍</button>
      </form>
    </div>

    <button class="hamburger" id="hamburger">
      <span></span><span></span><span></span>
    </button>

  </div>
</nav>

<!-- MOBILE NAV -->
<div class="mobile-nav" id="mobileNav">
  <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link">🏠 Home</a>
  <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link active">🗺 Explore</a>
  <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link">🕐 History</a>
  <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link">🔖 Saved</a>

  <form class="mobile-search" action="<%=request.getContextPath()%>/search" method="get">
    <input type="text" name="q" placeholder="Search…">
    <button type="submit">🔍</button>
  </form>
</div>

<!-- ══ PAGE BANNER ══ -->
<div class="page-banner" style="background-image:url('https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=1600&q=80')">
  <div class="page-banner-overlay"></div>
  <div class="page-banner-inner">
    <h1>🗺 Explore Indian Heritage</h1>
    <p>Select a category to begin your journey</p>
  </div>
</div>

<!-- ══ CATEGORIES ══ -->
<section class="sec">
  <div class="container">

    <div class="cat-grid">

      <a href="<%=request.getContextPath()%>/category?type=monuments" class="cat-card">
        <div class="cat-card-img">
          <img src="https://images.unsplash.com/photo-1564507592333-c60657eea523?w=600&q=80">
        </div>
        <div class="cat-card-body">
          <div class="cat-card-title">🏰 Monuments</div>
          <div class="cat-card-sub">Forts & Palaces</div>
        </div>
      </a>

      <a href="<%=request.getContextPath()%>/category?type=temples" class="cat-card">
        <div class="cat-card-img">
          <img src="https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=600&q=80">
        </div>
        <div class="cat-card-body">
          <div class="cat-card-title">🛕 Temples</div>
          <div class="cat-card-sub">Spiritual Architecture</div>
        </div>
      </a>

      <a href="<%=request.getContextPath()%>/category?type=stupas" class="cat-card">
        <div class="cat-card-img">
          <img src="https://images.unsplash.com/photo-1605649487212-47bdab064df7?w=600&q=80">
        </div>
        <div class="cat-card-body">
          <div class="cat-card-title">☸️ Stupas</div>
          <div class="cat-card-sub">Buddhist Heritage</div>
        </div>
      </a>

      <a href="<%=request.getContextPath()%>/category?type=museums" class="cat-card">
        <div class="cat-card-img">
          <img src="https://images.unsplash.com/photo-1568989193489-b90e11e98d63?w=600&q=80">
        </div>
        <div class="cat-card-body">
          <div class="cat-card-title">🏛️ Museums</div>
          <div class="cat-card-sub">Artifacts & History</div>
        </div>
      </a>

      <a href="<%=request.getContextPath()%>/category?type=statues" class="cat-card">
        <div class="cat-card-img">
          <img src="https://images.unsplash.com/photo-1595253618236-2a7a7dfb5c9b?w=600&q=80">
        </div>
        <div class="cat-card-body">
          <div class="cat-card-title">🗿 Statues</div>
          <div class="cat-card-sub">Iconic Sculptures</div>
        </div>
      </a>

      <a href="<%=request.getContextPath()%>/transcripts.jsp" class="cat-card">
        <div class="cat-card-img">
          <img src="https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=600&q=80">
        </div>
        <div class="cat-card-body">
          <div class="cat-card-title">📜 Transcripts</div>
          <div class="cat-card-sub">Ancient Texts</div>
        </div>
      </a>

    </div>

  </div>
</section>

<footer class="footer">
  <div class="footer-bottom">© 2024 Bharatdarshan</div>
</footer>

<script src="<%=request.getContextPath()%>/js/main.js"></script>

</body>
</html>