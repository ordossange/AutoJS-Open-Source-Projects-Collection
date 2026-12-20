jQuery(function ($) {
  // FAQ Accordion
  $('.ax-faq-question').on('click', function () {
    const $item = $(this).closest('.ax-faq-item');
    const $answer = $item.find('.ax-faq-answer');
    const isOpen = $item.hasClass('ax-faq-open');

    $('.ax-faq-item').removeClass('ax-faq-open');
    $('.ax-faq-answer').slideUp(300);
    $('.ax-faq-question').attr('aria-expanded', 'false');
    $('.ax-faq-icon').text('+');

    if (!isOpen) {
      $item.addClass('ax-faq-open');
      $answer.slideDown(300);
      $(this).attr('aria-expanded', 'true');
      $(this).find('.ax-faq-icon').text('-');
    }
  });

  // Testimonials Slider (Slick)
  if ($.fn.slick) {
    $('.ax-testimonials-slider').each(function () {
      const $slider = $(this);
      $slider.slick({
        dots: true,
        arrows: true,
        infinite: true,
        speed: 500,
        autoplay: $slider.data('autoplay') === 'true',
        autoplaySpeed: $slider.data('speed') || 5000,
        slidesToShow: 2,
        slidesToScroll: 1,
        responsive: [
          { breakpoint: 992, settings: { slidesToShow: 1 } },
          { breakpoint: 768, settings: { slidesToShow: 1 } }
        ]
      });
    });
  }
});
