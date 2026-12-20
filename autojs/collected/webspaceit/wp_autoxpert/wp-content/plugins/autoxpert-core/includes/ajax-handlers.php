<?php
add_action('wp_ajax_autoxpert_search_services', 'autoxpert_search_services_callback');
add_action('wp_ajax_nopriv_autoxpert_search_services', 'autoxpert_search_services_callback');

function autoxpert_search_services_callback() {
    $keyword = isset($_POST['keyword']) ? sanitize_text_field($_POST['keyword']) : '';
    $category = isset($_POST['category']) ? sanitize_text_field($_POST['category']) : '';

    $args = [
        'post_type'      => 'service',
        'posts_per_page' => 20,
        'post_status'    => 'publish',
        's'              => $keyword,
    ];

    if (!empty($category)) {
        $args['tax_query'] = [
            [
                'taxonomy' => 'service_category',
                'field'    => 'slug',
                'terms'    => $category,
            ],
        ];
    }

    $query = new WP_Query($args);

    if ($query->have_posts()) {
        ob_start();
        while ($query->have_posts()) {
            $query->the_post();
            $price = get_post_meta(get_the_ID(), '_service_price', true);
            $duration = get_post_meta(get_the_ID(), '_service_duration', true);
            $icon = get_post_meta(get_the_ID(), '_service_icon', true);
            $cats = wp_get_post_terms(get_the_ID(), 'service_category', ['fields' => 'names']);
?>
            <div class="ax-search-result-item">
                <?php if ($icon): ?>
                    <div class="ax-search-result-icon"><i class="<?php echo esc_attr($icon); ?>"></i></div>
                <?php endif; ?>
                <div class="ax-search-result-info">
                    <h4 class="ax-search-result-title"><?php the_title(); ?></h4>
                    <?php if (!empty($cats)): ?>
                        <span class="ax-search-result-cat"><?php echo implode(', ', $cats); ?></span>
                    <?php endif; ?>
                </div>
                <div class="ax-search-result-meta">
                    <?php if ($price): ?>
                        <span class="ax-search-result-price"><?php echo esc_html($price); ?></span>
                    <?php endif; ?>
                    <?php if ($duration): ?>
                        <span class="ax-search-result-duration"><?php echo esc_html($duration); ?></span>
                    <?php endif; ?>
                </div>
            </div>
<?php
        }
        wp_reset_postdata();
        $html = ob_get_clean();
        wp_send_json_success(['html' => $html, 'count' => $query->found_posts]);
    } else {
        wp_send_json_error(['message' => __('No services found matching your criteria.', 'autoxpert-core')]);
    }
}
