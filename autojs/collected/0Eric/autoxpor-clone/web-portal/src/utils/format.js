/** Money is stored as integer cents (minor units) on the server. */

export function formatAed(cents) {
  if (cents === null || cents === undefined || Number.isNaN(Number(cents))) return 'AED 0'
  const amount = Number(cents) / 100
  const decimals = Number.isInteger(amount) ? 0 : 2
  return `AED ${amount.toLocaleString('en-US', { minimumFractionDigits: decimals, maximumFractionDigits: decimals })}`
}

export function formatUsdApprox(cents, rate = 3.6725) {
  if (cents === null || cents === undefined || Number.isNaN(Number(cents))) return ''
  const usd = (Number(cents) / 100) / rate
  const decimals = usd >= 1000 ? 0 : 2
  return `≈ $${usd.toLocaleString('en-US', { minimumFractionDigits: decimals, maximumFractionDigits: decimals })}`
}

export function formatNumber(value) {
  if (value === null || value === undefined) return '—'
  return Number(value).toLocaleString('en-US')
}

export function formatMileage(km) {
  if (km === null || km === undefined) return '—'
  return `${Number(km).toLocaleString('en-US')} km`
}

export function wordStatus(status) {
  const map = {
    draft: 'Draft',
    pending_approval: 'Pending Approval',
    published: 'Available',
    reserved: 'Booked',
    sold: 'Sold',
    rejected: 'Rejected'
  }
  return map[status] || status
}
