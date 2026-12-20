<?php
add_action('init', function () {
    register_post_type('team_member', [
        'labels' => [
            'name'               => __('Team', 'autoxpert-core'),
            'singular_name'      => __('Team Member', 'autoxpert-core'),
            'add_new'            => __('Add Member', 'autoxpert-core'),
            'add_new_item'       => __('Add New Member', 'autoxpert-core'),
            'edit_item'          => __('Edit Member', 'autoxpert-core'),
            'view_item'          => __('View Member', 'autoxpert-core'),
            'search_items'       => __('Search Team', 'autoxpert-core'),
            'not_found'          => __('No members found', 'autoxpert-core'),
            'all_items'          => __('All Team', 'autoxpert-core'),
        ],
        'public'       => true,
        'has_archive'  => true,
        'rewrite'      => ['slug' => 'team'],
        'supports'     => ['title', 'editor', 'thumbnail'],
        'menu_icon'    => 'dashicons-groups',
        'show_in_rest' => true,
    ]);
});
