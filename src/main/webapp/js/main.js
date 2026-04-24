/* ═══════════════════════════════════
   BHARATDARSHAN — MAIN JS
   ═══════════════════════════════════ */

// ── NAVBAR SCROLL ──
(function() {
  const nb = document.getElementById('nb');
  if (!nb) return;
  window.addEventListener('scroll', () => {
    nb.classList.toggle('scrolled', window.scrollY > 60);
  }, { passive: true });
})();

// ── HAMBURGER ──
(function() {
  const btn = document.getElementById('hamburger');
  const menu = document.getElementById('mobileNav');
  if (!btn || !menu) return;
  btn.addEventListener('click', () => {
    menu.classList.toggle('open');
    btn.setAttribute('aria-expanded', menu.classList.contains('open'));
  });
  document.addEventListener('click', (e) => {
    if (!btn.contains(e.target) && !menu.contains(e.target)) {
      menu.classList.remove('open');
    }
  });
})();

// ── TOAST ──
function showToast(msg, emoji = '✅') {
  let t = document.getElementById('bd-toast');
  if (!t) {
    t = document.createElement('div');
    t.id = 'bd-toast';
    document.body.appendChild(t);
  }
  t.innerHTML = `<span>${emoji}</span> ${msg}`;
  t.classList.add('show');
  clearTimeout(t._tid);
  t._tid = setTimeout(() => t.classList.remove('show'), 3200);
}

// ── SAVE / UNSAVE PLACE ──
function savePlace(event, id, name, img, cat) {
  if (event) { event.preventDefault(); event.stopPropagation(); }
  const saved = getSaved();
  const exists = saved.find(s => s.id === id);
  if (!exists) {
    saved.push({ id, name, imageUrl: img, category: cat, savedAt: new Date().toISOString() });
    localStorage.setItem('bd_saved', JSON.stringify(saved));
    showToast(name + ' saved!', '🔖');
  } else {
    showToast('Already in your collection!', 'ℹ️');
  }
}

function getSaved() {
  try { return JSON.parse(localStorage.getItem('bd_saved') || '[]'); }
  catch(e) { return []; }
}

// ── SCROLL REVEAL ──
(function() {
  const items = document.querySelectorAll(
    '.cat-card, .place-card, .exp-card, .feat-card, .why-feat'
  );
  if (!items.length) return;

  items.forEach((el, i) => {
    el.style.opacity = '0';
    el.style.transform = 'translateY(22px)';
    el.style.transitionDelay = (i * 0.07) + 's';
  });

  const io = new IntersectionObserver((entries) => {
    entries.forEach(entry => {
      if (entry.isIntersecting) {
        entry.target.style.opacity = '1';
        entry.target.style.transform = 'translateY(0)';
        io.unobserve(entry.target);
      }
    });
  }, { threshold: 0.1, rootMargin: '0px 0px -40px 0px' });

  items.forEach(el => io.observe(el));
})();

// ── BACK BUTTON ──
function goBack() {
  if (document.referrer && document.referrer.includes(location.hostname)) {
    history.back();
  } else {
    location.href = 'index.jsp';
  }
}