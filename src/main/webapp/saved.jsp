<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>Saved — Bharatdarshan</title>

  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Cinzel+Decorative:wght@400;700;900&family=Cinzel:wght@400;500;600;700&family=EB+Garamond:ital,wght@0,400;0,500;0,600;1,400;1,500&family=Nunito:wght@300;400;500;600;700&display=swap" rel="stylesheet">

  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/main.css">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/pages.css">
</head>

<body>

<!-- ══ NAVBAR (UPDATED) ══ -->
<nav class="navbar" id="nb">
  <div class="nav-wrap">

    <a href="<%=request.getContextPath()%>/index.jsp" class="nav-brand">
      <div class="nav-brand-icon">🏛</div>Bharatdarshan
    </a>

    <!-- ✅ UPDATED NAV LINKS -->
    <div class="nav-links">
      <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link">🏠 Home</a>
      <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link">🗺 Explore</a>
      <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link">🕐 History</a>
      <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link active">🔖 Saved</a>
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

<!-- ══ MOBILE NAV (UPDATED) ══ -->
<div class="mobile-nav" id="mobileNav">
  <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link">🏠 Home</a>
  <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link">🗺 Explore</a>
  <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link">🕐 History</a>
  <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link active">🔖 Saved</a>

  <form class="mobile-search" action="<%=request.getContextPath()%>/search" method="get">
    <input type="text" name="q" placeholder="Search…">
    <button type="submit">🔍</button>
  </form>
</div>

<!-- ══ PAGE CONTENT (UNCHANGED) ══ -->

<div class="page-banner" style="background-image:url('https://images.unsplash.com/photo-1548013146-72479768bada?w=1600&q=80')">
  <div class="page-banner-overlay"></div>
  <div class="page-banner-inner">
    <h1>🔖 Your Saved Collection</h1>
    <p>Heritage sites and transcripts you've bookmarked</p>
  </div>
</div>

<section class="sec">
  <div class="saved-sec">

    <div class="saved-top">
      <div class="controls-bar">

        <div class="filter-pills" id="filterPills">
          <button class="pill active" onclick="setFilter('all',this)">All</button>
          <button class="pill" onclick="setFilter('monuments',this)">🏰 Monuments</button>
          <button class="pill" onclick="setFilter('temples',this)">🛕 Temples</button>
          <button class="pill" onclick="setFilter('stupas',this)">☸️ Stupas</button>
          <button class="pill" onclick="setFilter('museums',this)">🏛️ Museums</button>
          <button class="pill" onclick="setFilter('statues',this)">🗿 Statues</button>
          <button class="pill" onclick="setFilter('transcripts',this)">📜 Transcripts</button>
        </div>

        <select class="ctrl-select" id="sortSel" onchange="renderSaved()">
          <option value="date-desc">Newest First</option>
          <option value="date-asc">Oldest First</option>
          <option value="name-asc">Name A–Z</option>
          <option value="name-desc">Name Z–A</option>
        </select>

      </div>

      <div class="saved-count-txt" id="savedCount"></div>
    </div>

    <div class="saved-grid" id="savedGrid"></div>

  </div>
</section>

<footer class="footer">
  <div class="footer-grid">
    <div><div class="footer-brand-name"><span class="icon">🏛</span>Bharatdarshan</div></div>

    <div class="footer-col">
      <h5>Categories</h5>
      <a href="<%=request.getContextPath()%>/category?type=monuments">Monuments</a>
      <a href="<%=request.getContextPath()%>/category?type=temples">Temples</a>
    </div>

    <div class="footer-col">
      <h5>Platform</h5>
      <a href="<%=request.getContextPath()%>/explore.jsp">Explore</a>
      <a href="<%=request.getContextPath()%>/transcripts.jsp">Transcripts</a>
    </div>

    <div class="footer-col"><h5>&nbsp;</h5></div>
  </div>

  <div class="footer-bottom">© 2024 Bharatdarshan</div>
</footer>

<script src="<%=request.getContextPath()%>/js/main.js"></script>

<script>
const CTX = '<%=request.getContextPath()%>';
let curFilter = 'all';

function setFilter(cat, el) {
  curFilter = cat;
  document.querySelectorAll('#filterPills .pill').forEach(p => p.classList.remove('active'));
  el.classList.add('active');
  renderSaved();
}

function renderSaved() {
  const all = JSON.parse(localStorage.getItem('bd_saved') || '[]');
  const sort = document.getElementById('sortSel').value;
  let items = curFilter === 'all' ? [...all] : all.filter(s => s.category === curFilter);

  items.sort((a,b) => {
    if (sort === 'name-asc') return a.name.localeCompare(b.name);
    if (sort === 'name-desc') return b.name.localeCompare(a.name);
    if (sort === 'date-asc') return new Date(a.savedAt) - new Date(b.savedAt);
    return new Date(b.savedAt) - new Date(a.savedAt);
  });

  document.getElementById('savedCount').textContent =
    items.length + ' item' + (items.length !== 1 ? 's' : '') + ' saved';

  const grid = document.getElementById('savedGrid');

  if (items.length === 0) {
    grid.innerHTML = `<div class="empty-state">
      <div class="empty-emoji">🔖</div>
      <h3>Nothing saved yet</h3>
      <p>Explore heritage sites and click the save button to bookmark them here.</p>
      <a href="${CTX}/explore.jsp" class="btn btn-primary" style="margin-top:1rem">Start Exploring →</a>
    </div>`;
    return;
  }

  grid.innerHTML = items.map(item => {
    const viewId = item.id.replace('transcript_','');
    const date = new Date(item.savedAt).toLocaleDateString('en-IN',{day:'numeric',month:'short',year:'numeric'});

    return `<div class="saved-card">
      <div class="saved-card-img">
        <img src="${item.imageUrl}" alt="${item.name}" loading="lazy">
        <div class="saved-card-cat-tag">${item.category}</div>
      </div>

      <div class="saved-card-body">
        <div class="saved-card-name">${item.name}</div>
        <div class="saved-card-date">Saved ${date}</div>

        <div class="saved-card-actions">
          <a href="${CTX}/details?id=${viewId}" class="btn-view-sm">View →</a>
          <button class="btn-remove-sm" onclick="removeSaved('${item.id}')">✕ Remove</button>
        </div>
      </div>
    </div>`;
  }).join('');
}

function removeSaved(id) {
  let s = JSON.parse(localStorage.getItem('bd_saved') || '[]');
  s = s.filter(x => x.id !== id);
  localStorage.setItem('bd_saved', JSON.stringify(s));
  renderSaved();
  showToast('Removed from saved', '🗑');
}

renderSaved();
</script>

</body>
</html>