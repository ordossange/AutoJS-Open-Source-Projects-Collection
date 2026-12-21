{{ instruction_p_what }}

### {{ instruction_h3_start }}

{{ placeholder_instruction_start_steps }}

### {{ instruction_h3_features }}

{{ placeholder_instruction_features }}

### {{ instruction_h3_script }}

{{ instruction_p_script }}

```js
xlsx.write('./report.xlsx', [
    ['Item', 'Qty', 'Price', 'Total'],
    ['Pen', 3, 1.5, { f: 'B2*C2' }],
    ['Book', 2, 12, { f: 'B3*C3' }],
], { header: true, columnWidths: 'auto', freeze: { rows: 1 } });
let items = xlsx.read('./report.xlsx', { header: true });
toastLog(items[1].Item + ': ' + items[1].Total);
```

{{ instruction_p_script_view }}

```js
let session = xlsx.view('./report.xlsx', { selectable: true });
session.on('select', (e) => {
    toastLog(e.values.join(', '));
    session.close({ finish: true });
});
```

{{ placeholder_instruction_script_notes }}

### {{ instruction_h3_requirements }}

{{ placeholder_instruction_requirements }}

### {{ instruction_h3_faq }}

{{ placeholder_instruction_faq }}

{{ instruction_p_more }}
