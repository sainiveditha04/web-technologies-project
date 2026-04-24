<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>${site.name} — Bharatdarshan</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Cinzel+Decorative:wght@400;700;900&family=Cinzel:wght@400;500;600;700&family=EB+Garamond:ital,wght@0,400;0,500;0,600;1,400;1,500&family=Nunito:wght@300;400;500;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/details.css">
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
      <a href="${pageContext.request.contextPath}/history.jsp" class="nav-link">🕐 History</a>
      <a href="${pageContext.request.contextPath}/saved.jsp" class="nav-link">🔖 Saved</a>
    </div>
    <div class="nav-search-wrap">
      <form action="${pageContext.request.contextPath}/search" method="get">
        <input class="nav-search-input" type="text" name="q" placeholder="Search anything — golden lizard, flag, dome…">
        <button class="nav-search-btn" type="submit">🔍</button>
      </form>
    </div>
    <button class="hamburger" id="hamburger"><span></span><span></span><span></span></button>
  </div>
</nav>
<div class="mobile-nav" id="mobileNav">
  <a href="${pageContext.request.contextPath}/index.jsp" class="nav-link">🏠 Home</a>
  <a href="${pageContext.request.contextPath}/explore.jsp" class="nav-link">🗺 Explore</a>
  <a href="${pageContext.request.contextPath}/history.jsp" class="nav-link">🕐 History</a>
  <a href="${pageContext.request.contextPath}/saved.jsp" class="nav-link">🔖 Saved</a>
  <form class="mobile-search" action="${pageContext.request.contextPath}/search" method="get">
    <input type="text" name="q" placeholder="Search…"><button type="submit">🔍</button>
  </form>
</div>

<!-- HERO -->
<div class="det-hero">
  <img class="det-hero-img" src="${site.imageUrl}" alt="${site.name}">
  <div class="det-hero-overlay"></div>
  <div class="det-hero-inner">
    <nav class="breadcrumb">
      <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
      <span class="breadcrumb-sep">›</span>
      <a href="${pageContext.request.contextPath}/category?type=${site.category}" style="text-transform:capitalize">${site.category}</a>
      <span class="breadcrumb-sep">›</span>
      <span class="breadcrumb-cur">${site.name}</span>
    </nav>
    <div class="det-badges">
      <span class="det-badge det-badge-cat" style="text-transform:capitalize">${site.category}</span>
      <c:if test="${not empty site.unescoStatus}">
        <span class="det-badge det-badge-unesco">🏅 UNESCO Heritage</span>
      </c:if>
    </div>
    <h1 class="det-title">${site.name}</h1>
    <div class="det-loc">📍 ${site.city}, ${site.state}</div>
    <p class="det-short">${site.shortDesc}</p>
    <div class="det-meta-row">
      <c:if test="${not empty site.builtBy}"><span class="det-meta-item">🏗 ${site.builtBy}</span></c:if>
      <c:if test="${not empty site.builtYear}"><span class="det-meta-item">📅 ${site.builtYear}</span></c:if>
    </div>
    <div style="display:flex;gap:0.8rem;flex-wrap:wrap;align-items:center">
      <button class="btn-save-det" id="saveDet" onclick="saveCurrent()">🔖 Save to Collection</button>
      <button class="btn-save-det" onclick="goBack()" style="background:rgba(255,255,255,0.1)">← Go Back</button>
    </div>
  </div>
</div>

<!-- TABS -->
<div class="det-tabs-wrap">
  <div class="det-tabs">
    <button class="det-tab-btn active" onclick="showTab('overview',this)">📖 Overview</button>
    <button class="det-tab-btn" onclick="showTab('mustsee',this)">⭐ Must See</button>
    <button class="det-tab-btn" onclick="showTab('architecture',this)">🏗 Architecture</button>
    <button class="det-tab-btn" onclick="showTab('highlights',this)">✦ Highlights</button>
    <button class="det-tab-btn" onclick="showTab('facts',this)">💡 Facts</button>
    <c:if test="${not empty site.transcript}">
      <button class="det-tab-btn" onclick="showTab('transcript',this)">📜 Transcript</button>
    </c:if>
    <c:if test="${not empty site.galleryImages}">
      <button class="det-tab-btn" onclick="showTab('gallery',this)">🖼 Gallery</button>
    </c:if>
  </div>
</div>

<div class="det-content">

  <!-- OVERVIEW -->
  <div class="tab-pane active" id="tab-overview">
    <div class="det-two-col">
      <div>
        <div class="content-block">
          <h2>📖 Introduction</h2>
          <p>${site.introduction}</p>
        </div>
        <div class="content-block">
          <h2>🏛 Historical Background</h2>
          <p>${site.historicalBackground}</p>
        </div>
        <div class="content-block">
          <h2>🌏 Cultural Significance</h2>
          <p>${site.culturalSignificance}</p>
        </div>
      </div>
      <aside class="det-sidebar">
        <div class="info-box">
          <div class="info-box-head">Quick Facts</div>
          <div class="info-row">
            <span class="info-lbl">Category</span>
            <span class="info-val" style="text-transform:capitalize">${site.category}</span>
          </div>
          <div class="info-row">
            <span class="info-lbl">Location</span>
            <span class="info-val">${site.city}, ${site.state}</span>
          </div>
          <c:if test="${not empty site.builtBy}">
            <div class="info-row">
              <span class="info-lbl">Built by</span>
              <span class="info-val">${site.builtBy}</span>
            </div>
          </c:if>
          <c:if test="${not empty site.builtYear}">
            <div class="info-row">
              <span class="info-lbl">Period</span>
              <span class="info-val">${site.builtYear}</span>
            </div>
          </c:if>
          <c:if test="${not empty site.unescoStatus}">
            <div class="info-row">
              <span class="info-lbl">UNESCO</span>
              <span class="info-val" style="font-size:0.8rem">${site.unescoStatus}</span>
            </div>
          </c:if>
        </div>
        <div class="related-box">
          <h5>🗺 Navigate</h5>
          <a href="${pageContext.request.contextPath}/category?type=${site.category}" class="related-link">More ${site.category} →</a>
          <a href="${pageContext.request.contextPath}/transcripts.jsp" class="related-link">Transcripts →</a>
          <a href="${pageContext.request.contextPath}/saved.jsp" class="related-link">Your Collection →</a>
          <a href="${pageContext.request.contextPath}/history.jsp" class="related-link">Browse History →</a>
          <a href="javascript:goBack()" class="related-link">← Go Back</a>
        </div>
      </aside>
    </div>
  </div>

  <!-- MUST SEE -->
  <div class="tab-pane" id="tab-mustsee">
    <div class="content-block">
      <h2>⭐ Must-See Elements</h2>
      <p style="font-style:italic;color:var(--txt-muted);margin-bottom:2rem">
        These are the things that make ${site.name} truly unforgettable — search for any of these in the search bar above.
      </p>
      <c:choose>
        <c:when test="${not empty site.mustSeeElements}">
          <div class="mustsee-grid">
            <c:forEach items="${site.mustSeeElements}" var="m" varStatus="st">
              <div class="mustsee-card">
                <div class="mustsee-img">
                  <img src="${m.imageUrl}" alt="${m.name}" loading="lazy">
                  <div class="mustsee-num">${st.index + 1}</div>
                </div>
                <div class="mustsee-body">
                  <h3 class="mustsee-name">${m.name}</h3>
                  <p class="mustsee-desc">${m.description}</p>
                  <div class="mustsee-search-hint">
                    🔍 Search: "<em>${m.searchKeyword}</em>"
                  </div>
                </div>
              </div>
            </c:forEach>
          </div>
        </c:when>
        <c:otherwise>
          <div class="empty-state">
            <div class="empty-emoji">⭐</div>
            <h3>No must-see elements listed yet</h3>
          </div>
        </c:otherwise>
      </c:choose>
    </div>
  </div>

  <!-- ARCHITECTURE -->
  <div class="tab-pane" id="tab-architecture">
    <div class="content-block">
      <h2>🏗 Architecture &amp; Structure</h2>
      <p>${site.architecture}</p>
    </div>
  </div>

  <!-- HIGHLIGHTS -->
  <div class="tab-pane" id="tab-highlights">
    <div class="content-block">
      <h2>✦ Major Highlights</h2>
      <ul class="highlights-list">
        <c:forEach items="${site.highlights}" var="h">
          <li class="highlight-item">
            <div class="hi-bullet">✦</div>${h}
          </li>
        </c:forEach>
      </ul>
    </div>
  </div>

  <!-- FACTS -->
  <div class="tab-pane" id="tab-facts">
    <div class="content-block">
      <h2>💡 Interesting Facts</h2>
      <div class="facts-grid">
        <c:forEach items="${site.facts}" var="f" varStatus="st">
          <div class="fact-card">
            <div class="fact-num">${st.index + 1}</div>
            <p>${f}</p>
          </div>
        </c:forEach>
      </div>
    </div>
  </div>

  <!-- TRANSCRIPT -->
  <c:if test="${not empty site.transcript}">
  <div class="tab-pane" id="tab-transcript">
    <div class="content-block">
      <h2>📜 Original Inscription</h2>
      <div class="transcript-hero-block">
        <p class="transcript-quote">${site.transcript}</p>
      </div>
      <div class="transcript-explain">
        <h3>📚 Scholarly Explanation</h3>
        <p>${site.transcriptExplanation}</p>
      </div>
    </div>
  </div>
  </c:if>

  <!-- GALLERY -->
  <c:if test="${not empty site.galleryImages}">
  <div class="tab-pane" id="tab-gallery">
    <div class="content-block">
      <h2>🖼 Image Gallery</h2>
      <div class="gallery-grid">
        <img class="gallery-img" src="${site.imageUrl}" alt="${site.name}" onclick="openLB(this.src)" loading="lazy">
        <c:forEach items="${site.galleryImages}" var="img">
          <img class="gallery-img" src="${img}" alt="${site.name}" onclick="openLB(this.src)" loading="lazy">
        </c:forEach>
      </div>
    </div>
  </div>
  </c:if>

</div>

<!-- LIGHTBOX -->
<div class="lightbox" id="lb" onclick="closeLB()">
  <img class="lightbox-img" id="lbImg" src="" alt="">
  <button class="lightbox-close" onclick="closeLB()">✕</button>
</div>

<footer class="footer">
  <div class="footer-grid">
    <div><div class="footer-brand-name"><span class="icon">🏛</span>Bharatdarshan</div></div>
    <div class="footer-col"><h5>Categories</h5>
      <a href="${pageContext.request.contextPath}/category?type=monuments">Monuments</a>
      <a href="${pageContext.request.contextPath}/category?type=temples">Temples</a>
      <a href="${pageContext.request.contextPath}/category?type=stupas">Stupas</a>
    </div>
    <div class="footer-col"><h5>Platform</h5>
      <a href="${pageContext.request.contextPath}/explore.jsp">Explore</a>
      <a href="${pageContext.request.contextPath}/saved.jsp">Saved</a>
      <a href="${pageContext.request.contextPath}/history.jsp">History</a>
    </div>
    <div class="footer-col"><h5>&nbsp;</h5></div>
  </div>
  <div class="footer-bottom">© 2024 Bharatdarshan</div>
</footer>

<script src="${pageContext.request.contextPath}/js/main.js"></script>
<script>
const PID  = '${site.id}';
const PNME = '${site.name.replace("'","\\'")}';
const PIMG = '${site.imageUrl}';
const PCAT = '${site.category}';

function showTab(id,btn){
  document.querySelectorAll('.tab-pane').forEach(p=>p.classList.remove('active'));
  document.querySelectorAll('.det-tab-btn').forEach(b=>b.classList.remove('active'));
  document.getElementById('tab-'+id).classList.add('active');
  btn.classList.add('active');
}
function saveCurrent(){
  const saved=JSON.parse(localStorage.getItem('bd_saved')||'[]');
  if(!saved.find(s=>s.id===PID)){
    saved.push({id:PID,name:PNME,imageUrl:PIMG,category:PCAT,savedAt:new Date().toISOString()});
    localStorage.setItem('bd_saved',JSON.stringify(saved));
    document.getElementById('saveDet').textContent='✅ Saved!';
    document.getElementById('saveDet').classList.add('saved');
    showToast(PNME+' saved!','🔖');
  } else { showToast('Already saved!','ℹ️'); }
}
function openLB(src){document.getElementById('lbImg').src=src;document.getElementById('lb').classList.add('open');}
function closeLB(){document.getElementById('lb').classList.remove('open');}
const _s=JSON.parse(localStorage.getItem('bd_saved')||'[]');
if(_s.find(s=>s.id===PID)){
  const b=document.getElementById('saveDet');
  if(b){b.textContent='✅ Saved';b.classList.add('saved');}
}
</script>
</body>
</html>