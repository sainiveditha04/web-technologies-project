<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>${category} — Bharatdarshan</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Cinzel+Decorative:wght@400;700;900&family=Cinzel:wght@400;500;600;700&family=EB+Garamond:ital,wght@0,400;0,500;0,600;1,400;1,500&family=Nunito:wght@300;400;500;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pages.css">
</head>
<body>
<nav class="navbar" id="nb">
  <div class="nav-wrap">
    <a href="${pageContext.request.contextPath}/index.jsp" class="nav-brand">
      <div class="nav-brand-icon">🏛</div>Bharatdarshan
    </a>
    <div class="nav-links">
      <a href="${pageContext.request.contextPath}/index.jsp" class="nav-link">🏠 Home</a>
      <a href="${pageContext.request.contextPath}/explore.jsp" class="nav-link active">🗺 Explore</a>
      <a href="${pageContext.request.contextPath}/history.jsp" class="nav-link">🕐 History</a>
      <a href="${pageContext.request.contextPath}/saved.jsp" class="nav-link">🔖 Saved</a>
    </div>
    <div class="nav-search-wrap">
      <form action="${pageContext.request.contextPath}/search" method="get">
        <input class="nav-search-input" type="text" name="q" placeholder="Search sites, temples, dynasties…">
        <button class="nav-search-btn" type="submit">🔍</button>
      </form>
    </div>
    <button class="hamburger" id="hamburger"><span></span><span></span><span></span></button>
  </div>
</nav>
<div class="mobile-nav" id="mobileNav">
  <a href="${pageContext.request.contextPath}/index.jsp" class="nav-link">🏠 Home</a>
  <a href="${pageContext.request.contextPath}/explore.jsp" class="nav-link active">🗺 Explore</a>
  <a href="${pageContext.request.contextPath}/history.jsp" class="nav-link">🕐 History</a>
  <a href="${pageContext.request.contextPath}/saved.jsp" class="nav-link">🔖 Saved</a>
  <form class="mobile-search" action="${pageContext.request.contextPath}/search" method="get">
    <input type="text" name="q" placeholder="Search…"><button type="submit">🔍</button>
  </form>
</div>

<div class="page-banner" style="background-image:url('https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=1600&q=80')">
  <div class="page-banner-overlay"></div>
  <div class="page-banner-inner">
    <nav class="breadcrumb">
      <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
      <span class="breadcrumb-sep">›</span>
      <a href="${pageContext.request.contextPath}/explore.jsp">Explore</a>
      <span class="breadcrumb-sep">›</span>
      <span class="breadcrumb-cur" style="text-transform:capitalize">${category}</span>
    </nav>
    <h1 style="text-transform:capitalize">${category}</h1>
    <p>${sites.size()} heritage site<c:if test="${sites.size() != 1}">s</c:if></p>
  </div>
</div>

<section class="sec">
  <div class="cat-page-sec">
    <div class="cat-page-header">
      <div>
        <div class="cat-page-title" style="text-transform:capitalize">${category}</div>
        <div class="cat-page-count">${sites.size()} site<c:if test="${sites.size()!=1}">s</c:if> found</div>
      </div>
      <div style="display:flex;gap:1rem;flex-wrap:wrap;align-items:center">
        <div class="filter-pills">
          <a href="${pageContext.request.contextPath}/category?type=monuments" class="pill <c:if test="${category=='monuments'}">active</c:if>">🏰 Monuments</a>
          <a href="${pageContext.request.contextPath}/category?type=temples"   class="pill <c:if test="${category=='temples'}">active</c:if>">🛕 Temples</a>
          <a href="${pageContext.request.contextPath}/category?type=stupas"    class="pill <c:if test="${category=='stupas'}">active</c:if>">☸️ Stupas</a>
          <a href="${pageContext.request.contextPath}/category?type=museums"   class="pill <c:if test="${category=='museums'}">active</c:if>">🏛️ Museums</a>
          <a href="${pageContext.request.contextPath}/category?type=statues"   class="pill <c:if test="${category=='statues'}">active</c:if>">🗿 Statues</a>
          <a href="${pageContext.request.contextPath}/category?type=transcripts" class="pill <c:if test="${category=='transcripts'}">active</c:if>">📜 Transcripts</a>
        </div>
        <form class="filter-form" method="get" action="${pageContext.request.contextPath}/category">
          <input type="hidden" name="type" value="${category}">
          <label>State:</label>
          <select class="ctrl-select" name="state" onchange="this.form.submit()">
            <option value="">All States</option>
            <c:forEach items="${states}" var="st">
              <option value="${st}">${st}</option>
            </c:forEach>
          </select>
        </form>
      </div>
    </div>

    <div class="place-grid">
      <c:choose>
        <c:when test="${not empty sites}">
          <c:forEach items="${sites}" var="s">
            <a href="${pageContext.request.contextPath}/details?id=${s.id}" class="place-card">
              <div class="place-card-img">
                <img src="${s.imageUrl}" alt="${s.name}" loading="lazy">
                <div class="place-card-overlay">
                  <span class="place-card-cat">${s.category}</span>
                  <button class="place-save-btn"
                    onclick="savePlace(event,'${s.id}','${s.name}','${s.imageUrl}','${s.category}')">🔖</button>
                </div>
              </div>
              <div class="place-card-body">
                <div class="place-card-name">${s.name}</div>
                <div class="place-card-loc">📍 ${s.city}, ${s.state}</div>
                <div class="place-card-desc">${s.shortDesc}</div>
                <div class="place-card-meta">
                  <c:if test="${not empty s.builtYear}">
                    <span class="meta-tag meta-year">📅 ${s.builtYear}</span>
                  </c:if>
                  <c:if test="${not empty s.unescoStatus}">
                    <span class="meta-tag meta-unesco">🏅 UNESCO</span>
                  </c:if>
                </div>
              </div>
            </a>
          </c:forEach>
        </c:when>
        <c:otherwise>
          <div class="empty-state">
            <div class="empty-emoji">🔍</div>
            <h3>No sites found</h3>
            <p>Try a different category or state filter.</p>
            <a href="${pageContext.request.contextPath}/explore.jsp" class="btn btn-primary" style="margin-top:1rem">Back to Explore</a>
          </div>
        </c:otherwise>
      </c:choose>
    </div>
  </div>
</section>

<footer class="footer">
  <div class="footer-grid">
    <div><div class="footer-brand-name"><span class="icon">🏛</span>Bharatdarshan</div></div>
    <div class="footer-col"><h5>Categories</h5>
      <a href="${pageContext.request.contextPath}/category?type=monuments">Monuments</a>
      <a href="${pageContext.request.contextPath}/category?type=temples">Temples</a>
      <a href="${pageContext.request.contextPath}/category?type=stupas">Stupas</a>
    </div>
    <div class="footer-col"><h5>More</h5>
      <a href="${pageContext.request.contextPath}/category?type=museums">Museums</a>
      <a href="${pageContext.request.contextPath}/category?type=statues">Statues</a>
      <a href="${pageContext.request.contextPath}/category?type=transcripts">Transcripts</a>
    </div>
    <div class="footer-col"><h5>Platform</h5>
      <a href="${pageContext.request.contextPath}/saved.jsp">Saved</a>
      <a href="${pageContext.request.contextPath}/history.jsp">History</a>
      <a href="${pageContext.request.contextPath}/search">Search</a>
    </div>
  </div>
  <div class="footer-bottom">© 2024 Bharatdarshan — Indian Heritage Explorer</div>
</footer>
<script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>