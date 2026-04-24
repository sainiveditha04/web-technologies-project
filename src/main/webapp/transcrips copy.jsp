<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>Transcripts — Bharatdarshan</title>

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

    <div class="nav-links">
      <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link">🏠 Home</a>
      <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link">🗺 Explore</a>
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

<!-- ══ MOBILE NAV (UPDATED) ══ -->
<div class="mobile-nav" id="mobileNav">
  <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link">🏠 Home</a>
  <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link">🗺 Explore</a>
  <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link">🕐 History</a>
  <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link">🔖 Saved</a>

  <form class="mobile-search" action="<%=request.getContextPath()%>/search" method="get">
    <input type="text" name="q" placeholder="Search…">
    <button type="submit">🔍</button>
  </form>
</div>

<!-- ══ PAGE CONTENT (UNCHANGED) ══ -->

<div class="page-banner" style="background-image:url('https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=1600&q=80')">
  <div class="page-banner-overlay"></div>
  <div class="page-banner-inner">
    <h1>📜 Inscriptions &amp; Transcripts</h1>
    <p>Original texts from ancient India — edicts, epigraphs, and manuscripts</p>
  </div>
</div>

<section class="sec">
  <div class="trans-sec">

    <div class="trans-filters">
      <div class="filter-grp">
        <label>Filter by Ruler / Writer</label>
        <select id="writerSel" onchange="loadTrans()">
          <option value="">All Writers</option>
          <option value="Ashoka">Emperor Ashoka</option>
          <option value="Shah Jahan">Shah Jahan</option>
          <option value="Raja Raja">Raja Raja Chola I</option>
          <option value="Government">Government of India</option>
        </select>
      </div>

      <div class="filter-grp">
        <label>Filter by Monument</label>
        <select id="placeSel" onchange="loadTrans()">
          <option value="">All Monuments</option>
          <option value="Taj Mahal">Taj Mahal</option>
          <option value="Red Fort">Red Fort</option>
          <option value="Brihadeeswarar">Brihadeeswarar</option>
          <option value="Sanchi">Sanchi Stupa</option>
          <option value="Ashoka">Ashokan Edicts</option>
          <option value="Meenakshi">Meenakshi Temple</option>
        </select>
      </div>
    </div>

    <div class="timeline">
      <div class="tl-node"><div class="tl-year">272 BCE</div><div class="tl-label">Ashokan Edicts</div></div>
      <div class="tl-line"></div>
      <div class="tl-node"><div class="tl-year">1003 CE</div><div class="tl-label">Chola Inscriptions</div></div>
      <div class="tl-line"></div>
      <div class="tl-node"><div class="tl-year">1638 CE</div><div class="tl-label">Mughal Calligraphy</div></div>
      <div class="tl-line"></div>
      <div class="tl-node"><div class="tl-year">1947 CE</div><div class="tl-label">Independent India</div></div>
    </div>

    <div id="transList" class="trans-list">
      <div class="loading-spin"><div class="spinner"></div> Loading inscriptions…</div>
    </div>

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
      <a href="<%=request.getContextPath()%>/saved.jsp">Saved</a>
      <a href="<%=request.getContextPath()%>/explore.jsp">Explore</a>
    </div>

    <div class="footer-col"><h5>&nbsp;</h5></div>
  </div>

  <div class="footer-bottom">© 2024 Bharatdarshan</div>
</footer>

<script src="<%=request.getContextPath()%>/js/main.js"></script>

<script>
const CTX = '<%=request.getContextPath()%>';

function loadTrans() {
  const writer = document.getElementById('writerSel').value;
  const place  = document.getElementById('placeSel').value;
  const list   = document.getElementById('transList');

  list.innerHTML = '<div class="loading-spin"><div class="spinner"></div> Loading…</div>';

  fetch(CTX + '/transcripts-data?writer=' + encodeURIComponent(writer) + '&place=' + encodeURIComponent(place))
    .then(r => r.json())
    .then(data => {
      if (!data || data.length === 0) {
        list.innerHTML = '<div class="empty-state"><div class="empty-emoji">📜</div><h3>No transcripts found</h3><p>Try changing the filters above.</p></div>';
        return;
      }

      list.innerHTML = data.map(p => `
        <div class="trans-card">
          <div class="trans-card-img">
            <img src="${p.imageUrl}" alt="${p.name}" loading="lazy">
          </div>

          <div class="trans-card-body">
            <div class="trans-meta">
              <span class="trans-name">${p.name}</span>
              <span class="trans-author">✍ ${p.builtBy}</span>
              <span class="trans-yr">${p.builtYear}</span>
            </div>

            <blockquote class="trans-quote">"${p.transcript}"</blockquote>
            <p class="trans-expl">${p.transcriptExplanation}</p>

            <div class="trans-actions">
              <a href="${CTX}/details?id=${p.id}" class="btn btn-outline btn-sm">View Full Site →</a>
              <button class="btn-save-trans" onclick="saveTranscript('${p.id}', '${p.name.replace(/'/g,"\\'")}', '${p.imageUrl}')">🔖 Save Transcript</button>
            </div>
          </div>
        </div>
      `).join('');
    })
    .catch(() => {
      list.innerHTML = '<div class="empty-state"><div class="empty-emoji">⚠️</div><h3>Error loading</h3><p>Please try again.</p></div>';
    });
}

function saveTranscript(id, name, img) {
  const saved = JSON.parse(localStorage.getItem('bd_saved') || '[]');
  const key = 'transcript_' + id;

  if (!saved.find(s => s.id === key)) {
    saved.push({
      id: key,
      name: name + ' — Transcript',
      imageUrl: img,
      category: 'transcripts',
      savedAt: new Date().toISOString()
    });

    localStorage.setItem('bd_saved', JSON.stringify(saved));
    showToast('Transcript saved!', '🔖');
  } else {
    showToast('Already saved!', 'ℹ️');
  }
}

loadTrans();
</script>

</body>
</html>