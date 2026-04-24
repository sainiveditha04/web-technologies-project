<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>History — Bharatdarshan</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Cinzel+Decorative:wght@400;700;900&family=Cinzel:wght@400;500;600;700&family=EB+Garamond:ital,wght@0,400;0,500;0,600;1,400;1,500&family=Nunito:wght@300;400;500;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/main.css">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/pages.css">
</head>
<body>
<nav class="navbar" id="nb">
  <div class="nav-wrap">
    <a href="<%=request.getContextPath()%>/index.jsp" class="nav-brand">
      <div class="nav-brand-icon">🏛</div>Bharatdarshan
    </a>
    <div class="nav-links">
      <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link">🏠 Home</a>
      <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link">🗺 Explore</a>
      <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link active">🕐 History</a>
      <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link">🔖 Saved</a>
    </div>
    <div class="nav-search-wrap">
      <form action="<%=request.getContextPath()%>/search" method="get">
        <input class="nav-search-input" type="text" name="q" placeholder="Search…">
        <button class="nav-search-btn" type="submit">🔍</button>
      </form>
    </div>
    <button class="hamburger" id="hamburger"><span></span><span></span><span></span></button>
  </div>
</nav>
<div class="mobile-nav" id="mobileNav">
  <a href="<%=request.getContextPath()%>/index.jsp" class="nav-link">🏠 Home</a>
  <a href="<%=request.getContextPath()%>/explore.jsp" class="nav-link">🗺 Explore</a>
  <a href="<%=request.getContextPath()%>/history.jsp" class="nav-link active">🕐 History</a>
  <a href="<%=request.getContextPath()%>/saved.jsp" class="nav-link">🔖 Saved</a>
  <form class="mobile-search" action="<%=request.getContextPath()%>/search" method="get">
    <input type="text" name="q" placeholder="Search…"><button type="submit">🔍</button>
  </form>
</div>

<div class="page-banner" style="background-image:url('https://images.unsplash.com/photo-1548013146-72479768bada?w=1600&q=80')">
  <div class="page-banner-overlay"></div>
  <div class="page-banner-inner">
    <h1>🕐 Recently Explored</h1>
    <p>Sites you've visited in this session</p>
  </div>
</div>

<section class="sec">
  <div class="saved-sec">
    <div class="saved-top">
      <div style="display:flex;align-items:center;justify-content:space-between;flex-wrap:wrap;gap:1rem;margin-bottom:1.5rem">
        <div>
          <h2 style="font-family:'Cinzel',serif;font-size:1.5rem;color:var(--maroon-dk);margin-bottom:0.3rem">Your Exploration History</h2>
          <p style="font-family:'EB Garamond',serif;font-style:italic;color:var(--txt-muted)">Sites you've explored in this browser session — most recent first</p>
        </div>
        <button class="btn btn-outline btn-sm" onclick="clearHistory()">🗑 Clear History</button>
      </div>
      <div class="saved-count-txt" id="histCount"></div>
    </div>

    <div id="histGrid" class="saved-grid"></div>

    <div style="margin-top:3rem;padding:2rem;background:var(--white);border-radius:var(--radius);box-shadow:var(--shadow-sm);border-left:4px solid var(--gold)">
      <h3 style="font-family:'Cinzel',serif;font-size:1rem;color:var(--maroon);margin-bottom:0.5rem">📌 Note about History</h3>
      <p style="font-size:0.95rem;color:var(--txt-muted);line-height:1.7">
        Your browsing history is stored in your browser session and resets when you close the tab.
        To permanently save sites for revision, use the <a href="<%=request.getContextPath()%>/saved.jsp" style="color:var(--maroon);font-weight:600">🔖 Saved Collection</a> feature — it persists across sessions.
      </p>
    </div>
  </div>
</section>

<footer class="footer">
  <div class="footer-grid">
    <div><div class="footer-brand-name"><span class="icon">🏛</span>Bharatdarshan</div></div>
    <div class="footer-col"><h5>Categories</h5>
      <a href="<%=request.getContextPath()%>/category?type=monuments">Monuments</a>
      <a href="<%=request.getContextPath()%>/category?type=temples">Temples</a>
    </div>
    <div class="footer-col"><h5>Platform</h5>
      <a href="<%=request.getContextPath()%>/explore.jsp">Explore</a>
      <a href="<%=request.getContextPath()%>/saved.jsp">Saved</a>
    </div>
    <div class="footer-col"><h5>&nbsp;</h5></div>
  </div>
  <div class="footer-bottom">© 2024 Bharatdarshan</div>
</footer>

<script src="<%=request.getContextPath()%>/js/main.js"></script>
<script>
const CTX = '<%=request.getContextPath()%>';

function loadHistory(){
  fetch(CTX+'/history-data')
    .then(r=>r.json())
    .then(data=>{
      document.getElementById('histCount').textContent =
        data.length + ' site' + (data.length!==1?'s':'') + ' visited this session';

      const grid = document.getElementById('histGrid');
      if(!data||data.length===0){
        grid.innerHTML=`<div class="empty-state">
          <div class="empty-emoji">🕐</div>
          <h3>No history yet</h3>
          <p>Start exploring heritage sites and they'll appear here automatically.</p>
          <a href="${CTX}/explore.jsp" class="btn btn-primary" style="margin-top:1rem">Start Exploring →</a>
        </div>`;
        return;
      }
      grid.innerHTML = data.map((e,i)=>`
        <div class="saved-card" style="animation-delay:${i*0.06}s">
          <div class="saved-card-img">
            <img src="${e.imageUrl}" alt="${e.siteName}" loading="lazy">
            <div class="saved-card-cat-tag">${e.category}</div>
          </div>
          <div class="saved-card-body">
            <div class="saved-card-name">${e.siteName}</div>
            <div class="saved-card-date">🕐 ${e.visitedAt}</div>
            <div class="saved-card-actions">
              <a href="${CTX}/details?id=${e.siteId}" class="btn-view-sm">Revisit →</a>
              <button class="btn-remove-sm" onclick="saveFromHistory('${e.siteId}','${e.siteName.replace(/'/g,"\\'")}','${e.imageUrl}','${e.category}')">🔖 Save</button>
            </div>
          </div>
        </div>
      `).join('');
    })
    .catch(()=>{
      document.getElementById('histGrid').innerHTML=`<div class="empty-state">
        <div class="empty-emoji">⚠️</div><h3>Could not load history</h3>
      </div>`;
    });
}

function saveFromHistory(id,name,img,cat){
  const saved=JSON.parse(localStorage.getItem('bd_saved')||'[]');
  if(!saved.find(s=>s.id===id)){
    saved.push({id,name,imageUrl:img,category:cat,savedAt:new Date().toISOString()});
    localStorage.setItem('bd_saved',JSON.stringify(saved));
    showToast(name+' saved for revision!','🔖');
  } else { showToast('Already in saved collection!','ℹ️'); }
}

function clearHistory(){
  if(confirm('Clear your exploration history for this session?')){
    fetch(CTX+'/history-data?clear=true').then(()=>loadHistory());
    showToast('History cleared','🗑');
    document.getElementById('histGrid').innerHTML=`<div class="empty-state">
      <div class="empty-emoji">🕐</div><h3>History cleared</h3>
      <a href="${CTX}/explore.jsp" class="btn btn-primary" style="margin-top:1rem">Start Exploring →</a>
    </div>`;
  }
}

loadHistory();
</script>
</body>
</html>