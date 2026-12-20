{{ instruction_p_what }}

### {{ instruction_h3_start }}

{{ placeholder_instruction_start_steps }}

### {{ instruction_h3_script }}

{{ instruction_p_script_screen }}

```js
let text = qrcode();
console.log(text);
```

{{ instruction_p_script_file }}

```js
let text = barcode("./barcode.png");
console.log(text);
```

{{ instruction_p_script_detect }}

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

{{ placeholder_instruction_script_notes }}

### {{ instruction_h3_requirements }}

{{ placeholder_instruction_requirements }}

{{ instruction_p_more }}
