import filepath
import gleam/json
import gleam/list
import gleam/result
import gleam/string
import json_typedef as jtd
import justin
import simplifile

/// looks through the given dir for all json schema files, then creates the gleam source code
/// files that contain their encoders/decoders
pub fn generate_and_save_all_converters(
  root_schema_dir: String,
  converters_dir: String,
) {
  // get all the json schema files
  let files =
    get_all_file_paths_recursive(root_schema_dir)
    |> list.filter(string.ends_with(_, ".json"))

  list.map(files, fn(file_path) {
    let assert Ok(gleam_code) = get_encoders_and_decoders_for_file(file_path)
    let assert Ok(_) =
      save_code_to_file(
        converters_dir,
        gleam_code,
        object_name_from_file(file_path),
      )
  })
}

fn object_name_from_file(file_path: String) {
  file_path
  |> filepath.base_name
  |> filepath.strip_extension
}

fn get_all_file_paths_recursive(root_dir: String) -> List(String) {
  let assert Ok(file_names) = simplifile.read_directory(root_dir)
  let file_names = list.map(file_names, fn(x) { filepath.join(root_dir, x) })
  let #(directories, files_list) =
    list.partition(file_names, fn(x) {
      let assert Ok(is_dir) = simplifile.is_directory(x)
      is_dir
    })
  list.fold(directories, files_list, fn(acc, directory) {
    list.append(get_all_file_paths_recursive(directory), acc)
  })
}

/// reads the given file and returns the gleam code used to encode
/// or decode it!
fn get_encoders_and_decoders_for_file(file_path: String) {
  use schema <- result.try(
    simplifile.read(file_path) |> result.map_error(string.inspect),
  )
  let object_name =
    file_path
    |> filepath.base_name
    |> filepath.strip_extension
  string_to_encoder_and_decoder(schema, object_name)
  |> Ok
}

fn save_code_to_file(
  destination_dir: String,
  gleam_code: String,
  object_name: String,
) {
  use _ <- result.try(simplifile.create_directory_all(destination_dir))
  use _ <- result.try(simplifile.write(
    to: destination_dir <> "/" <> object_name <> ".gleam",
    contents: gleam_code,
  ))
  Ok(Nil)
}

fn string_to_encoder_and_decoder(schema_string: String, root_name: String) {
  let assert Ok(schema) = schema_string |> json.decode(jtd.decoder)
  let assert Ok(converter_code) = to_encoder_and_decoder(schema, root_name)
  converter_code
}

fn to_encoder_and_decoder(schema: jtd.RootSchema, root_name: String) {
  jtd.codegen()
  |> jtd.generate_decoders(True)
  |> jtd.generate_encoders(True)
  |> jtd.root_name(root_name)
  |> jtd.generate(schema)
  |> result.map(string.append(_, "\n" <> generate_json_decoder_fn(root_name)))
}

fn generate_json_decoder_fn(object_name: String) -> String {
  "
    pub fn decode_" <> justin.snake_case(object_name) <> "_json(
      data: String,
    ) -> Result(" <> justin.pascal_case(object_name) <> ", json.DecodeError) {
      json.decode(data, decode.from(" <> justin.snake_case(object_name) <> "_decoder(), _))
    }
    "
}
