const dicts = ["A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z",
  "a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z",
  "0","1","2","3","4","5","6","7","8","9","+","%"];
const dictsRev = {};
for (let i = 0; i < 64; i++) dictsRev[dicts[i]] = i;

function hash2Draw(hash) {
  let html = "";
  const hashArr = hash.split("|");

  for (let y = 0; y < hashArr.length; y++) {
    const lineArr = hashArr[y].split("");
    for (let x = 0; x < lineArr.length; x++) {
      const bins = (dictsRev[lineArr[x]] ?? 0).toString(2).padStart(6, "0").split("");
      for (let i = 0; i < bins.length; i++) html += (bins[i] === "1") ? '<span class="i"></span>' : '<span class="o"></span>';
    }
    html += "<br>";
  }

  $(".toolbox .mid .pbody").html(
    `<div class="hashDraw" style="padding:10px;border:1px solid rgba(255,255,255,.10);border-radius:14px;background:rgba(0,0,0,.12);display:inline-block;">${html}</div>`
  );
}

export function initTools() {
  $(document).on("click", ".toolbox [data-act]", function () {
    const act = this.dataset.act;
    if (act === "tool_hash") {
      const hash = $('[name=tool_code]').val().trim();
      hash2Draw(hash);
    } else if (act === "tool_empty") {
      $('[name=tool_code]').val("");
      $(".toolbox .mid .pbody").html("");
    }
  });
}
