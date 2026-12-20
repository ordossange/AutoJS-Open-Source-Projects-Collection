
/* =========================================
   1. BUSINESS PAGES AND FORM CONFIGURATION
   ========================================= */

// Each page describes its fields.
// The same form builder can serve all books.

const pages = {

  overview: [
    'Overview'
  ],

  customers: [
    'Customers',
    'customers',
    [
      ['name', 'Customer name'],
      ['kind', 'Customer type', ['INDIVIDUAL', 'ORGANIZATION']],
      ['phone', 'Phone']
    ]
  ],

  tires: [
    'Tire imports',
    'imports',
    [
      ['name', 'Tire brand and size'],
      ['condition', 'Condition', ['NEW', 'USED']],
      ['country', 'Origin', ['Italy', 'Germany', 'Japan', 'Kenya', 'China']],
      ['quantity', 'Quantity', 'number'],
      ['unit_cost', 'Unit cost (UGX)', 'number'],
      ['resale_price', 'Resale price (UGX)', 'number']
    ]
  ],

  parts: [
    'Spare-part imports',
    'imports',
    [
      ['name', 'Part name'],
      ['condition', 'Condition', ['NEW', 'USED']],
      ['country', 'Origin', ['Italy', 'Germany', 'Japan', 'Kenya', 'China']],
      ['quantity', 'Quantity', 'number'],
      ['unit_cost', 'Unit cost (UGX)', 'number'],
      ['resale_price', 'Resale price (UGX)', 'number']
    ]
  ],

  sales: [
    'Sales',
    'sales',
    [
      ['customer_id', 'Customer', 'customers'],
      ['import_id', 'Product batch', 'imports'],
      ['quantity', 'Quantity', 'number'],
      ['arrangement', 'Payment arrangement', ['CASH', 'DEFERRED']],
      ['paid', 'Initial payment (UGX)', 'number'],
      ['due_on', 'Deferred due date', 'date']
    ]
  ],

  balances: [
    'Outstanding balances',
    'payments',
    [
      ['sale_id', 'Unpaid sale', 'balances'],
      ['amount', 'Payment (UGX)', 'number']
    ]
  ],

  payments: [
    'Payment history'
  ],

  clinic: [
    'Tire clinic',
    'clinic',
    [
      ['customer_id', 'Customer', 'customers'],
      ['vehicle', 'Vehicle registration'],
      ['service', 'Service description'],
      ['charge', 'Charge (UGX)', 'number']
    ]
  ]

};


/* =========================================
   2. HELPER VARIABLES
   ========================================= */

// Short way to find an HTML element.

const $ = id => document.getElementById(id);

let current = 'overview';
let generation = 0;


/* =========================================
   3. COMMUNICATION WITH THE JAVA BACKEND
   ========================================= */

async function api(book, data) {

  // Fetch sends an HTTP request to Java.
  // JSON carries the field values.

  const response = await fetch(
      '/api/' + book,
      data
          ? {
            method: 'POST',
            headers: {
              'Content-Type': 'application/json'
            },
            body: JSON.stringify(data)
          }
          : {}
  );

  const result = await response.json();

  if (!response.ok) {
    throw new Error(result.message || 'Request failed');
  }

  return result;

}


/* =========================================
   4. SUCCESS AND ERROR MESSAGES
   ========================================= */

function status(message, error = false) {

  $('status').textContent = message;

  $('status').className = error ? 'error' : '';

}


/* =========================================
   5. DISPLAY BUSINESS RECORDS IN TABLES
   ========================================= */

function table(rows) {

  const target = $('records');

  target.replaceChildren();

  // Display a message when there are no records.

  if (!rows.length) {

    const row = target.insertRow();

    row.insertCell().textContent = 'No records yet.';

    return;

  }

  // Get the column names from the first record.

  const keys = Object.keys(rows[0]);

  const head = target.createTHead().insertRow();

  // Create the table headings.

  keys.forEach(k => {

    const th = document.createElement('th');

    th.textContent = k.replaceAll('_', ' ');

    head.append(th);

  });

  // Create the table body.

  const body = target.createTBody();

  rows.forEach(r => {

    const tr = body.insertRow();

    keys.forEach(k => {

      tr.insertCell().textContent = r[k] ?? '—';

    });

  });

  // textContent displays data as text,
  // not executable HTML.

}


/* =========================================
   6. CREATE FORM INPUT FIELDS
   ========================================= */

async function field(spec) {

  const [key, label, type] = spec;

  const wrapper = document.createElement('label');

  wrapper.textContent = label;

  let input;

  // Create dropdown lists.

  if (
      Array.isArray(type) ||
      ['customers', 'imports', 'balances'].includes(type)
  ) {

    input = document.createElement('select');

    const empty = new Option('Choose…', '');

    input.add(empty);

    const options = Array.isArray(type)

        ? type.map(v => [v, v])

        : (await api(type)).map(r => [

          r.id,

          `${r.id} · ${r.name || r.customer || ''}${
              type === 'imports'
                  ? ' · stock ' + r.stock
                  : type === 'balances'
                      ? ' · due ' + r.balance
                      : ''
          }`

        ]);

    options.forEach(([v, t]) => {

      input.add(new Option(t, v));

    });

  } else {

    // Create normal input fields.

    input = document.createElement('input');

    input.type = type || 'text';

    if (type === 'number') {

      input.min = key === 'paid' ? 0 : 1;

      input.step = 1;

    }

    if (key === 'paid') {

      input.value = '0';

    }

  }

  input.name = key;

  input.required = !['due_on', 'paid'].includes(key);

  wrapper.append(input);

  return wrapper;

}


/* =========================================
   7. LOAD APPLICATION PAGES
   ========================================= */

async function load(page) {

  // Display the hero section only on the overview.

  $('hero').hidden = page !== 'overview';

  current = page;

  const ticket = ++generation;

  const config = pages[page];

  // Update page headings.

  $('title').textContent = config[0];

  $('bookTitle').textContent = config[0] + ' records';

  // Clear previous page content.

  $('entry').hidden = true;

  $('metrics').replaceChildren();

  $('records').replaceChildren();

  $('form').replaceChildren();

  status('Loading…');

  // Highlight the selected navigation button.

  [...$('nav').children].forEach(b => {

    b.classList.toggle(
        'active',
        b.dataset.page === page
    );

  });

  try {

    /* ---------------------------------
       7.1. LOAD THE DASHBOARD
       --------------------------------- */

    if (page === 'overview') {

      const [
        customers,
        imports,
        sales,
        balances,
        clinic
      ] = await Promise.all(

          [
            'customers',
            'imports',
            'sales',
            'balances',
            'clinic'
          ].map(k => api(k))

      );

      if (ticket !== generation) {
        return;
      }

      // Calculate dashboard statistics.

      const values = [

        [
          'Customers',
          customers.length
        ],

        [
          'Items in stock',
          imports.reduce(
              (s, r) => s + Number(r.stock),
              0
          )
        ],

        [
          'Sales records',
          sales.length
        ],

        [
          'Outstanding UGX',
          balances.reduce(
              (s, r) => s + BigInt(r.balance),
              0n
          ).toLocaleString()
        ],

        [
          'Clinic jobs',
          clinic.length
        ]

      ];

      // Create dashboard metric cards.

      values.forEach(([label, value]) => {

        const div = document.createElement('div');

        div.className = 'metric';

        const small = document.createElement('small');

        small.textContent = label;

        const strong = document.createElement('strong');

        strong.textContent = value;

        div.append(small, strong);

        $('metrics').append(div);

      });

      $('bookTitle').textContent = 'Recent sales';

      table(sales.slice(0, 10));

    } else {

      /* -----------------------------
         7.2. LOAD BUSINESS RECORDS
         ----------------------------- */

      const rows = await api(page);

      const fields = await Promise.all(
          (config[2] || []).map(field)
      );

      if (ticket !== generation) {
        return;
      }

      table(rows);


      /* -----------------------------
         7.3. CREATE THE RECORD FORM
         ----------------------------- */

      if (config[2]) {

        const form = $('form');

        form.append(...fields);

        const save = document.createElement('button');

        save.textContent = 'Save record';

        form.append(save);

        $('entry').hidden = false;


        /* -------------------------
           7.4. PAYMENT ARRANGEMENT
           ------------------------- */

        if (page === 'sales') {

          const sync = () => {

            const deferred =
                form.elements.arrangement.value === 'DEFERRED';

            form.elements.due_on.required = deferred;

            form.elements.due_on.disabled = !deferred;

            form.elements.paid.disabled = !deferred;

          };

          form.elements.arrangement.addEventListener(
              'change',
              sync
          );

          sync();

        }


        /* -------------------------
           7.5. SAVE BUSINESS RECORDS
           ------------------------- */

        form.onsubmit = async event => {

          event.preventDefault();

          save.disabled = true;

          const data = Object.fromEntries(
              new FormData(form)
          );

          // Identify the imported product category.

          if (page === 'tires' || page === 'parts') {

            data.category =
                page === 'tires'
                    ? 'TIRE'
                    : 'SPARE_PART';

          }

          try {

            await api(config[1], data);

            if (ticket === generation) {

              await load(page);

              if (
                  current === page &&
                  !$('status').classList.contains('error')
              ) {

                status('Record saved successfully.');

              }

            }

          } catch (e) {

            if (ticket === generation) {

              status(e.message, true);

            }

          } finally {

            save.disabled = false;

          }

        };

      }

    }

    status('Connected to AutoXpress database.');

  } catch (e) {

    if (ticket === generation) {

      status(
          'Unable to load records: ' + e.message,
          true
      );

    }

  }

}


/* =========================================
   8. CREATE SIDEBAR NAVIGATION BUTTONS
   ========================================= */

Object.entries(pages).forEach(([key, config]) => {

  const b = document.createElement('button');

  b.textContent = config[0];

  b.dataset.page = key;

  b.onclick = () => load(key);

  $('nav').append(b);

});


/* =========================================
   9. BUTTON EVENT HANDLERS
   ========================================= */

// Open the sales page.

$('startSales').onclick = () => load('sales');

// Refresh the currently selected page.

$('refresh').onclick = () => load(current);


/* =========================================
   10. START THE APPLICATION
   ========================================= */

// Display the overview when the website opens.

load('overview');
