<?php
/**
 * Plugin Name: GGDS test types
 * Description: For scripts/test-wordpress.mjs only. A public type of content, "Services", as many government
 *              websites have from a plugin, so the GGDS theme's search filters can be tested with one.
 * Version:     0.0.1
 *
 * @package GGDS_Switch_Tests
 */

defined( 'ABSPATH' ) || exit;

add_action(
	'init',
	static function () {
		register_post_type(
			'service',
			array(
				'labels'      => array( 'name' => 'Services', 'singular_name' => 'Service' ),
				'public'      => true,
				'has_archive' => false,
				'rewrite'     => array( 'slug' => 'service' ),
			)
		);
	}
);
