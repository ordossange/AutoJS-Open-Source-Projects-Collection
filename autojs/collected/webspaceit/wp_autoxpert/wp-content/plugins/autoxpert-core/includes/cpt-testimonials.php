<?php
add_action('init', function () {
    register_post_type('testimonial', [
        'labels' => [
            'name'               => __('Testimonials', 'autoxpert-core'),
            'singular_name'      => __('Testimonial', 'autoxpert-core'),
            'add_new'            => __('Add Testimonial', 'autoxpert-core'),
            'add_new_item'       => __('Add New Testimonial', 'autoxpert-core'),
            'edit_item'          => __('Edit Testimonial', 'autoxpert-core'),
            'view_item'          => __('View Testimonial', 'autoxpert-core'),
            'search_items'       => __('Search Testimonials', 'autoxpert-core'),
            'not_found'          => __('No testimonials found', 'autoxpert-core'),
            'all_items'          => __('All Testimonials', 'autoxpert-core'),
        ],
        'public'       => true,
        'has_archive'  => true,
        'rewrite'      => ['slug' => 'testimonials'],
        'supports'     => ['title', 'editor', 'thumbnail'],
        'menu_icon'    => 'dashicons-format-quote',
        'show_in_rest' => true,
    ]);
});
