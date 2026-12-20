// dsh-web-layout-fix — host half (empty shell).
//
// All logic lives in the client half (dsh/client.js): this plugin only
// injects CSS into the web page and marks host DOM nodes with stable data
// attributes. No host services, no HTTP routes.

export const name = 'web-layout-fix'
export const inject = []

export function apply() {
  // Nothing to do on the host side.
}
