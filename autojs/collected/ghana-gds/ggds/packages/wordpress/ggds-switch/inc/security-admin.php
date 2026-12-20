<?php
/**
 * GGDS > Security: the check (inc/security.php), each item pass, warning or fail with what to do and its Volume III
 * clause; one button for the fixes that are safe, with undo; and the software record, as a spreadsheet.
 *
 * @package GGDS_Switch
 */

defined( 'ABSPATH' ) || exit;

/** A message for the next screen: [ type, text, batch (for its undo button) ]. */
function ggds_security_flash( array $message ): void {
	set_transient( 'ggds_security_flash_' . get_current_user_id(), $message, 120 );
}

add_action(
	'admin_post_ggds_security',
	static function () {
		if ( ! current_user_can( GGDS_SECURITY_CAP ) ) {
			wp_die( 'You need to be allowed to manage the website\'s options to change its security settings.' );
		}
		check_admin_referer( 'ggds_security' );
		$do = sanitize_key( wp_unslash( $_POST['do'] ?? '' ) );
		if ( 'undo' === $do ) {
			$result = ggds_security_undo( sanitize_text_field( wp_unslash( $_POST['batch'] ?? '' ) ) );
			ggds_security_flash(
				is_wp_error( $result )
					? array( 'type' => 'error', 'text' => $result->get_error_message() )
					: array( 'type' => 'success', 'text' => 'Undone: ' . ggds_security_summary( $result, 2 ) . ( 1 === count( $result['fixes'] ) ? ' is' : ' are' ) . ' back as before.' )
			);
		} elseif ( 'fix' === $do ) {
			$batch = ggds_security_fix();
			ggds_security_flash(
				is_wp_error( $batch )
					? array( 'type' => 'info', 'text' => $batch->get_error_message() )
					: array( 'type' => 'success', 'text' => 'Done: ' . ggds_security_summary( $batch ) . '.', 'batch' => $batch['id'] )
			);
		}
		wp_safe_redirect( ggds_switch_url( 'ggds-security' ) );
		exit;
	}
);

// The software record, as a CSV file for a spreadsheet.
add_action(
	'admin_post_ggds_security_software',
	static function () {
		if ( ! current_user_can( GGDS_SECURITY_CAP ) ) {
			wp_die( 'You need to be allowed to manage the website\'s options to export its software record.' );
		}
		check_admin_referer( 'ggds_security_software' );
		$host = sanitize_file_name( (string) wp_parse_url( home_url(), PHP_URL_HOST ) );
		nocache_headers();
		header( 'Content-Type: text/csv; charset=utf-8' );
		header( 'Content-Disposition: attachment; filename="software-record-' . $host . '-' . wp_date( 'Y-m-d' ) . '.csv"' );
		echo ggds_security_software_csv(); // phpcs:ignore WordPress.Security.EscapeOutput -- a CSV file, not a page
		exit;
	}
);

/** An undo button for a change. */
function ggds_security_undo_button( string $batch, string $label = 'Undo' ): string {
	return '<form method="post" action="' . esc_url( admin_url( 'admin-post.php' ) ) . '" class="ggds-tidy__inline">'
		. '<input type="hidden" name="action" value="ggds_security"><input type="hidden" name="do" value="undo">'
		. '<input type="hidden" name="batch" value="' . esc_attr( $batch ) . '">'
		. wp_nonce_field( 'ggds_security', '_wpnonce', true, false )
		. '<button type="submit" class="button">' . esc_html( $label ) . '</button></form>';
}

/** A result in words: Pass, Warning, Fail. */
function ggds_security_status_label( string $status ): string {
	return array( 'pass' => 'Pass', 'warn' => 'Warning', 'fail' => 'Fail' )[ $status ] ?? $status;
}

/** The screen. */
function ggds_security_screen(): void {
	if ( ! current_user_can( GGDS_SECURITY_CAP ) ) {
		wp_die( 'You need to be allowed to manage the website\'s options to see its security check.' );
	}
	$flash = get_transient( 'ggds_security_flash_' . get_current_user_id() );
	delete_transient( 'ggds_security_flash_' . get_current_user_id() );
	$items   = ggds_security_report();
	$counts  = ggds_security_counts( $items );
	$fixable = array_intersect_key( ggds_security_fixes(), array_flip( array_column( array_filter( $items, static fn( $i ) => $i['fixable'] ), 'id' ) ) );

	echo '<div class="wrap ggds-security">';
	echo '<h1>Security</h1>';
	echo '<p class="ggds-tidy__lead">A check of this website against the Implementation Standards for government websites (Volume III): how it is set up, who can get into it, and what needs updating. The check changes nothing. Do it every quarter, as part of your security review (F3.3), and after any big change.</p>';

	if ( is_array( $flash ) ) {
		$type = in_array( $flash['type'] ?? '', array( 'success', 'warning', 'error', 'info' ), true ) ? $flash['type'] : 'info';
		echo '<div class="notice notice-' . esc_attr( $type ) . ' ggds-security__flash" role="status"><p>' . esc_html( (string) $flash['text'] );
		if ( ! empty( $flash['batch'] ) ) {
			echo ' ' . ggds_security_undo_button( (string) $flash['batch'] ); // phpcs:ignore WordPress.Security.EscapeOutput -- built from escaped parts
		}
		echo '</p></div>';
	}

	echo '<p class="ggds-tidy__summary ggds-security__summary">' . esc_html( sprintf( '%d to fix, %d to check, %d passed.', $counts['fail'], $counts['warn'], $counts['pass'] ) ) . '</p>';

	echo '<table class="widefat striped ggds-security__table"><caption class="screen-reader-text">Security check</caption>';
	echo '<thead><tr><th scope="col" class="ggds-security__result">Result</th><th scope="col">What we checked</th><th scope="col">What we found</th><th scope="col">What to do</th><th scope="col" class="ggds-security__clause">Volume III</th></tr></thead><tbody>';
	foreach ( $items as $item ) {
		echo '<tr class="ggds-security__row ggds-security__row--' . esc_attr( $item['status'] ) . '" data-id="' . esc_attr( $item['id'] ) . '">';
		echo '<td class="ggds-security__result"><span class="ggds-security__status ggds-security__status--' . esc_attr( $item['status'] ) . '">' . esc_html( ggds_security_status_label( $item['status'] ) ) . '</span></td>';
		echo '<th scope="row">' . esc_html( $item['title'] ) . '</th>';
		echo '<td>' . esc_html( $item['found'] );
		if ( $item['list'] ) {
			echo '<ul class="ggds-tidy__list ggds-security__list">';
			foreach ( $item['list'] as $line ) {
				echo '<li>' . esc_html( $line ) . '</li>';
			}
			echo '</ul>';
		}
		echo '</td>';
		echo '<td>' . esc_html( '' !== $item['todo'] ? $item['todo'] : 'Nothing.' ) . '</td>';
		echo '<td class="ggds-security__clause">' . esc_html( $item['clause'] ) . '</td>';
		echo '</tr>';
	}
	echo '</tbody></table>';

	echo '<h2>Fix what can be fixed safely</h2>';
	if ( $fixable ) {
		echo '<p>These changes are safe for any website, and each one can be undone:</p><ul class="ul-disc">';
		foreach ( $fixable as [ $words ] ) {
			echo '<li>' . esc_html( $words ) . '</li>';
		}
		echo '</ul>';
		echo '<form method="post" action="' . esc_url( admin_url( 'admin-post.php' ) ) . '">';
		echo '<input type="hidden" name="action" value="ggds_security"><input type="hidden" name="do" value="fix">';
		wp_nonce_field( 'ggds_security' );
		echo '<p><button type="submit" class="button button-primary">Fix what can be fixed safely</button></p></form>';
	} else {
		echo '<p>Nothing left that GGDS Switch can fix safely.</p>';
	}
	echo '<p class="description">GGDS Switch never deactivates or deletes plugins, themes or accounts. Those are listed above for a person to act on.</p>';

	$log = ggds_security_log();
	if ( $log ) {
		echo '<h2>Recent changes</h2>';
		echo '<table class="widefat striped ggds-security__recent"><caption class="screen-reader-text">Recent changes</caption><thead><tr><th scope="col">When</th><th scope="col">Who</th><th scope="col">What changed</th><th scope="col"><span class="screen-reader-text">Undo</span></th></tr></thead><tbody>';
		foreach ( array_slice( $log, 0, 10 ) as $batch ) {
			echo '<tr><td>' . esc_html( sprintf( '%s ago', human_time_diff( (int) $batch['when'] ) ) ) . '</td><td>' . esc_html( (string) $batch['who'] ) . '</td><td>' . esc_html( ucfirst( ggds_security_summary( $batch ) ) ) . '</td><td>';
			if ( $batch['undone'] ) {
				echo esc_html( sprintf( 'Undone by %s, %s ago', $batch['undone']['who'], human_time_diff( (int) $batch['undone']['when'] ) ) );
			} else {
				echo ggds_security_undo_button( (string) $batch['id'] ); // phpcs:ignore WordPress.Security.EscapeOutput -- built from escaped parts
			}
			echo '</td></tr>';
		}
		echo '</tbody></table>';
	}

	echo '<h2>Software record</h2>';
	echo '<p>A spreadsheet of WordPress, PHP, the database, and every theme and plugin, with its version, whether it is in use, and any update waiting. Keep it with your security review as the record of the website\'s software (B2.1).</p>';
	echo '<p><a class="button" href="' . esc_url( wp_nonce_url( admin_url( 'admin-post.php?action=ggds_security_software' ), 'ggds_security_software' ) ) . '">Export software record</a></p>';
	echo '</div>';
}
