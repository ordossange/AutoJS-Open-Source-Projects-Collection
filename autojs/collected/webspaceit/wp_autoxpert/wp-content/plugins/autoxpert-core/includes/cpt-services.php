<?php
add_action('init', function () {
    register_post_type('service', [
        'labels' => [
            'name'               => __('Services', 'autoxpert-core'),
            'singular_name'      => __('Service', 'autoxpert-core'),
            'add_new'            => __('Add Service', 'autoxpert-core'),
            'add_new_item'       => __('Add New Service', 'autoxpert-core'),
            'edit_item'          => __('Edit Service', 'autoxpert-core'),
            'view_item'          => __('View Service', 'autoxpert-core'),
            'search_items'       => __('Search Services', 'autoxpert-core'),
            'not_found'          => __('No services found', 'autoxpert-core'),
            'all_items'          => __('All Services', 'autoxpert-core'),
        ],
        'public'       => true,
        'has_archive'  => true,
        'rewrite'      => ['slug' => 'services'],
        'supports'     => ['title', 'editor', 'thumbnail', 'excerpt'],
        'menu_icon'    => 'dashicons-admin-tools',
        'show_in_rest' => true,
    ]);

    register_taxonomy('service_category', 'service', [
        'labels' => [
            'name'          => __('Service Categories', 'autoxpert-core'),
            'singular_name' => __('Service Category', 'autoxpert-core'),
            'add_new_item'  => __('Add New Category', 'autoxpert-core'),
        ],
        'rewrite'      => ['slug' => 'service-category'],
        'hierarchical' => true,
        'show_in_rest' => true,
    ]);
});
