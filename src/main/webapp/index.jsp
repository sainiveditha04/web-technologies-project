<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>Bharatdarshan — Indian Heritage Explorer</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Cinzel+Decorative:wght@400;700;900&family=Cinzel:wght@400;500;600;700&family=EB+Garamond:ital,wght@0,400;0,500;0,600;1,400;1,500&family=Nunito:wght@300;400;500;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/main.css">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/home.css">
</head>
<body>

<%
  // Preload featured sites for homepage
  java.util.List<com.bharatdarshan.model.HeritageSite> allSites =
      com.bharatdarshan.data.HeritageDataStore.getAll();
  java.util.List<com.bharatdarshan.model.HeritageCategory> categories =
      com.bharatdarshan.data.HeritageDataStore.getCategories();
  request.setAttribute("featuredSites", allSites.subList(0, Math.min(5, allSites.size())));
  request.setAttribute("categories", categories);
%>

<nav class="navbar" id="nb">
  <div class="nav-wrap">
    <a href="<%=request.getContextPath()%>/index.jsp" class="nav-brand">
      <div class="nav-brand-icon">🏛</div>BHARATDARSHAN
    </a>
    <div class="nav-links">
      <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link active">🏠 Home</a>
      <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link">🗺 Explore</a>
      <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link">🕐 History</a>
      <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link">🔖 Saved</a>
    </div>
    <div class="nav-search-wrap">
      <form action="<%=request.getContextPath()%>/search" method="get">
        <input class="nav-search-input" type="text" name="q" placeholder="Search heritage sites...">
        <button class="nav-search-btn" type="submit">🔍</button>
      </form>
    </div>
    <button class="hamburger" id="hamburger"><span></span><span></span><span></span></button>
  </div>
</nav>

<div class="mobile-nav" id="mobileNav">
  <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link active">🏠 Home</a>
  <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link">🗺 Explore</a>
  <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link">🕐 History</a>
  <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link">🔖 Saved</a>
  <form class="mobile-search" action="<%=request.getContextPath()%>/search" method="get">
    <input type="text" name="q" placeholder="Search…">
    <button type="submit">🔍</button>
  </form>
</div>

<!-- ══ HERO ══ -->
<section class="hero">
  <img class="hero-bg-img"
       src="https://images.unsplash.com/photo-1564507592333-c60657eea523?w=1920&q=85"
       alt="Taj Mahal at dawn">
  <div class="hero-overlay"></div>
  <div class="hero-inner">
    <div class="hero-eyebrow">✦ Explore 5000 Years of Indian Civilization ✦</div>
    <h1 class="hero-title">
      Discover India's
      <span class="hero-title-accent">Timeless Heritage</span>
    </h1>
    <p class="hero-subtitle">
      Journey through ancient temples, magnificent monuments, sacred stupas
      and forgotten inscriptions that shaped the world's oldest living civilization.
    </p>
    <div class="hero-cta">
      <a href="<%=request.getContextPath()%>/explore.jsp" class="btn btn-primary btn-lg">🗺 Begin Exploration</a>
      <a href="<%=request.getContextPath()%>/transcrips.jsp" class="btn btn-ghost-white btn-lg">📜 Read Inscriptions</a>
    </div>
    <div class="hero-stats">
      <div class="stat-item"><span class="stat-num">14+</span><span class="stat-lbl">Heritage Sites</span></div>
      <div class="stat-item"><span class="stat-num">6</span><span class="stat-lbl">Categories</span></div>
      <div class="stat-item"><span class="stat-num">5000</span><span class="stat-lbl">Years of History</span></div>
      <div class="stat-item"><span class="stat-num">6</span><span class="stat-lbl">Inscriptions</span></div>
    </div>
  </div>
  <div class="hero-scroll"><span>Scroll</span><div class="hero-scroll-chevron"></div></div>
</section>

<!-- ══ CATEGORIES ══ -->
<section class="sec home-categories-sec">
  <div class="container">
    <div class="sec-eyebrow">✦ Visual Explorer ✦</div>
    <h2 class="sec-title">Explore by Category</h2>
    <p class="sec-sub">Choose a category to begin your visual journey through India's rich heritage</p>

    <div class="home-cat-grid">
      <a href="<%=request.getContextPath()%>/category?type=monuments" class="home-cat-card">
        <img src="https://images.unsplash.com/photo-1564507592333-c60657eea523?w=600&q=80" alt="Monuments">
        <div class="home-cat-badge">4 SITES</div>
        <div class="home-cat-body">
          <div class="home-cat-title">🏰 Monuments</div>
          <div class="home-cat-sub">Forts, Palaces &amp; Imperial Structures</div>
        </div>
      </a>
      <a href="<%=request.getContextPath()%>/category?type=temples" class="home-cat-card">
        <img src="https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=600&q=80" alt="Temples">
        <div class="home-cat-badge">5 SITES</div>
        <div class="home-cat-body">
          <div class="home-cat-title">🛕 Temples</div>
          <div class="home-cat-sub">Sacred Architecture &amp; Spiritual Heritage</div>
        </div>
      </a>
      <a href="<%=request.getContextPath()%>/category?type=stupas" class="home-cat-card">
        <img src="https://images.unsplash.com/photo-1605649487212-47bdab064df7?w=600&q=80" alt="Stupas">
        <div class="home-cat-badge">2 SITES</div>
        <div class="home-cat-body">
          <div class="home-cat-title">☸️ Stupas</div>
          <div class="home-cat-sub">Buddhist Monuments &amp; Reliquaries</div>
        </div>
      </a>
      <a href="<%=request.getContextPath()%>/category?type=museums" class="home-cat-card">
        <img src="https://images.unsplash.com/photo-1568989193489-b90e11e98d63?w=600&q=80" alt="Museums">
        <div class="home-cat-badge">3 SITES</div>
        <div class="home-cat-body">
          <div class="home-cat-title">🏛️ Museums</div>
          <div class="home-cat-sub">Artifacts &amp; Cultural Collections</div>
        </div>
      </a>
      <a href="<%=request.getContextPath()%>/category?type=statues" class="home-cat-card">
        <img src="https://images.unsplash.com/photo-1595253618236-2a7a7dfb5c9b?w=600&q=80" alt="Statues">
        <div class="home-cat-badge">2 SITES</div>
        <div class="home-cat-body">
          <div class="home-cat-title">🗿 Statues</div>
          <div class="home-cat-sub">Iconic Sculptures &amp; Monoliths</div>
        </div>
      </a>
      <a href="<%=request.getContextPath()%>/transcrips.jsp" class="home-cat-card">
        <img src="https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=600&q=80" alt="Transcripts">
        <div class="home-cat-badge">6 TEXTS</div>
        <div class="home-cat-body">
          <div class="home-cat-title">📜 Transcripts</div>
          <div class="home-cat-sub">Ancient Inscriptions &amp; Edicts</div>
        </div>
      </a>
    </div>
  </div>
</section>

<!-- ══ FEATURED SITES ══ -->
<section class="sec home-featured-sec">
  <div class="container">
    <div class="sec-eyebrow">✦ Editor's Choice ✦</div>
    <h2 class="sec-title">Featured Heritage Sites</h2>
    <p class="sec-sub">Curated highlights from India's most remarkable heritage destinations</p>

    <div class="home-feat-grid">
      <a href="<%=request.getContextPath()%>/details?id=taj-mahal" class="home-feat-main">
        <img src="https://images.unsplash.com/photo-1564507592333-c60657eea523?w=900&q=80" alt="Taj Mahal">
        <div class="home-feat-overlay">
          <div class="home-feat-cat">🏰 MONUMENT · AGRA, UP</div>
          <h3>Taj Mahal</h3>
          <p>📅 1632–1653 CE</p>
        </div>
      </a>
      <div class="home-feat-side">
        <a href="<%=request.getContextPath()%>/details?id=brihadeeswarar" class="home-feat-sm">
          <img src="https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=600&q=80" alt="Brihadeeswarar">
          <div class="home-feat-overlay">
            <div class="home-feat-cat">🛕 TEMPLE · THANJAVUR</div>
            <h3>Brihadeeswarar Temple</h3>
            <p>📅 1003–1010 CE</p>
          </div>
        </a>
        <a href="<%=request.getContextPath()%>/details?id=sanchi-stupa" class="home-feat-sm">
          <img src="https://images.unsplash.com/photo-1605649487212-47bdab064df7?w=600&q=80" alt="Sanchi Stupa">
          <div class="home-feat-overlay">
            <div class="home-feat-cat">☸️ STUPA · SANCHI, MP</div>
            <h3>Sanchi Stupa</h3>
            <p>📅 3rd century BCE</p>
          </div>
        </a>
      </div>
    </div>
  </div>
</section>

<!-- ══ ABOUT / WHY ══ -->
<section class="sec home-why-sec">
  <div class="container home-why-grid">
    <div class="home-why-text">
      <div class="sec-eyebrow">✦ About BharatDarshan ✦</div>
      <h2 class="sec-title" style="text-align:left">Heritage Exploration,<br>Reimagined</h2>
      <p class="sec-sub" style="text-align:left">
        Built for UPSC aspirants, students, and history lovers who want depth — not just facts.
      </p>
      <div class="why-features">
        <div class="why-feat">
          <div class="why-feat-icon">📚</div>
          <div><strong>UPSC-Grade Content</strong><br>400–600 words of historically accurate, exam-relevant content per site</div>
        </div>
        <div class="why-feat">
          <div class="why-feat-icon">📜</div>
          <div><strong>Original Inscriptions</strong><br>Ashokan Edicts, Mughal calligraphy, Chola inscriptions with scholarly explanations</div>
        </div>
        <div class="why-feat">
          <div class="why-feat-icon">🔖</div>
          <div><strong>Save &amp; Revisit</strong><br>Bookmark sites and transcripts for later — persists across sessions</div>
        </div>
        <div class="why-feat">
          <div class="why-feat-icon">🕐</div>
          <div><strong>Exploration History</strong><br>Track which sites you've explored — auto-recorded as you browse</div>
        </div>
        <div class="why-feat">
          <div class="why-feat-icon">📱</div>
          <div><strong>Fully Responsive</strong><br>Perfectly designed for desktop, tablet, and mobile devices</div>
        </div>
      </div>
      <a href="<%=request.getContextPath()%>/explore.jsp" class="btn btn-primary" style="margin-top:2rem">Start Exploring →</a>
    </div>
    <div class="home-why-img">
      <img src="https://images.unsplash.com/photo-1605649487212-47bdab064df7?w=700&q=80" alt="Heritage">
      <div class="home-why-badge">5000<br><small>Years of Civilization</small></div>
    </div>
  </div>
</section>

<!-- ══ FOOTER ══ -->
<footer class="footer">
  <div class="footer-grid">
    <div>
      <div class="footer-brand-name"><span class="icon">🏛</span>BHARATDARSHAN</div>
      <p style="font-size:0.9rem;color:rgba(255,255,255,0.6);margin-top:0.8rem;line-height:1.6">
        India's premier visual heritage exploration platform.<br>Preserving 5,000 years of civilization for future generations.
      </p>
    </div>
    <div class="footer-col">
      <h5>CATEGORIES</h5>
      <a href="<%=request.getContextPath()%>/category?type=monuments">Monuments</a>
      <a href="<%=request.getContextPath()%>/category?type=temples">Temples</a>
      <a href="<%=request.getContextPath()%>/category?type=stupas">Stupas</a>
      <a href="<%=request.getContextPath()%>/category?type=museums">Museums</a>
      <a href="<%=request.getContextPath()%>/category?type=statues">Statues</a>
    </div>
    <div class="footer-col">
      <h5>PLATFORM</h5>
      <a href="<%=request.getContextPath()%>/explore.jsp">Explore All</a>
      <a href="<%=request.getContextPath()%>/transcrips.jsp">Transcripts</a>
      <a href="<%=request.getContextPath()%>/saved.jsp">Saved Items</a>
      <a href="<%=request.getContextPath()%>/search">Search</a>
    </div>
    <div class="footer-col">
      <h5>HERITAGE</h5>
      <a href="<%=request.getContextPath()%>/details?id=taj-mahal">Taj Mahal</a>
      <a href="<%=request.getContextPath()%>/details?id=brihadeeswarar">Brihadeeswarar</a>
      <a href="<%=request.getContextPath()%>/details?id=sanchi-stupa">Sanchi Stupa</a>
      <a href="<%=request.getContextPath()%>/details?id=red-fort">Red Fort</a>
    </div>
  </div>
  <div class="footer-bottom">© 2024 Bharatdarshan — Indian Heritage Explorer. Academic Project.</div>
</footer>

<script src="<%=request.getContextPath()%>/js/main.js"></script>
</body>
</html>