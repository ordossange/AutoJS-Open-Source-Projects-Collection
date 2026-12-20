import gleam/io
import gleeunit
import gleeunit/should
import internal/json_converters/nested_obj_schema
import internal/json_converters/nostr_note_schema

import internal/json_converters/user_schema

pub fn main() {
  gleeunit.main()
}

// gleeunit test functions end in `_test`
pub fn hello_world_test() {
  1
  |> should.equal(1)
}

pub fn decoder_test() {
  let json =
    "
  {
    \"id\": \"12345abcde\",
    \"createdAt\": \"2024-11-11T12:00:00Z\",
    \"karma\": 120,
    \"isAdmin\": true
  }
  "
  user_schema.decode_user_schema_json(json)
  |> should.be_ok
}

pub fn nostr_note_test() {
  let nostr_note =
    "{\"id\":\"ccfac3cb94d5d1190d5129c38e11ba6c02e76352fd884a3dd9357360b74d3cef\",\"sig\":\"db367ac193cf6249351aabbb5d7a0dfd09207520a31c4210b89e6976d5280b2f3f9e82522d573151252bba4f6de979b296848510882347e46e86d8b34ba9e5c4\",\"kind\":1,\"tags\":[],\"pubkey\":\"32e1827635450ebb3c5a7d12c1f8e7b2b514439ac10a67eef3d9fd9c5c68e245\",\"content\":\"turns out building zaps on a monetary network backed by the laws of physics was a good idea\",\"created_at\":1731360905}"

  nostr_note_schema.decode_nostr_note_schema_json(nostr_note)
  |> should.be_ok
}

pub fn nested_obj_test() {
  let nested_json =
    " {
      \"array\": [
        1,
        2,
        3
      ],
      \"items\": {
        \"this\": true,
        \"that\": \"some inside text\",
        \"sub_object\": {
          \"harry\": \"potter\"
        }
      }
    }
  "
  nested_obj_schema.decode_nested_obj_schema_json(nested_json)
  |> should.be_ok
  |> io.debug
}
