/* ============================================================
   AUTOXTION — Landing page logic
   Plain JS. No build step. Ported from "AUTOXTION Landing v3".
   ============================================================ */
(function () {
  'use strict';

  /* ---- Point this at the real form receiver before launch. ----
     While it is null the form validates and simulates a 700ms round trip. */
  var ENDPOINT = null;

  /* ========================= 1 · COPY ========================= */

  var AR = {
    nav0:'الرئيسية', nav1:'المزايا', nav2:'المنتج', nav3:'القطاعات', nav4:'تواصل معنا',
    ctaTop:'تواصل معنا',
    heroTitle1:'تدرّب على المهمة', heroTitle2:'الحقيقية',
    heroLede:'التدريب على السلامة لا ينتهي عند شهادة ضع المتدرب داخل سيناريو يحاكي موقع العمل، ودعه يتصرف كما سيتصرف في الواقع.',
    whyLead:'لا نسأل ماذا يعرف نقيس ما يفعله',
    whyTail:'كل قرار حركة واستجابة أثناء الجلسة تصبح جزءًا من التقييم',
    areasLead:'أربعة مسارات تجربة تدريب واحدة',
    area0t:'الواقع الافتراضي', area0b:'محاكاة غامرة للعمليات الميدانية في بيئة آمنة تماماً.',
    area1t:'الذكاء الاصطناعي', area1b:'مدرّب ذكي يحلّل الأداء لحظياً ويقدّم تغذية راجعة.',
    area2t:'الواقع الممتد',    area2b:'محتوى رقمي يُدمج مع بيئة العمل الحقيقية للموظف.',
    area3t:'الطوارئ والمخاطر', area3b:'الحرائق، تسرّب الوقود، انفجارات الغاز، والإخلاء الآمن.',
    quote:'«ليس عرضاً تصوّرياً — هذا يعمل الآن على الجهاز.»',
    num1:'٠١', num4:'٠٤',
    secLead:'مصمّم لبيئات العمل عالية المخاطر',
    sector0:'محطات الوقود', sector1:'النفط والغاز', sector2:'الطاقة', sector3:'القطاع الخاص',
    contactTitle:'ابدأ رحلة التحول في التدريب',
    contactBody:'اعرض سيناريو حقيقي على فريقك، ودعه يتدرب ويتصرف ويُقيَّم على الجهاز نفسه.',
    contactCta:'احجز عرضاً الآن',
    emailLabel:'البريد الإلكتروني', phoneLabel:'رقم الجوال', cityLabel:'الموقع',
    city:'الرياض، السعودية', cityFull:'الرياض، المملكة العربية السعودية',
    fName:'الاسم', pName:'الاسم الكامل',
    fCompany:'اسم الجهة', pCompany:'اسم الشركة أو الجهة',
    fEmail:'البريد الإلكتروني', fPhone:'رقم الجوال', fDial:'كود الدولة',
    fTopic:'كيف نقدر نساعدك؟',
    fMessage:'الرسالة', pMessage:'اذكر احتياج فريقك التدريبي',
    footDesc:'نساعد مؤسسات النفط ومحطات الوقود والصناعة على بيئة عمل أكثر أمانًا وكفاءة عبر حلول التدريب الذكية.',
    colLinks:'روابط', colContact:'تواصل معنا',
    copyright:'© 2026 AUTOXTION. جميع الحقوق محفوظة.',
    mTitle:'اطلب عرضًا تجريبيًا',
    mSub:'املأ البيانات وسنتواصل معك قريبًا لترتيب العرض.',
    mSubmit:'إرسال الطلب',
    mSent:'✓ تم إرسال طلبك بنجاح، سنتواصل معك قريبًا.',
    close:'إغلاق',
    sending:'جارٍ الإرسال…',
    sent:'تم الإرسال. سنتواصل معك.',
    failed:'تعذّر الإرسال. حاول مرة أخرى أو راسلنا مباشرة.',
    errRequired:'هذا الحقل مطلوب', errShort:'الاسم قصير جداً',
    errEmail:'أدخل بريداً إلكترونياً صحيحاً', errPhone:'أدخل رقماً صحيحاً',
    soundOn:'تشغيل الصوت', soundOff:'كتم الصوت',
    soundStateOn:'الصوت مفعّل', soundStateOff:'الصوت مكتوم',
    topics:['عرض تجريبي للمنصة','معرفة الأسعار والباقات','تدريب موظفي منشأتي','استفسار عام','أخرى'],
    title:'AUTOXTION — تدريب السلامة بالواقع الممتد والذكاء الاصطناعي'
  };

  var EN = {
    nav0:'Home', nav1:'Benefits', nav2:'Product', nav3:'Sectors', nav4:'Contact us',
    ctaTop:'Get in touch',
    heroTitle1:'TRAIN ON THE REAL', heroTitle2:'TASK',
    heroLede:'Safety training is not a certificate on a wall. The trainee stands in their real workplace and acts with bare hands.',
    whyLead:'We do not ask what they know. We measure what they do.',
    whyTail:'Every decision, movement and response during the session becomes part of the assessment.',
    areasLead:'Four tracks, one training experience',
    area0t:'Virtual reality',         area0b:'Immersive simulation of field operations in a completely safe environment.',
    area1t:'Artificial intelligence', area1b:'An intelligent coach analyses performance live and responds.',
    area2t:'Extended reality',        area2b:'Digital content merged with the employee’s real working environment.',
    area3t:'Emergency response',      area3b:'Fire, fuel leaks, gas explosions and safe evacuation.',
    quote:'"This is not a concept demo — it runs on the device today."',
    num1:'01', num4:'04',
    secLead:'Built for high-risk working environments.',
    sector0:'Fuel stations', sector1:'Oil and gas', sector2:'Energy', sector3:'Private sector',
    contactTitle:'Start the shift in how your teams train',
    contactBody:'Put the scenario in front of your team and measure their competency on the device — not in a test room.',
    contactCta:'Book a demo',
    emailLabel:'Email', phoneLabel:'Phone number', cityLabel:'Location',
    city:'Riyadh, Saudi Arabia', cityFull:'Riyadh, Kingdom of Saudi Arabia',
    fName:'Name', pName:'Your full name',
    fCompany:'Company name', pCompany:'Your company name',
    fEmail:'Email', fPhone:'Phone number', fDial:'Country code',
    fTopic:'How can we help?',
    fMessage:'Message', pMessage:'Describe your training needs',
    footDesc:'We help oil, fuel-station and industrial organisations reach safer, more efficient operations through intelligent training.',
    colLinks:'Links', colContact:'Contact',
    copyright:'© 2026 AUTOXTION. All rights reserved.',
    mTitle:'Request a demo',
    mSub:'Fill in your details and we will contact you shortly to arrange the demo.',
    mSubmit:'Send request',
    mSent:'✓ Your request was sent. We will be in touch shortly.',
    close:'Close',
    sending:'Sending…',
    sent:'Sent. We will be in touch.',
    failed:'Could not send. Try again or email us directly.',
    errRequired:'This field is required', errShort:'Name is too short',
    errEmail:'Enter a valid email address', errPhone:'Enter a valid number',
    soundOn:'Sound on', soundOff:'Mute',
    soundStateOn:'Sound on', soundStateOff:'Sound muted',
    topics:['Platform demo','Pricing and packages','Training my facility staff','General enquiry','Other'],
    title:'AUTOXTION — XR and AI safety training'
  };

  var DIAL = [
    ['+966','🇸🇦 +966'], ['+971','🇦🇪 +971'],
    ['+965','🇰🇼 +965'], ['+974','🇶🇦 +974'],
    ['+973','🇧🇭 +973'], ['+968','🇴🇲 +968'],
    ['+20','🇪🇬 +20'],   ['+962','🇯🇴 +962'],
    ['+44','🇬🇧 +44'],   ['+1','🇺🇸 +1']
  ];

  /* ========================= 2 · STATE ========================= */

  var lang = 'ar';
  var sound = null;               // id of the single unmuted video
  var lenis = null;               // smooth-scroll instance, once it boots
  var t = AR;
  var $  = function (s, r) { return (r || document).querySelector(s); };
  var $$ = function (s, r) { return Array.prototype.slice.call((r || document).querySelectorAll(s)); };

  /* ========================= 3 · ICONS ========================= */
  /* Lucide is the source; the inline fallbacks keep the page whole if the CDN
     is blocked or slow — an empty circle reads as a broken button. */

  var FALLBACK = {
    ArrowLeft:'<path d="m12 19-7-7 7-7"/><path d="M19 12H5"/>',
    ArrowRight:'<path d="M5 12h14"/><path d="m12 5 7 7-7 7"/>',
    VolumeX:'<path d="M11 5 6 9H2v6h4l5 4z"/><path d="m22 9-6 6"/><path d="m16 9 6 6"/>',
    Volume2:'<path d="M11 5 6 9H2v6h4l5 4z"/><path d="M16 9a5 5 0 0 1 0 6"/><path d="M19.4 5.6a9 9 0 0 1 0 12.8"/>'
  };

  function iconSVG(name, size) {
    var inner = '';
    var L = window.lucide;
    var node = L && L.icons && L.icons[name];
    if (node && node.map) {
      inner = node.map(function (c) {
        var tag = c[0], attrs = c[1] || {}, a = '';
        for (var k in attrs) { if (Object.prototype.hasOwnProperty.call(attrs, k)) a += ' ' + k + '="' + attrs[k] + '"'; }
        return '<' + tag + a + '></' + tag + '>';
      }).join('');
    }
    if (!inner) inner = FALLBACK[name] || '';
    if (!inner) return '';
    return '<svg width="' + size + '" height="' + size + '" viewBox="0 0 24 24" fill="none" ' +
           'stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" ' +
           'aria-hidden="true" focusable="false" style="display:block">' + inner + '</svg>';
  }

  function paintIcons() {
    var arrow = lang === 'ar' ? 'ArrowLeft' : 'ArrowRight';
    $$('[data-icon]').forEach(function (el) {
      var kind = el.getAttribute('data-icon');
      var size = parseInt(el.getAttribute('data-icon-size'), 10) || 17;
      var name;
      if (kind === 'arrow') name = arrow;
      else if (kind === 'volume') name = (sound === el.getAttribute('data-sound')) ? 'Volume2' : 'VolumeX';
      else return;
      el.innerHTML = iconSVG(name, size);
    });
  }

  /* ========================= 4 · LANGUAGE ========================= */

  function fillSelects() {
    $$('[data-dial]').forEach(function (sel) {
      var keep = sel.value || '+966';
      sel.innerHTML = DIAL.map(function (d) { return '<option value="' + d[0] + '">' + d[1] + '</option>'; }).join('');
      sel.value = keep;
    });
    $$('[data-topics]').forEach(function (sel) {
      var i = sel.selectedIndex;
      sel.innerHTML = t.topics.map(function (o) { return '<option>' + o + '</option>'; }).join('');
      if (i > -1) sel.selectedIndex = i;
    });
  }

  function applyLang(next) {
    lang = next;
    t = (lang === 'ar') ? AR : EN;

    var root = document.documentElement;
    root.setAttribute('lang', lang);
    root.setAttribute('dir', lang === 'ar' ? 'rtl' : 'ltr');
    document.title = t.title;

    $$('[data-i18n]').forEach(function (el) {
      var v = t[el.getAttribute('data-i18n')];
      if (v != null) el.textContent = v;
    });
    $$('[data-i18n-ph]').forEach(function (el) {
      var v = t[el.getAttribute('data-i18n-ph')];
      if (v != null) el.setAttribute('placeholder', v);
    });
    $$('[data-i18n-al]').forEach(function (el) {
      var v = t[el.getAttribute('data-i18n-al')];
      if (v != null) { el.setAttribute('aria-label', v); if (el.title) el.setAttribute('title', v); }
    });

    $('#btn-ar').classList.toggle('is-on', lang === 'ar');
    $('#btn-en').classList.toggle('is-on', lang === 'en');
    $('#btn-ar').setAttribute('aria-pressed', String(lang === 'ar'));
    $('#btn-en').setAttribute('aria-pressed', String(lang === 'en'));

    fillSelects();
    paintIcons();
    paintSoundLabels();
  }

  /* ========================= 5 · SOUND ========================= */
  /* One unmuted video at a time: unmuting any video mutes the rest. */

  function paintSoundLabels() {
    $$('[data-sound]').forEach(function (btn) {
      var on = sound === btn.getAttribute('data-sound');
      var label = on ? t.soundOff : t.soundOn;
      btn.setAttribute('aria-label', label);
      btn.setAttribute('title', label);
    });
    var live = $('#sound-announce');
    if (live) live.textContent = sound ? t.soundStateOn : t.soundStateOff;
  }

  function setSound(key) {
    sound = (sound === key) ? null : key;
    ['hero', 'areas'].forEach(function (k) {
      var v = document.getElementById('vid-' + k);
      if (!v) return;
      v.muted = (k !== sound);
      if (k === sound) { v.volume = 1; var p = v.play(); if (p && p.catch) p.catch(function () {}); }
    });
    paintSoundLabels();
    paintIcons();
  }

  /* ========================= 6 · MODAL ========================= */

  var modal = $('#modal');
  var lastFocus = null;

  function openModal(e) {
    if (e) e.preventDefault();
    lastFocus = document.activeElement;
    modal.hidden = false;
    document.body.style.overflow = 'hidden';
    if (lenis) lenis.stop();
    var first = modal.querySelector('input, select, textarea, button');
    if (first) first.focus();
  }

  function closeModal() {
    modal.hidden = true;
    document.body.style.overflow = '';
    if (lenis) lenis.start();
    if (lastFocus && lastFocus.focus) lastFocus.focus();
  }

  /* ========================= 7 · FORM ========================= */
  /* Both forms — inline and modal — run through the same validator.
     Values are read from the submitted form itself, so the modal is not
     a second, disconnected copy of the state. */

  var RE_EMAIL = /^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/;
  var RE_PHONE = /^[0-9\s-]{6,15}$/;

  function readForm(form) {
    var data = {};
    new FormData(form).forEach(function (v, k) { data[k] = typeof v === 'string' ? v : ''; });
    return data;
  }

  function validate(data) {
    var e = {};
    var name  = (data.name  || '').trim();
    var email = (data.email || '').trim();
    var phone = (data.phone || '').trim();
    if (!name) e.name = t.errRequired;
    else if (name.length < 2) e.name = t.errShort;
    if (!email) e.email = t.errRequired;
    else if (!RE_EMAIL.test(email)) e.email = t.errEmail;
    if (phone && !RE_PHONE.test(phone)) e.phone = t.errPhone;
    return e;
  }

  function paintErrors(form, errors) {
    $$('[data-err]', form).forEach(function (slot) {
      var key = slot.getAttribute('data-err');
      slot.textContent = errors[key] || '';
      var field = form.querySelector('[name="' + key + '"]');
      if (field) {
        if (errors[key]) field.setAttribute('aria-invalid', 'true');
        else field.removeAttribute('aria-invalid');
      }
    });
  }

  function setStatus(form, text, isError) {
    var el = $('[data-status]', form);
    if (!el) return;
    el.textContent = text;
    el.classList.toggle('is-error', !!isError);
  }

  function wireForm(form) {
    if (!form) return;

    form.addEventListener('input', function (ev) {
      var name = ev.target.name;
      if (!name) return;
      var slot = form.querySelector('[data-err="' + name + '"]');
      if (slot && slot.textContent) { slot.textContent = ''; ev.target.removeAttribute('aria-invalid'); }
      setStatus(form, '', false);
    });

    form.addEventListener('submit', function (ev) {
      ev.preventDefault();
      var data = readForm(form);
      var errors = validate(data);
      paintErrors(form, errors);
      setStatus(form, '', false);

      if (Object.keys(errors).length) {
        var first = form.querySelector('[aria-invalid="true"]');
        if (first) first.focus();
        return;
      }

      var btn = form.querySelector('button[type="submit"]');
      var btnText = btn ? $('.submit__t', btn) : null;
      var idleLabel = btnText ? btnText.textContent : (btn ? btn.textContent : '');

      if (btn) {
        btn.disabled = true;
        btn.classList.add('is-sending');
        if (btnText) btnText.textContent = t.sending; else btn.textContent = t.sending;
      }

      var done = function (ok) {
        if (btn) {
          btn.disabled = false;
          btn.classList.remove('is-sending');
          if (btnText) btnText.textContent = idleLabel; else btn.textContent = idleLabel;
        }
        if (ok) {
          setStatus(form, form.id === 'form-modal' ? t.mSent : t.sent, false);
          form.reset();
          fillSelects();
        } else {
          setStatus(form, t.failed, true);
        }
      };

      if (ENDPOINT) {
        fetch(ENDPOINT, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(data)
        }).then(function (res) {
          if (!res.ok) throw new Error(res.status);
          done(true);
        })['catch'](function () { done(false); });
      } else {
        setTimeout(function () { done(true); }, 700);
      }
    });
  }

  /* ========================= 8 · MOTION ========================= */

  function reduced() {
    return window.matchMedia && window.matchMedia('(prefers-reduced-motion: reduce)').matches;
  }

  function revealAll() {
    $$('[data-fade],[data-load]').forEach(function (el) {
      el.style.opacity = '1';
      el.style.transform = 'none';
    });
  }

  function buildWhyLine(g) {
    var line = $('#why-line');
    if (!line || !window.SplitType || line.dataset.axBuilt) return;
    line.dataset.axBuilt = '1';

    var words = [];
    $$('[data-why-part]', line).forEach(function (part) {
      new window.SplitType(part, { types: 'words' }).words.forEach(function (w) {
        w.style.display = 'inline-block';
        words.push(w);
      });
    });
    if (!words.length) return;

    g.set(words, { yPercent: 60, opacity: 0 });
    var play = new IntersectionObserver(function (entries) {
      entries.forEach(function (e) {
        if (!e.isIntersecting) return;
        play.unobserve(e.target);
        g.to(words, { yPercent: 0, opacity: 1, duration: 0.62, ease: 'power3.out', stagger: 0.035 });
      });
    }, { threshold: 0.25 });
    play.observe(line);
  }

  /* While Lenis drives the scroll, a plain href="#why" jump is swallowed.
     Route every in-page anchor through it instead. */
  function wireAnchors() {
    $$('a[href^="#"]').forEach(function (a) {
      if (a.hasAttribute('data-modal-open')) return;   // CTAs open the dialog
      a.addEventListener('click', function (e) {
        var id = a.getAttribute('href');
        if (!id || id === '#') {
          e.preventDefault();
          lenis.scrollTo(0, { duration: 1.05 });
          return;
        }
        var target = document.querySelector(id);
        if (!target) return;
        e.preventDefault();
        lenis.scrollTo(target, { duration: 1.05 });
      });
    });
  }

  function boot() {
    var g = window.gsap;
    if (reduced() || !g) { revealAll(); return; }

    if (window.Lenis) {
      lenis = new window.Lenis({ duration: 1.05, smoothWheel: true });
      var raf = function (time) { lenis.raf(time); requestAnimationFrame(raf); };
      requestAnimationFrame(raf);
      wireAnchors();
    }

    var ease = 'power3.out';

    g.utils.toArray('[data-load]').forEach(function (el) {
      var i = parseInt(el.getAttribute('data-load'), 10) || 1;
      g.from(el, { y: 26, opacity: 0, duration: 0.85, ease: ease, delay: 0.3 + i * 0.1 });
    });

    var io = new IntersectionObserver(function (entries) {
      entries.forEach(function (e) {
        if (!e.isIntersecting) return;
        var i = parseInt(e.target.getAttribute('data-fade'), 10) || 1;
        g.to(e.target, { y: 0, opacity: 1, duration: 0.8, ease: ease, delay: i * 0.07, overwrite: true });
        io.unobserve(e.target);
      });
    }, { threshold: 0.12, rootMargin: '0px 0px -6% 0px' });

    var fades = g.utils.toArray('[data-fade]');
    fades.forEach(function (el) { g.set(el, { y: 26, opacity: 0 }); io.observe(el); });

    buildWhyLine(g);

    /* Safety net: nothing is allowed to stay invisible */
    setTimeout(function () {
      fades.forEach(function (el) {
        if (getComputedStyle(el).opacity === '0') g.set(el, { y: 0, opacity: 1 });
      });
    }, 3000);
  }

  /* Only the hero loads eagerly; the rest play on entry and pause on exit */
  function wireVideos() {
    /* The hero carries a poster, so a failed or slow video degrades to a still
       frame rather than a flat panel. Nothing to toggle. */
    var vio = new IntersectionObserver(function (entries) {
      entries.forEach(function (e) {
        var v = e.target;
        if (e.isIntersecting) {
          if (reduced()) return;
          if (v.preload === 'none') v.preload = 'auto';
          var p = v.play(); if (p && p.catch) p['catch'](function () {});
        } else { v.pause(); }
      });
    }, { rootMargin: '200px' });
    $$('video[data-lazyvid]').forEach(function (v) { vio.observe(v); });
  }

  /* ========================= 9 · WIRE UP ========================= */

  function init() {
    fillSelects();
    applyLang('ar');

    $('#btn-ar').addEventListener('click', function () { applyLang('ar'); });
    $('#btn-en').addEventListener('click', function () { applyLang('en'); });

    $$('[data-sound]').forEach(function (btn) {
      btn.addEventListener('click', function () { setSound(btn.getAttribute('data-sound')); });
    });

    $$('[data-modal-open]').forEach(function (el) { el.addEventListener('click', openModal); });
    $$('[data-modal-close]').forEach(function (el) { el.addEventListener('click', closeModal); });
    modal.addEventListener('click', function (e) { if (e.target === modal) closeModal(); });
    document.addEventListener('keydown', function (e) {
      if (e.key === 'Escape' && !modal.hidden) closeModal();
    });

    wireForm($('#form-inline'));
    wireForm($('#form-modal'));
    wireVideos();

    /* The libraries are deferred, so they may land after this file runs. */
    if (document.readyState === 'complete') { boot(); paintIcons(); }
    else { window.addEventListener('load', function () { boot(); paintIcons(); }); }
  }

  if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', init);
  else init();
})();
