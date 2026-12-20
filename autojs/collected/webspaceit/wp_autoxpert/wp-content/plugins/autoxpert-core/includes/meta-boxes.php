<?php
// Service meta boxes
add_action('add_meta_boxes', function () {
    add_meta_box('service_details', __('Service Details', 'autoxpert-core'), function ($post) {
        wp_nonce_field('service_details_save', 'service_details_nonce');
        $price = get_post_meta($post->ID, '_service_price', true);
        $duration = get_post_meta($post->ID, '_service_duration', true);
        $icon = get_post_meta($post->ID, '_service_icon', true);
?>
        <p>
            <label><?php _e('Price', 'autoxpert-core'); ?></label><br>
            <input type="text" name="service_price" value="<?php echo esc_attr($price); ?>" style="width:100%">
        </p>
        <p>
            <label><?php _e('Duration (e.g. 2 hours)', 'autoxpert-core'); ?></label><br>
            <input type="text" name="service_duration" value="<?php echo esc_attr($duration); ?>" style="width:100%">
        </p>
        <p>
            <label><?php _e('Icon class (FontAwesome)', 'autoxpert-core'); ?></label><br>
            <input type="text" name="service_icon" value="<?php echo esc_attr($icon); ?>" style="width:100%">
        </p>
<?php
    }, 'service', 'side');
});

add_action('save_post_service', function ($post_id) {
    if (!isset($_POST['service_details_nonce']) || !wp_verify_nonce($_POST['service_details_nonce'], 'service_details_save')) return;
    if (defined('DOING_AUTOSAVE') && DOING_AUTOSAVE) return;
    if (!current_user_can('edit_post', $post_id)) return;

    if (isset($_POST['service_price'])) update_post_meta($post_id, '_service_price', sanitize_text_field($_POST['service_price']));
    if (isset($_POST['service_duration'])) update_post_meta($post_id, '_service_duration', sanitize_text_field($_POST['service_duration']));
    if (isset($_POST['service_icon'])) update_post_meta($post_id, '_service_icon', sanitize_text_field($_POST['service_icon']));
});

// Team member meta boxes
add_action('add_meta_boxes', function () {
    add_meta_box('team_details', __('Member Details', 'autoxpert-core'), function ($post) {
        wp_nonce_field('team_details_save', 'team_details_nonce');
        $position = get_post_meta($post->ID, '_team_position', true);
        $social_fb = get_post_meta($post->ID, '_team_social_fb', true);
        $social_tw = get_post_meta($post->ID, '_team_social_tw', true);
        $social_li = get_post_meta($post->ID, '_team_social_li', true);
        $social_ig = get_post_meta($post->ID, '_team_social_ig', true);
?>
        <p>
            <label><?php _e('Position', 'autoxpert-core'); ?></label><br>
            <input type="text" name="team_position" value="<?php echo esc_attr($position); ?>" style="width:100%">
        </p>
        <p>
            <label><?php _e('Facebook URL', 'autoxpert-core'); ?></label><br>
            <input type="url" name="team_social_fb" value="<?php echo esc_attr($social_fb); ?>" style="width:100%">
        </p>
        <p>
            <label><?php _e('Twitter URL', 'autoxpert-core'); ?></label><br>
            <input type="url" name="team_social_tw" value="<?php echo esc_attr($social_tw); ?>" style="width:100%">
        </p>
        <p>
            <label><?php _e('LinkedIn URL', 'autoxpert-core'); ?></label><br>
            <input type="url" name="team_social_li" value="<?php echo esc_attr($social_li); ?>" style="width:100%">
        </p>
        <p>
            <label><?php _e('Instagram URL', 'autoxpert-core'); ?></label><br>
            <input type="url" name="team_social_ig" value="<?php echo esc_attr($social_ig); ?>" style="width:100%">
        </p>
<?php
    }, 'team_member', 'side');
});

add_action('save_post_team_member', function ($post_id) {
    if (!isset($_POST['team_details_nonce']) || !wp_verify_nonce($_POST['team_details_nonce'], 'team_details_save')) return;
    if (defined('DOING_AUTOSAVE') && DOING_AUTOSAVE) return;
    if (!current_user_can('edit_post', $post_id)) return;

    if (isset($_POST['team_position'])) update_post_meta($post_id, '_team_position', sanitize_text_field($_POST['team_position']));
    if (isset($_POST['team_social_fb'])) update_post_meta($post_id, '_team_social_fb', esc_url_raw($_POST['team_social_fb']));
    if (isset($_POST['team_social_tw'])) update_post_meta($post_id, '_team_social_tw', esc_url_raw($_POST['team_social_tw']));
    if (isset($_POST['team_social_li'])) update_post_meta($post_id, '_team_social_li', esc_url_raw($_POST['team_social_li']));
    if (isset($_POST['team_social_ig'])) update_post_meta($post_id, '_team_social_ig', esc_url_raw($_POST['team_social_ig']));
});

// Testimonial meta boxes
add_action('add_meta_boxes', function () {
    add_meta_box('testimonial_details', __('Testimonial Details', 'autoxpert-core'), function ($post) {
        wp_nonce_field('testimonial_details_save', 'testimonial_details_nonce');
        $rating = get_post_meta($post->ID, '_testimonial_rating', true);
        $customer_info = get_post_meta($post->ID, '_testimonial_customer_info', true);
?>
        <p>
            <label><?php _e('Rating (1-5)', 'autoxpert-core'); ?></label><br>
            <select name="testimonial_rating" style="width:100%">
                <?php for ($i = 1; $i <= 5; $i++): ?>
                    <option value="<?php echo $i; ?>" <?php selected($rating, $i); ?>><?php echo $i; ?> Star<?php echo $i > 1 ? 's' : ''; ?></option>
                <?php endfor; ?>
            </select>
        </p>
        <p>
            <label><?php _e('Customer Info (e.g. Car model)', 'autoxpert-core'); ?></label><br>
            <input type="text" name="testimonial_customer_info" value="<?php echo esc_attr($customer_info); ?>" style="width:100%">
        </p>
<?php
    }, 'testimonial', 'side');
});

add_action('save_post_testimonial', function ($post_id) {
    if (!isset($_POST['testimonial_details_nonce']) || !wp_verify_nonce($_POST['testimonial_details_nonce'], 'testimonial_details_save')) return;
    if (defined('DOING_AUTOSAVE') && DOING_AUTOSAVE) return;
    if (!current_user_can('edit_post', $post_id)) return;

    if (isset($_POST['testimonial_rating'])) update_post_meta($post_id, '_testimonial_rating', absint($_POST['testimonial_rating']));
    if (isset($_POST['testimonial_customer_info'])) update_post_meta($post_id, '_testimonial_customer_info', sanitize_text_field($_POST['testimonial_customer_info']));
});
