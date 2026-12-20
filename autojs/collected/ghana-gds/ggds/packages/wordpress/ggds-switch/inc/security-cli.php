<?php
/**
 * WP-CLI: the security check (GGDS > Security), for many websites from a script.
 *
 *   wp ggds-switch security [--format=table|json]   the check; changes nothing
 *   wp ggds-switch security --fix                   make the fixes that are safe, then check again
 *   wp ggds-switch security --undo[=<id>]           undo the latest fix (or the one given, from --format=json's log)
 *   wp ggds-switch security --software              the software record, as CSV
 *
 * @package GGDS_Switch
 */

defined( 'ABSPATH' ) || exit;

WP_CLI::add_command(
	'ggds-switch security',
	static function ( array $args, array $assoc ) {
		if ( isset( $assoc['software'] ) ) {
			WP_CLI::line( rtrim( ggds_security_software_csv() ) );
			return;
		}
		if ( isset( $assoc['undo'] ) ) {
			$result = ggds_security_undo( true === $assoc['undo'] ? '' : (string) $assoc['undo'] );
			if ( is_wp_error( $result ) ) {
				WP_CLI::error( $result->get_error_message() );
			}
			WP_CLI::success( sprintf( 'Undone: %s %s back as before.', ggds_security_summary( $result, 2 ), 1 === count( $result['fixes'] ) ? 'is' : 'are' ) );
			return;
		}
		if ( isset( $assoc['fix'] ) ) {
			$batch = ggds_security_fix();
			if ( is_wp_error( $batch ) ) {
				WP_CLI::log( $batch->get_error_message() );
			} else {
				WP_CLI::success( sprintf( 'Done: %s. Undo with: wp ggds-switch security --undo=%s', ggds_security_summary( $batch ), $batch['id'] ) );
				// The file editor's setting is read when WordPress starts, so the check runs again in a new process.
				WP_CLI::log( 'Run the check again to see the result: wp ggds-switch security' );
				return;
			}
		}
		$items = ggds_security_report();
		if ( 'json' === ( $assoc['format'] ?? '' ) ) {
			WP_CLI::line( (string) wp_json_encode( array( 'counts' => ggds_security_counts( $items ), 'items' => $items, 'log' => ggds_security_log() ), JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE | JSON_UNESCAPED_SLASHES ) );
			return;
		}
		$rows = array_map(
			static fn( $i ) => array(
				'result'     => ggds_security_status_words( $i['status'] ),
				'check'      => $i['title'],
				'found'      => trim( $i['found'] . ( $i['list'] ? ' ' . implode( '; ', $i['list'] ) : '' ) ),
				'to do'      => $i['todo'],
				'Volume III' => $i['clause'],
			),
			$items
		);
		WP_CLI\Utils\format_items( 'table', $rows, array( 'result', 'check', 'found', 'to do', 'Volume III' ) );
		$counts = ggds_security_counts( $items );
		WP_CLI::log( sprintf( '%d to fix, %d to check, %d passed.', $counts['fail'], $counts['warn'], $counts['pass'] ) );
		if ( array_filter( $items, static fn( $i ) => $i['fixable'] ) ) {
			WP_CLI::log( 'Make the fixes that are safe with: wp ggds-switch security --fix' );
		}
	},
	array(
		'shortdesc' => 'Check the website\'s security against Volume III, and make the fixes that are safe.',
		'synopsis'  => array(
			array( 'type' => 'flag', 'name' => 'fix', 'optional' => true, 'description' => 'Make the fixes that are safe (each can be undone). Never deactivates or deletes anything.' ),
			array( 'type' => 'assoc', 'name' => 'undo', 'optional' => true, 'value' => array( 'optional' => true, 'name' => 'id' ), 'description' => 'Undo the latest fix, or the one given.' ),
			array( 'type' => 'flag', 'name' => 'software', 'optional' => true, 'description' => 'Print the software record (core, PHP, database, themes and plugins with versions and updates) as CSV.' ),
			array( 'type' => 'assoc', 'name' => 'format', 'optional' => true, 'default' => 'table', 'options' => array( 'table', 'json' ), 'description' => 'table or json.' ),
		),
	)
);

/** A result in words, for the command line. */
function ggds_security_status_words( string $status ): string {
	return array( 'pass' => 'pass', 'warn' => 'warning', 'fail' => 'FAIL' )[ $status ] ?? $status;
}
