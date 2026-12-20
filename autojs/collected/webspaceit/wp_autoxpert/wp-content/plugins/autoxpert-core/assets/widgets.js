jQuery(function ($) {
  // Slick slider for testimonials if slick not already loaded via theme
  if ($.fn.slick) {
    $('.ax-testimonials-slider:not(.slick-initialized)').each(function () {
      const $s = $(this);
      $s.slick({
        dots: true,
        arrows: true,
        infinite: true,
        speed: 500,
        autoplay: $s.data('autoplay') === 'true',
        autoplaySpeed: $s.data('speed') || 5000,
        slidesToShow: 2,
        slidesToScroll: 1,
        responsive: [
          { breakpoint: 992, settings: { slidesToShow: 1 } },
          { breakpoint: 768, settings: { slidesToShow: 1 } }
        ]
      });
    });
  }

  // Service Search
  let searchTimer;
  const $searchForms = $('.ax-service-search');

  $searchForms.each(function () {
    const $form = $(this);
    const $input = $form.find('.ax-search-input');
    const $category = $form.find('.ax-search-category');
    const $btn = $form.find('.ax-search-btn');
    const $results = $form.find('.ax-search-results');

    function doSearch() {
      const keyword = $input.val().trim();
      const category = $category.length ? $category.val() : '';

      $btn.prop('disabled', true).text('Searching...');
      $results.html('<div class="ax-search-loading">Searching...</div>');

      $.post(autoxpert_ajax.ajax_url, {
        action: 'autoxpert_search_services',
        keyword: keyword,
        category: category
      }, function (res) {
        $btn.prop('disabled', false).text($btn.data('original-text') || 'Search');
        if (res.success) {
          $results.html(res.data.html);
        } else {
          $results.html('<div class="ax-search-no-results">' + (res.data && res.data.message ? res.data.message : 'No results found.') + '</div>');
        }
      });
    }

    // Save original button text
    if (!$btn.data('original-text')) {
      $btn.data('original-text', $btn.text().trim());
    }

    // Search on button click
    $btn.on('click', function (e) {
      e.preventDefault();
      doSearch();
    });

    // Live search on input with debounce
    $input.on('input', function () {
      clearTimeout(searchTimer);
      searchTimer = setTimeout(doSearch, 500);
    });

    // Search on category change
    if ($category.length) {
      $category.on('change', doSearch);
    }

    // Initial load: show all services
    setTimeout(doSearch, 100);
  });
});
