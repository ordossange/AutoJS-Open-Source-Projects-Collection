import internal/auto_json

/// the default dir to store json schemas
pub const default_root_schema_dir = "json_schemas/"

/// the default dir to place the generators encoders/decoders
pub const default_converters_dir = "src/internal/json_converters"

pub fn main() {
  auto_json.generate_and_save_all_converters(
    default_root_schema_dir,
    default_converters_dir,
  )
}
