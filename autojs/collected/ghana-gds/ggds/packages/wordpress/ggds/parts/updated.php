<?php
/**
 * "Page last reviewed", at the end of every page and post: when it was last saved. People can see how current a
 * page is, and so can the institution's content reviews (Volume III, B3.5 and B3.8). The same date is in the
 * page's head as dcterms.modified (inc/standards.php).
 *
 * @package GGDS
 */

defined( 'ABSPATH' ) || exit;
printf(
	'<p class="ggds-page-meta">%s</p>',
	sprintf(
		/* translators: %s: the date the page was last reviewed, such as 3 March 2026. */
		esc_html__( 'Page last reviewed: %s', 'ggds' ),
		'<time datetime="' . esc_attr( get_the_modified_date( 'Y-m-d' ) ) . '">' . esc_html( get_the_modified_date( 'j F Y' ) ) . '</time>'
	) // phpcs:ignore WordPress.Security.EscapeOutput -- built from escaped parts
);
