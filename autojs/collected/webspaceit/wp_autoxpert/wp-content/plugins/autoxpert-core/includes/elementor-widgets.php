<?php
add_action('elementor/widgets/register', function ($widgets_manager) {
    require_once AUTOXPERT_CORE_PATH . 'includes/widgets/hero-section.php';
    require_once AUTOXPERT_CORE_PATH . 'includes/widgets/service-card.php';
    require_once AUTOXPERT_CORE_PATH . 'includes/widgets/team-grid.php';
    require_once AUTOXPERT_CORE_PATH . 'includes/widgets/testimonials-slider.php';
    require_once AUTOXPERT_CORE_PATH . 'includes/widgets/faq-accordion.php';
    require_once AUTOXPERT_CORE_PATH . 'includes/widgets/contact-info.php';
    require_once AUTOXPERT_CORE_PATH . 'includes/widgets/service-search.php';

    $widgets_manager->register(new \AutoXpert_Hero_Section());
    $widgets_manager->register(new \AutoXpert_Service_Card());
    $widgets_manager->register(new \AutoXpert_Team_Grid());
    $widgets_manager->register(new \AutoXpert_Testimonials_Slider());
    $widgets_manager->register(new \AutoXpert_FAQ_Accordion());
    $widgets_manager->register(new \AutoXpert_Contact_Info());
    $widgets_manager->register(new \AutoXpert_Service_Search());
});

add_action('elementor/elements/categories_registered', function ($elements_manager) {
    $elements_manager->add_category('autoxpert', [
        'title' => __('AutoXpert', 'autoxpert-core'),
        'icon'  => 'fa fa-car',
    ]);
});

add_action('elementor/frontend/after_enqueue_styles', function () {
    wp_enqueue_style('jquery-slick');
    wp_enqueue_style('jquery-slick-theme');
    wp_enqueue_style('autoxpert-widgets', AUTOXPERT_CORE_URL . 'assets/widgets.css', [], AUTOXPERT_CORE_VERSION);
});

add_action('elementor/frontend/after_register_scripts', function () {
    wp_register_script('jquery-slick', 'https://cdnjs.cloudflare.com/ajax/libs/slick-carousel/1.9.0/slick.min.js', ['jquery'], '1.9.0', true);
    wp_register_style('jquery-slick', 'https://cdnjs.cloudflare.com/ajax/libs/slick-carousel/1.9.0/slick.min.css', [], '1.9.0');
    wp_register_style('jquery-slick-theme', 'https://cdnjs.cloudflare.com/ajax/libs/slick-carousel/1.9.0/slick-theme.min.css', [], '1.9.0');
    wp_register_script('autoxpert-widgets', AUTOXPERT_CORE_URL . 'assets/widgets.js', ['jquery', 'jquery-slick'], AUTOXPERT_CORE_VERSION, true);
    wp_localize_script('autoxpert-widgets', 'autoxpert_ajax', ['ajax_url' => admin_url('admin-ajax.php')]);
});

add_action('elementor/preview/enqueue_scripts', function () {
    wp_enqueue_script('autoxpert-widgets');
});

// Add Bengali-supporting Google Fonts to Elementor
add_filter('elementor/fonts/additional_fonts', function ($additional_fonts) {
    $bengali_fonts = [
        'Noto Sans Bengali' => 'system',
        'Hind Siliguri' => 'system',
        'Baloo Da 2' => 'display',
        'Galada' => 'display',
        'Noto Serif Bengali' => 'system',
    ];
    return array_merge($additional_fonts, $bengali_fonts);
});

// Add Bengali fonts to Elementor font groups
add_filter('elementor/fonts/groups', function ($font_groups) {
    $font_groups['bengali'] = __('Bengali', 'autoxpert-core');
    return $font_groups;
});


