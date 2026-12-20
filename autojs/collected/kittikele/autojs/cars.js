const API = "https://surveys-5jvt.onrender.com/api/cars";
const container = document.getElementById("container");
const modelInput = document.getElementById("model");
const brandInput = document.getElementById("brand");
const yearInput = document.getElementById("year");
const form = document.getElementById("carForm");

listaz();

form.addEventListener("submit", function(e){
  e.preventDefault();
  const model = modelInput.value.trim();
  const brand = brandInput.value.trim();
  const year = parseInt(yearInput.value);
  const maxYear = new Date().getFullYear();
  if(!model || !brand || !year){
    alert("Minden mező kitöltése kötelező!");
    return;
  }
  if(year < 1900 || year > maxYear){
    alert("Az év 1900 és " + maxYear + " között lehet.");
    return;
  }
  ujAuto(model, brand, year);
  form.reset();
});

function listaz(){
  fetchAPI(API, "GET", null, function(autok){
    container.innerHTML = "";
    for(let i=0;i<autok.length;i++){
      let auto = autok[i];
      let card = document.createElement("div");
      card.className = "col";
      card.innerHTML = `
        <div class="card h-100 p-3 d-flex flex-column">
          <h5>${auto.model}</h5>
          <button class="btn btn-primary btn-sm mb-2 w-100" id="reszletek-btn-${auto.id}">Részletek</button>
          <div id="details-${auto.id}" class="d-none mb-2"></div>
          ${i>=4?`
            <button class="btn btn-warning btn-sm mb-2 w-100" id="edit-btn-${auto.id}">Szerkesztés</button>
            <div id="edit-${auto.id}" class="d-none mb-2">
              <input class="form-control mb-1" id="em-${auto.id}" value="${auto.model}">
              <input class="form-control mb-1" id="eb-${auto.id}" value="${auto.brand}">
              <input type="number" class="form-control mb-1" id="ey-${auto.id}" value="${auto.year}">
              <button class="btn btn-success btn-sm w-100" id="save-btn-${auto.id}">Mentés</button>
            </div>
            <button class="btn btn-danger btn-sm mb-2 w-100" id="delete-btn-${auto.id}">Törlés</button>
          `:""}
        </div>`;
      container.appendChild(card);
      document.getElementById("reszletek-btn-"+auto.id).addEventListener("click", function(){
        reszletekToggle(auto.id);
      });
      if(i>=4){
        document.getElementById("edit-btn-"+auto.id).addEventListener("click", function(){
          editToggle(auto.id);
        });
        document.getElementById("save-btn-"+auto.id).addEventListener("click", function(){
          editSave(auto.id);
        });
        document.getElementById("delete-btn-"+auto.id).addEventListener("click", function(){
          autoTorles(auto.id);
        });
      }
    }
  });
}

function reszletekToggle(id){
  const div = document.getElementById("details-"+id);
  if(!div.classList.contains("d-none")){
    div.classList.add("d-none");
    div.innerHTML="";
    return;
  }
  fetchAPI(API+"/"+id,"GET",null,function(auto){
    div.innerHTML = `
      <p>
        <strong>Model:</strong> ${auto.model}<br>
        <strong>Brand:</strong> ${auto.brand}<br>
        <strong>Year:</strong> ${auto.year}<br>
        <strong>ID:</strong> ${auto.id}
      </p>`;
    div.classList.remove("d-none");
  });
}

function ujAuto(model, brand, year){
  fetchAPI(API,"POST",{model,brand,year},function(){
    listaz();
  });
}

function editToggle(id){
  const editDiv = document.getElementById("edit-"+id);
  editDiv.classList.toggle("d-none");
}

function editSave(id){
  const model = document.getElementById("em-"+id).value.trim();
  const brand = document.getElementById("eb-"+id).value.trim();
  const year = parseInt(document.getElementById("ey-"+id).value);
  const maxYear = new Date().getFullYear();
  if(!model || !brand || !year){
    alert("Minden mezőt ki kell tölteni!");
    return;
  }
  if(year<1900 || year>maxYear){
    alert("Az év 1900 és "+maxYear+" között lehet.");
    return;
  }
  fetchAPI(API+"/"+id,"PUT",{model,brand,year},function(){
    listaz();
  });
}

function autoTorles(id){
  if(!confirm("Biztos törlöd az autót?")) return;
  fetchAPI(API+"/"+id,"DELETE",null,function(){
    listaz();
  });
}

function fetchAPI(url, method, data, callback){
  let options = {method:method, headers:{"Content-Type":"application/json"}};
  if(data) options.body = JSON.stringify(data);
  fetch(url, options)
    .then(function(res){
      if(!res.ok) throw new Error();
      if(method==="DELETE") return {};
      return res.json();
    })
    .then(function(json){
      if(callback) callback(json);
    })
    .catch(function(){
      alert("Hiba a szerverrel.");
    });
}
