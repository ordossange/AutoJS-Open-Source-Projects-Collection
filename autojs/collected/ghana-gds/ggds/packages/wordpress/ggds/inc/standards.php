<?php
/**
 * What the Implementation Standards for government websites (Volume III, 2026) ask of every page, that the theme
 * can do itself:
 *
 * - B3.5 and B3.8, content currency: each page and post says when it was last reviewed (parts/updated.php), and
 *   its head carries the same date as dcterms.modified, for search engines and the institution's own checks.
 * - B2.5, search with filtered results: the search page can be narrowed to pages, news or any other public type
 *   of content, with plain checkboxes that work without JavaScript (searchform.php).
 *
 * @package GGDS
 */

defined( 'ABSPATH' ) || exit;

// The date a page or post was last saved, in its head.
add_action(
	'wp_head',
	static function () {
		if ( ! is_singular() ) {
			return;
		}
		$modified = get_post_modified_time( 'Y-m-d', false, get_queried_object_id() );
		if ( $modified ) {
			echo '<meta name="dcterms.modified" content="' . esc_attr( (string) $modified ) . '">' . "\n";
		}
	},
	2
);

/**
 * The types of content people can narrow a search to: slug => name. Pages, news (posts), then any public type a
 * plugin adds that is in search results. Only these can be asked for.
 */
function ggds_search_types(): array {
	$news  = (int) get_option( 'page_for_posts' );
	$types = array(
		'page' => __( 'Pages', 'ggds' ),
		'post' => $news ? get_the_title( $news ) : __( 'News', 'ggds' ),
	);
	foreach ( get_post_types( array( 'public' => true, 'exclude_from_search' => false, '_builtin' => false ), 'objects' ) as $type ) {
		$types[ $type->name ] = $type->labels->name;
	}
	return $types;
}

/** The types asked for in the address (?post_type[]=page&post_type[]=post), kept to those in ggds_search_types(). */
function ggds_search_chosen(): array {
	// phpcs:ignore WordPress.Security.NonceVerification.Recommended -- a public search, which changes nothing
	$asked = wp_unslash( $_GET['post_type'] ?? array() );
	$asked = array_map( 'sanitize_key', array_filter( (array) $asked, 'is_string' ) );
	return array_values( array_intersect( array_keys( ggds_search_types() ), $asked ) );
}

// Search results: only the types chosen. With none chosen (or only types that may not be searched), every type
// WordPress searches, as before. WordPress itself would drop pages from ?post_type[], so it is set here.
add_action(
	'pre_get_posts',
	static function ( WP_Query $query ) {
		if ( is_admin() || ! $query->is_main_query() || ! $query->is_search() ) {
			return;
		}
		$chosen = ggds_search_chosen();
		$query->set( 'post_type', $chosen ? $chosen : 'any' );
	}
);
