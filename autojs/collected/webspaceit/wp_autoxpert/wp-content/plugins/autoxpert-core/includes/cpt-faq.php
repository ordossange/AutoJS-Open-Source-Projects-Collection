<?php
add_action('init', function () {
    register_post_type('faq', [
        'labels' => [
            'name'               => __('FAQs', 'autoxpert-core'),
            'singular_name'      => __('FAQ', 'autoxpert-core'),
            'add_new'            => __('Add FAQ', 'autoxpert-core'),
            'add_new_item'       => __('Add New FAQ', 'autoxpert-core'),
            'edit_item'          => __('Edit FAQ', 'autoxpert-core'),
            'view_item'          => __('View FAQ', 'autoxpert-core'),
            'search_items'       => __('Search FAQs', 'autoxpert-core'),
            'not_found'          => __('No FAQs found', 'autoxpert-core'),
            'all_items'          => __('All FAQs', 'autoxpert-core'),
        ],
        'public'       => true,
        'has_archive'  => true,
        'rewrite'      => ['slug' => 'faq'],
        'supports'     => ['title', 'editor'],
        'menu_icon'    => 'dashicons-editor-help',
        'show_in_rest' => true,
    ]);
});
