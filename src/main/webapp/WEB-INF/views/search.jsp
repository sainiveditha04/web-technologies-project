<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>Search — Bharatdarshan</title>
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
      <a href="${pageContext.request.contextPath}/explore.jsp" class="nav-link">🗺 Explore</a>
      <a href="${pageContext.request.contextPath}/transcripts.jsp" class="nav-link">📜 Transcripts</a>
      <a href="${pageContext.request.contextPath}/saved.jsp" class="nav-link">🔖 Saved</a>
    </div>
    <div class="nav-search-wrap">
      <form action="${pageContext.request.contextPath}/search" method="get">
        <input class="nav-search-input" type="text" name="q" value="${query}" placeholder="Search…">
        <button class="nav-search-btn" type="submit">🔍</button>
      </form>
    </div>
    <button class="hamburger" id="hamburger"><span></span><span></span><span></span></button>
  </div>
</nav>
<div class="mobile-nav" id="mobileNav">
  <a href="${pageContext.request.contextPath}/index.jsp" class="nav-link">🏠 Home</a>
  <a href="${pageContext.request.contextPath}/explore.jsp" class="nav-link">🗺 Explore</a>
  <a href="${pageContext.request.contextPath}/transcripts.jsp" class="nav-link">📜 Transcripts</a>
  <a href="${pageContext.request.contextPath}/saved.jsp" class="nav-link">🔖 Saved</a>
  <form class="mobile-search" action="${pageContext.request.contextPath}/search" method="get">
    <input type="text" name="q" placeholder="Search…"><button type="submit">🔍</button>
  </form>
</div>

<section class="sec" style="margin-top:72px">
  <div class="search-sec">
    <div class="search-head">
      <h1>🔍 Search Results</h1>
      <form class="search-big" action="${pageContext.request.contextPath}/search" method="get">
        <input type="text" name="q" value="${query}" placeholder="Search monuments, temples, cities, kings…" autofocus>
        <button type="submit">Search</button>
      </form>
      <c:if test="${not empty query}">
        <p class="search-count">
          <c:choose>
            <c:when test="${not empty results}">${results.size()} result<c:if test="${results.size()!=1}">s</c:if> for "<strong>${query}</strong>"</c:when>
            <c:otherwise>No results for "<strong>${query}</strong>"</c:otherwise>
          </c:choose>
        </p>
      </c:if>
    </div>

    <div class="search-tags">
      <span>Try:</span>
      <a href="${pageContext.request.contextPath}/search?q=Taj+Mahal" class="search-tag">Taj Mahal</a>
      <a href="${pageContext.request.contextPath}/search?q=temple" class="search-tag">Temples</a>
      <a href="${pageContext.request.contextPath}/search?q=Ashoka" class="search-tag">Ashoka</a>
      <a href="${pageContext.request.contextPath}/search?q=Delhi" class="search-tag">Delhi</a>
      <a href="${pageContext.request.contextPath}/search?q=UNESCO" class="search-tag">UNESCO</a>
      <a href="${pageContext.request.contextPath}/search?q=Chola" class="search-tag">Chola</a>
      <a href="${pageContext.request.contextPath}/search?q=Mughal" class="search-tag">Mughal</a>
    </div>

    <c:if test="${not empty results}">
    <div class="place-grid">
      <c:forEach items="${results}" var="p">
        <a href="${pageContext.request.contextPath}/details?id=${p.id}" class="place-card">
          <div class="place-card-img">
            <img src="${p.imageUrl}" alt="${p.name}" loading="lazy">
            <div class="place-card-overlay">
              <span class="place-card-cat">${p.category}</span>
            </div>
          </div>
          <div class="place-card-body">
            <div class="place-card-name">${p.name}</div>
            <div class="place-card-loc">📍 ${p.city}, ${p.state}</div>
            <div class="place-card-desc">${p.shortDesc}</div>
            <div class="place-card-meta">
              <span class="meta-tag meta-year" style="text-transform:capitalize">${p.category}</span>
              <c:if test="${not empty p.unescoStatus}">
                <span class="meta-tag meta-unesco">🏅 UNESCO</span>
              </c:if>
            </div>
          </div>
        </a>
      </c:forEach>
    </div>
    </c:if>

    <c:if test="${not empty query and empty results}">
    <div class="empty-state">
      <div class="empty-emoji">🔍</div>
      <h3>No results found</h3>
      <p>Try searching for a monument name, city, state, dynasty or category</p>
      <a href="${pageContext.request.contextPath}/explore.jsp" class="btn btn-primary" style="margin-top:1rem">Browse All Sites →</a>
    </div>
    </c:if>
  </div>
</section>

<footer class="footer">
  <div class="footer-grid">
    <div><div class="footer-brand-name"><span class="icon">🏛</span>Bharatdarshan</div></div>
    <div class="footer-col"><h5>Categories</h5>
      <a href="${pageContext.request.contextPath}/category?type=monuments">Monuments</a>
      <a href="${pageContext.request.contextPath}/category?type=temples">Temples</a>
    </div>
    <div class="footer-col"><h5>Platform</h5>
      <a href="${pageContext.request.contextPath}/explore.jsp">Explore</a>
      <a href="${pageContext.request.contextPath}/saved.jsp">Saved</a>
    </div>
    <div class="footer-col"><h5>&nbsp;</h5></div>
  </div>
  <div class="footer-bottom">© 2024 Bharatdarshan</div>
</footer>
<script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>