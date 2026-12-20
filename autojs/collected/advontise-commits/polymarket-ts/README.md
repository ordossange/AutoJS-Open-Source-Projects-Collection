# Polymarket TypeScript Toolkit

A TypeScript/JavaScript toolkit for interacting with the Polymarket prediction market platform.

## Features

- **Check Balance**: Query wallet balances and deposited funds on Polymarket
- **Place Orders**: Automated order placement with configurable parameters
- **CLOB Client**: Integration with Polymarket's Central Limit Order Book (CLOB)

## Installation

```bash
npm install
```

## Setup

1. Set your environment variables:
```bash
export POLYMARKET_PRIVATE_KEY="your_private_key"
export POLYMARKET_API_KEY="your_api_key"
export POLYMARKET_API_SECRET="your_api_secret"
export POLYMARKET_PASSPHRASE="your_passphrase"
```

2. Or create a `.env` file with these variables.

## Usage

### Check Balance
```bash
node check-balance.js
```

### Check Deposited Balance
```bash
node check-deposited-balance.js
```

### Place Order
```bash
node place-order.js
```

### Auto Place Order (with prompts)
```bash
node place-order-auto.js
```

## Dependencies

- `@polymarket/clob-client`: Official Polymarket CLOB client
- `ethers`: Ethereum wallet and blockchain interactions

## License

ISC

## Disclaimer

This is an unofficial toolkit. Use at your own risk. Always verify transactions before signing.