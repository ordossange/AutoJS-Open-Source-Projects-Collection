# auto_json

[![Package Version](https://img.shields.io/hexpm/v/auto_json)](https://hex.pm/packages/auto_json)
[![Hex Docs](https://img.shields.io/badge/hex-docs-ffaff3)](https://hexdocs.pm/auto_json/)

Further documentation can be found at <https://hexdocs.pm/auto_json>.

## How to use it

Add it to the your project as a dev dependency like so:

```sh
gleam add auto_json@1 --dev
```

To run it, do:

```gleam
gleam run -m auto_json/generate
```

Once you run it, you can find the generated encoders/decoders in the following directory:
`src/internal/json_converters`

NOTE: 
Please make sure you have all of your schema files in the `json_schemas` directory at the root of your gleam project
