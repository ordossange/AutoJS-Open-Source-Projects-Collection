<?php
/**
 * Plugin Name: AutoXpert Core
 * Description: Core functionality for AutoXpert Car Servicing website
 * Version: 1.0.0
 * Text Domain: autoxpert-core
 */

defined('ABSPATH') || exit;

define('AUTOXPERT_CORE_VERSION', '1.0.0');
define('AUTOXPERT_CORE_PATH', plugin_dir_path(__FILE__));
define('AUTOXPERT_CORE_URL', plugin_dir_url(__FILE__));

// Load includes
require_once AUTOXPERT_CORE_PATH . 'includes/cpt-services.php';
require_once AUTOXPERT_CORE_PATH . 'includes/cpt-team.php';
require_once AUTOXPERT_CORE_PATH . 'includes/cpt-testimonials.php';
require_once AUTOXPERT_CORE_PATH . 'includes/cpt-faq.php';
require_once AUTOXPERT_CORE_PATH . 'includes/meta-boxes.php';
require_once AUTOXPERT_CORE_PATH . 'includes/elementor-widgets.php';
require_once AUTOXPERT_CORE_PATH . 'includes/ajax-handlers.php';

// Flush rewrite rules on activation
register_activation_hook(__FILE__, function () {
    require_once AUTOXPERT_CORE_PATH . 'includes/cpt-services.php';
    require_once AUTOXPERT_CORE_PATH . 'includes/cpt-team.php';
    require_once AUTOXPERT_CORE_PATH . 'includes/cpt-testimonials.php';
    require_once AUTOXPERT_CORE_PATH . 'includes/cpt-faq.php';
    flush_rewrite_rules();
});
