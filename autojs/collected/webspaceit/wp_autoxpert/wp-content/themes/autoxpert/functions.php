<?php
add_action('wp_enqueue_scripts', function () {
    wp_enqueue_style('parent-style', get_template_directory_uri() . '/style.css');
    wp_enqueue_style('autoxpert-theme', get_stylesheet_directory_uri() . '/assets/css/autoxpert.css', [], '1.0.0');
    wp_enqueue_style('autoxpert-bengali-fonts', 'https://fonts.googleapis.com/css2?family=Noto+Sans+Bengali:wght@400;500;600;700&family=Hind+Siliguri:wght@400;500;600;700&family=Baloo+Da+2:wght@400;500;600;700&family=Noto+Serif+Bengali:wght@400;600;700&display=swap', [], null);
    wp_enqueue_script('autoxpert-script', get_stylesheet_directory_uri() . '/assets/js/autoxpert.js', ['jquery'], '1.0.0', true);
});

// HFE Polylang override: always finds the correct header/footer by language
add_filter('hfe_get_settings_type_header', function ($template_id) {
    if (!function_exists('pll_current_language')) {
        return $template_id;
    }
    $lang = pll_current_language('slug');
    // Try to get translated version of the current template
    if (!empty($template_id) && $lang !== pll_default_language('slug')) {
        $translated = pll_get_post($template_id, $lang);
        if ($translated) {
            return $translated;
        }
    }
    // If no template found by HFE, do a direct lookup
    if (empty($template_id)) {
        $all = get_posts([
            'post_type' => 'elementor-hf',
            'post_status' => 'publish',
            'numberposts' => -1,
        ]);
        foreach ($all as $p) {
            if (get_post_meta($p->ID, 'ehf_template_type', true) === 'type_header'
                && pll_get_post_language($p->ID, 'slug') === $lang) {
                return $p->ID;
            }
        }
        // Fallback to default language
        foreach ($all as $p) {
            if (get_post_meta($p->ID, 'ehf_template_type', true) === 'type_header'
                && pll_get_post_language($p->ID, 'slug') === pll_default_language('slug')) {
                return $p->ID;
            }
        }
    }
    return $template_id;
});

add_filter('hfe_get_settings_type_footer', function ($template_id) {
    if (!function_exists('pll_current_language')) {
        return $template_id;
    }
    $lang = pll_current_language('slug');
    if (!empty($template_id) && $lang !== pll_default_language('slug')) {
        $translated = pll_get_post($template_id, $lang);
        if ($translated) {
            return $translated;
        }
    }
    if (empty($template_id)) {
        $all = get_posts([
            'post_type' => 'elementor-hf',
            'post_status' => 'publish',
            'numberposts' => -1,
        ]);
        foreach ($all as $p) {
            if (get_post_meta($p->ID, 'ehf_template_type', true) === 'type_footer'
                && pll_get_post_language($p->ID, 'slug') === $lang) {
                return $p->ID;
            }
        }
        foreach ($all as $p) {
            if (get_post_meta($p->ID, 'ehf_template_type', true) === 'type_footer'
                && pll_get_post_language($p->ID, 'slug') === pll_default_language('slug')) {
                return $p->ID;
            }
        }
    }
    return $template_id;
});

// Register nav menus
add_action('after_setup_theme', function () {
    register_nav_menus([
        'primary'            => __('Primary Menu', 'autoxpert'),
        'top-bar'            => __('Top Bar', 'autoxpert'),
        'footer_quick_links' => __('Footer Quick Links', 'autoxpert'),
        'footer_services'    => __('Footer Services', 'autoxpert'),
    ]);
    add_theme_support('post-thumbnails');
    add_theme_support('title-tag');
});

// Polylang language switcher shortcode: [autoxpert_languages]
add_shortcode('autoxpert_languages', function () {
    if (!function_exists('pll_the_languages')) return '';

    $output = '<div class="ax-language-switcher">';
    $languages = pll_the_languages(['raw' => 1]);
    if (!empty($languages)) {
        $current = pll_current_language();
        foreach ($languages as $lang) {
            $active = $lang['slug'] === $current ? ' active' : '';
            $output .= sprintf(
                '<a href="%s" class="ax-lang-item%s" hreflang="%s"><img src="%s" alt="%s" class="ax-lang-flag"> <span class="ax-lang-name">%s</span></a>',
                esc_url($lang['url']),
                $active,
                esc_attr($lang['locale']),
                esc_url($lang['flag']),
                esc_attr($lang['name']),
                esc_html($lang['name'])
            );
        }
    }
    $output .= '</div>';
    return $output;
});

// Enqueue Bengali fonts in Elementor editor
add_action('elementor/editor/after_enqueue_styles', function () {
    wp_enqueue_style('autoxpert-editor-bengali', 'https://fonts.googleapis.com/css2?family=Noto+Sans+Bengali:wght@400;500;600;700&family=Hind+Siliguri:wght@400;500;600;700&display=swap', [], null);
    wp_add_inline_style('autoxpert-editor-bengali', '
        .elementor-editor-active [lang="bn"] .elementor-widget,
        .elementor-editor-preview [lang="bn"] .elementor-widget {
            font-family: "Noto Sans Bengali", "Hind Siliguri", sans-serif;
        }
    ');
});

// Add language switcher to top-bar menu
add_filter('wp_nav_menu_items', function ($items, $args) {
    if ($args->theme_location === 'top-bar' && function_exists('pll_the_languages')) {
        $switcher = '';
        $languages = pll_the_languages(['raw' => 1]);
        if (!empty($languages)) {
            $current = pll_current_language();
            foreach ($languages as $lang) {
                $active = $lang['slug'] === $current ? ' current-lang' : '';
                $switcher .= sprintf(
                    '<li class="menu-item ax-top-lang%s"><a href="%s" hreflang="%s"><img src="%s" alt="%s" class="ax-lang-flag"> %s</a></li>',
                    $active,
                    esc_url($lang['url']),
                    esc_attr($lang['locale']),
                    esc_url($lang['flag']),
                    esc_attr($lang['name']),
                    esc_html($lang['name'])
                );
            }
        }
        $items .= $switcher;
    }
    return $items;
}, 10, 2);
// Nav menu shortcode for Elementor header/footer
add_shortcode('autoxpert_menu', function ($atts) {
    $atts = shortcode_atts(['menu' => 'primary', 'class' => 'ax-nav-menu', 'location' => ''], $atts);
    $args = [
        'menu_class'      => $atts['class'],
        'container'       => 'nav',
        'container_class' => 'ax-nav-container',
        'echo'            => false,
        'fallback_cb'     => false,
    ];
    if (!empty($atts['location'])) {
        $args['theme_location'] = $atts['location'];
    } else {
        $args['menu'] = $atts['menu'];
    }
    return wp_nav_menu($args);
});
