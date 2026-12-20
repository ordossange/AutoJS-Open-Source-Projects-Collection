// the javascript of the page
// we talk to the java backend with fetch() and the backend talk to postgres

// we keep the lists here so the select boxes and the tables can show names
var suppliers = [];
var products = [];
var customers = [];


// ---------- small helpers ----------

// send a request to the backend and give back the json answer
async function api(method, url, body) {
    var options = { method: method, headers: { 'Content-Type': 'application/json' } };
    if (body) {
        options.body = JSON.stringify(body);
    }
    var res = await fetch(url, options);
    var data = null;
    try {
        data = await res.json();
    } catch (e) {
        // no body, its ok
    }
    if (!res.ok) {
        throw new Error(data && data.error ? data.error : 'error ' + res.status);
    }
    return data;
}

function showMsg(text, isError) {
    var box = document.getElementById('msg');
    box.innerHTML = '<div class="alert alert-' + (isError ? 'danger' : 'success') + '">' + esc(text) + '</div>';
    setTimeout(function () { box.innerHTML = ''; }, 5000);
}

// so the text from users can not break the page
function esc(text) {
    if (text === null || text === undefined) return '';
    return String(text).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
}

function val(id) {
    return document.getElementById(id).value;
}

// empty box = null
function valOrNull(id) {
    var v = val(id);
    return v === '' ? null : v;
}

function money(n) {
    return Number(n).toLocaleString();
}

// find the name in a list by its id
function nameOf(list, idField, id) {
    for (var i = 0; i < list.length; i++) {
        if (list[i][idField] == id) return list[i].name;
    }
    return id;
}

// draw a table. headers = array of text, rows = array of arrays (html allowed in cells)
function drawTable(id, headers, rows) {
    var html = '<thead><tr>';
    for (var i = 0; i < headers.length; i++) {
        html += '<th>' + headers[i] + '</th>';
    }
    html += '</tr></thead><tbody>';
    for (var r = 0; r < rows.length; r++) {
        html += '<tr>';
        for (var c = 0; c < rows[r].length; c++) {
            html += '<td>' + rows[r][c] + '</td>';
        }
        html += '</tr>';
    }
    html += '</tbody>';
    document.getElementById(id).innerHTML = html;
}

// fill a select box. labelFn make the text of each option
function fillSelect(id, list, idField, labelFn) {
    var html = '';
    for (var i = 0; i < list.length; i++) {
        html += '<option value="' + list[i][idField] + '">' + esc(labelFn(list[i])) + '</option>';
    }
    document.getElementById(id).innerHTML = html;
}

// load the 3 main lists from the backend
async function loadLists() {
    suppliers = await api('GET', '/api/suppliers');
    products = await api('GET', '/api/products');
    customers = await api('GET', '/api/customers');
}


// ---------- menu ----------

function showPage(name) {
    var pages = document.getElementsByClassName('page');
    for (var i = 0; i < pages.length; i++) {
        pages[i].style.display = 'none';
    }
    document.getElementById('page-' + name).style.display = 'block';

    var tabs = document.getElementsByClassName('tab');
    for (var j = 0; j < tabs.length; j++) {
        tabs[j].classList.toggle('active', tabs[j].getAttribute('data-page') === name);
    }

    loadPage(name);
}

async function loadPage(name) {
    try {
        await loadLists();
        if (name === 'products') showProducts();
        if (name === 'suppliers') showSuppliers();
        if (name === 'batches') await showBatches();
        if (name === 'customers') showCustomers();
        if (name === 'sales') await showSales();
        if (name === 'clinic') await showJobs();
    } catch (e) {
        showMsg(e.message, true);
    }
}


// ---------- products ----------

function showProducts() {
    var rows = [];
    for (var i = 0; i < products.length; i++) {
        var p = products[i];
        rows.push([esc(p.name), p.category, p.itemCondition, esc(p.brand), esc(p.vehicleType),
            esc(p.size), money(p.unitCost), money(p.resalePrice), p.qtyInStock]);
    }
    drawTable('tbl-products', ['Name', 'Category', 'Cond', 'Brand', 'Vehicle', 'Size', 'Cost', 'Price', 'In stock'], rows);
}

async function addProduct(event) {
    event.preventDefault();
    try {
        await api('POST', '/api/products', {
            name: val('p_name'),
            category: val('p_category'),
            itemCondition: val('p_condition'),
            brand: val('p_brand'),
            vehicleType: val('p_vehicle'),
            size: val('p_size'),
            resalePrice: Number(val('p_price'))
        });
        event.target.reset();
        showMsg('product saved', false);
        loadPage('products');
    } catch (e) {
        showMsg(e.message, true);
    }
    return false;
}


// ---------- suppliers ----------

function showSuppliers() {
    var rows = [];
    for (var i = 0; i < suppliers.length; i++) {
        var s = suppliers[i];
        rows.push([esc(s.name), s.country, esc(s.phone), esc(s.email)]);
    }
    drawTable('tbl-suppliers', ['Name', 'Country', 'Phone', 'Email'], rows);
}

async function addSupplier(event) {
    event.preventDefault();
    try {
        await api('POST', '/api/suppliers', {
            name: val('s_name'),
            country: val('s_country'),
            phone: val('s_phone'),
            email: val('s_email')
        });
        event.target.reset();
        showMsg('supplier saved', false);
        loadPage('suppliers');
    } catch (e) {
        showMsg(e.message, true);
    }
    return false;
}


// ---------- import batches (4quire book) ----------

async function showBatches() {
    fillSelect('b_supplier', suppliers, 'supplierId', function (s) { return s.name + ' (' + s.country + ')'; });
    document.getElementById('b_items').innerHTML = '';
    addBatchRow();

    var batches = await api('GET', '/api/batches');
    var rows = [];
    for (var i = 0; i < batches.length; i++) {
        var b = batches[i];
        rows.push([b.arrivalDate, esc(nameOf(suppliers, 'supplierId', b.supplierId)), esc(b.notes),
            '<button class="btn btn-sm btn-outline-secondary" onclick="viewBatchItems(' + b.batchId + ')">items</button>']);
    }
    drawTable('tbl-batches', ['Arrival date', 'Supplier', 'Notes', ''], rows);
    document.getElementById('tbl-batch-items').innerHTML = '';
}

// one row for one item of the batch
function addBatchRow() {
    var div = document.createElement('div');
    div.className = 'row g-2 mb-2 batch-row';
    div.innerHTML =
        '<div class="col-md-3"><select class="form-select bi-product"></select></div>' +
        '<div class="col-md-2"><input class="form-control bi-qty" type="number" placeholder="Quantity"></div>' +
        '<div class="col-md-2"><input class="form-control bi-cost" type="number" placeholder="Unit cost"></div>' +
        '<div class="col-md-2"><input class="form-control bi-price" type="number" placeholder="Resale price"></div>';
    document.getElementById('b_items').appendChild(div);

    var select = div.querySelector('.bi-product');
    for (var i = 0; i < products.length; i++) {
        select.innerHTML += '<option value="' + products[i].productId + '">' + esc(products[i].name) + '</option>';
    }
}

async function addBatch(event) {
    event.preventDefault();
    var items = [];
    var rows = document.getElementsByClassName('batch-row');
    for (var i = 0; i < rows.length; i++) {
        items.push({
            productId: Number(rows[i].querySelector('.bi-product').value),
            quantity: Number(rows[i].querySelector('.bi-qty').value),
            unitCost: Number(rows[i].querySelector('.bi-cost').value),
            resalePrice: Number(rows[i].querySelector('.bi-price').value)
        });
    }
    try {
        await api('POST', '/api/batches', {
            supplierId: Number(val('b_supplier')),
            arrivalDate: valOrNull('b_date'),
            notes: val('b_notes'),
            items: items
        });
        event.target.reset();
        showMsg('batch saved, the stock is updated', false);
        loadPage('batches');
    } catch (e) {
        showMsg(e.message, true);
    }
    return false;
}

async function viewBatchItems(id) {
    try {
        var items = await api('GET', '/api/batches/' + id + '/items');
        var rows = [];
        for (var i = 0; i < items.length; i++) {
            var it = items[i];
            rows.push([esc(nameOf(products, 'productId', it.productId)), it.quantity, money(it.unitCost), money(it.resalePrice)]);
        }
        drawTable('tbl-batch-items', ['Product', 'Quantity', 'Unit cost', 'Resale price'], rows);
    } catch (e) {
        showMsg(e.message, true);
    }
}


// ---------- customers ----------

function showCustomers() {
    var rows = [];
    for (var i = 0; i < customers.length; i++) {
        var c = customers[i];
        rows.push([esc(c.name), c.customerType, esc(c.phone), esc(c.address)]);
    }
    drawTable('tbl-customers', ['Name', 'Type', 'Phone', 'Address'], rows);
}

async function addCustomer(event) {
    event.preventDefault();
    try {
        await api('POST', '/api/customers', {
            name: val('c_name'),
            customerType: val('c_type'),
            phone: val('c_phone'),
            address: val('c_address')
        });
        event.target.reset();
        showMsg('customer saved', false);
        loadPage('customers');
    } catch (e) {
        showMsg(e.message, true);
    }
    return false;
}


// ---------- sales ----------

async function showSales() {
    fillSelect('sa_customer', customers, 'customerId', function (c) { return c.name; });
    document.getElementById('sa_items').innerHTML = '';
    addSaleRow();
    changePayType();

    var sales = await api('GET', '/api/sales');
    var rows = [];
    for (var i = 0; i < sales.length; i++) {
        var s = sales[i];
        var balance = s.totalAmount - s.amountPaid;
        var buttons = '<button class="btn btn-sm btn-outline-secondary" onclick="viewSaleItems(' + s.saleId + ')">items</button> ';
        if (balance > 0) {
            buttons += '<button class="btn btn-sm btn-outline-success" onclick="payBalance(' + s.saleId + ')">receive payment</button>';
        }
        rows.push([s.saleDate, esc(nameOf(customers, 'customerId', s.customerId)), s.paymentType,
            money(s.totalAmount), money(s.amountPaid), money(balance), s.dueDate ? s.dueDate : '', buttons]);
    }
    drawTable('tbl-sales', ['Date', 'Customer', 'Type', 'Total', 'Paid', 'Balance', 'Due date', ''], rows);
    document.getElementById('tbl-sale-items').innerHTML = '';
}

// deposit and due date only show when the sale is deferred
function changePayType() {
    var show = val('sa_type') === 'DEFERRED';
    var boxes = document.getElementsByClassName('deferred');
    for (var i = 0; i < boxes.length; i++) {
        boxes[i].style.display = show ? 'block' : 'none';
    }
}

function addSaleRow() {
    var div = document.createElement('div');
    div.className = 'row g-2 mb-2 sale-row';
    div.innerHTML =
        '<div class="col-md-4"><select class="form-select si-product"></select></div>' +
        '<div class="col-md-2"><input class="form-control si-qty" type="number" placeholder="Quantity"></div>' +
        '<div class="col-md-2"><input class="form-control si-price" type="number" placeholder="Price (empty = normal)"></div>';
    document.getElementById('sa_items').appendChild(div);

    var select = div.querySelector('.si-product');
    for (var i = 0; i < products.length; i++) {
        var p = products[i];
        select.innerHTML += '<option value="' + p.productId + '">' + esc(p.name) + ' (stock ' + p.qtyInStock +
            ', ' + money(p.resalePrice) + ')</option>';
    }
}

async function addSale(event) {
    event.preventDefault();
    var items = [];
    var rows = document.getElementsByClassName('sale-row');
    for (var i = 0; i < rows.length; i++) {
        var price = rows[i].querySelector('.si-price').value;
        items.push({
            productId: Number(rows[i].querySelector('.si-product').value),
            quantity: Number(rows[i].querySelector('.si-qty').value),
            unitPrice: price === '' ? null : Number(price)
        });
    }
    var paid = val('sa_paid');
    try {
        await api('POST', '/api/sales', {
            customerId: Number(val('sa_customer')),
            paymentType: val('sa_type'),
            dueDate: valOrNull('sa_due'),
            paidNow: paid === '' ? null : Number(paid),
            items: items
        });
        event.target.reset();
        showMsg('sale saved, the stock is updated', false);
        loadPage('sales');
    } catch (e) {
        showMsg(e.message, true);
    }
    return false;
}

async function viewSaleItems(id) {
    try {
        var items = await api('GET', '/api/sales/' + id + '/items');
        var rows = [];
        for (var i = 0; i < items.length; i++) {
            var it = items[i];
            rows.push([esc(nameOf(products, 'productId', it.productId)), it.quantity, money(it.unitPrice),
                money(it.quantity * it.unitPrice)]);
        }
        drawTable('tbl-sale-items', ['Product', 'Quantity', 'Price', 'Amount'], rows);
    } catch (e) {
        showMsg(e.message, true);
    }
}

async function payBalance(id) {
    var amount = prompt('Amount received:');
    if (amount === null || amount === '') return;
    try {
        await api('POST', '/api/sales/' + id + '/payments', { amount: Number(amount) });
        showMsg('payment saved', false);
        loadPage('sales');
    } catch (e) {
        showMsg(e.message, true);
    }
}


// ---------- tire clinic ----------

async function showJobs() {
    fillSelect('j_customer', customers, 'customerId', function (c) { return c.name; });

    var jobs = await api('GET', '/api/jobs');
    var rows = [];
    for (var i = 0; i < jobs.length; i++) {
        var j = jobs[i];
        var buttons = '';
        if (j.status !== 'DONE') {
            buttons += '<button class="btn btn-sm btn-outline-primary" onclick="jobDone(' + j.jobId + ')">mark done</button> ';
        }
        if (!j.isPaid) {
            buttons += '<button class="btn btn-sm btn-outline-success" onclick="jobPaid(' + j.jobId + ')">mark paid</button>';
        }
        rows.push([j.jobDate, esc(nameOf(customers, 'customerId', j.customerId)), esc(j.vehicleReg),
            esc(j.tireDetails), esc(j.problem), j.serviceType, money(j.charge), j.status, j.isPaid ? 'yes' : 'no', buttons]);
    }
    drawTable('tbl-jobs', ['Date', 'Customer', 'Plate', 'Tire', 'Problem', 'Service', 'Charge', 'Status', 'Paid', ''], rows);
}

async function addJob(event) {
    event.preventDefault();
    try {
        await api('POST', '/api/jobs', {
            customerId: Number(val('j_customer')),
            vehicleReg: val('j_plate').toUpperCase(),
            tireDetails: val('j_tire'),
            problem: val('j_problem'),
            serviceType: val('j_service'),
            charge: Number(val('j_charge'))
        });
        event.target.reset();
        showMsg('job saved', false);
        loadPage('clinic');
    } catch (e) {
        showMsg(e.message, true);
    }
    return false;
}

async function jobDone(id) {
    try {
        await api('PUT', '/api/jobs/' + id + '/done');
        loadPage('clinic');
    } catch (e) {
        showMsg(e.message, true);
    }
}

async function jobPaid(id) {
    try {
        await api('PUT', '/api/jobs/' + id + '/paid');
        loadPage('clinic');
    } catch (e) {
        showMsg(e.message, true);
    }
}


// ---------- reports ----------

// the report give us a list of objects, we make the table from the keys
function drawReport(list) {
    if (list.length === 0) {
        document.getElementById('tbl-report').innerHTML = '<tr><td>no data</td></tr>';
        return;
    }
    // hide the id columns in the report table
    var allKeys = Object.keys(list[0]);
    var keys = [];
    for (var j = 0; j < allKeys.length; j++) {
        if (allKeys[j] !== 'id' && !allKeys[j].endsWith('_id')) {
            keys.push(allKeys[j]);
        }
    }
    var rows = [];
    for (var i = 0; i < list.length; i++) {
        var row = [];
        for (var k = 0; k < keys.length; k++) {
            row.push(esc(list[i][keys[k]]));
        }
        rows.push(row);
    }
    drawTable('tbl-report', keys, rows);
}

async function report(name) {
    try {
        drawReport(await api('GET', '/api/reports/' + name));
    } catch (e) {
        showMsg(e.message, true);
    }
}

async function salesReport() {
    if (val('r_from') === '' || val('r_to') === '') {
        showMsg('choose the two dates', true);
        return;
    }
    try {
        drawReport(await api('GET', '/api/reports/sales?from=' + val('r_from') + '&to=' + val('r_to')));
    } catch (e) {
        showMsg(e.message, true);
    }
}


// start on the products page
showPage('products');

var tabButtons = document.getElementsByClassName('tab');
for (var t = 0; t < tabButtons.length; t++) {
    tabButtons[t].addEventListener('click', function () {
        showPage(this.getAttribute('data-page'));
    });
}
