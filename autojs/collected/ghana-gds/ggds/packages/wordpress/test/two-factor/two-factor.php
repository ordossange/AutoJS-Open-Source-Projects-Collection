<?php
/**
 * Plugin Name: Two Factor (test stand-in)
 * Description: For scripts/test-wordpress.mjs only. Stands in for the Two Factor plugin from WordPress.org, in the
 *              same folder and with the same way of asking who uses it, so GGDS > Security can be tested without
 *              downloading anything. An administrator "uses it" when they have providers in the same user meta
 *              the real plugin keeps (_two_factor_enabled_providers).
 * Version:     0.0.1
 *
 * @package GGDS_Switch_Tests
 */

defined( 'ABSPATH' ) || exit;

if ( ! class_exists( 'Two_Factor_Core' ) ) {
	/** The part of Two Factor's API that GGDS Switch uses. */
	class Two_Factor_Core {
		/** Whether the person has turned two-step verification on. */
		public static function is_user_using_two_factor( $user = null ): bool {
			$id = $user instanceof WP_User ? $user->ID : (int) $user;
			return (bool) array_filter( (array) get_user_meta( $id, '_two_factor_enabled_providers', true ) );
		}
	}
}
