var header = document.getElementById("header");
var footer = document.getElementById("footer");
header.innerHTML = `<div class="head">
        <div class="logo">
          <img src="files/images/logo.png" height="60px" alt="logo" />
        </div>
        <div class="menui">
          <img
            onclick="showmenu()"
            height="40px"
            src="files/images/menu.png"
            alt=""
          />
        </div>
        <div class="menushow">
          <ul class="navi">
            <li><a href="index.html">Home</a></li>
            <li><a href="product.html">Product</a></li>
            
            <li><a href="about.html">About</a></li>
          </ul>
          <div class="acco">
          <ul>
            <a href="track.html"><li><img width="36px" src="files/images/track.png" alt="" /></li>
</a>
           <a href="join.html"> <li><img herf="login.html" width="32px" src="files/images/account1.png" alt="" /></li>
           </a> <li>
              <div class="menui">
                <img
                  onclick="showmenu()"
                  height="30px"
                  src="files/images/close.png"
                  alt=""
                />
              </div>
        </div>
        
            </li>
          </ul>
        </div>
      </div>`;
footer.innerHTML = `     
        <div class="footer">
          <div class="row">
            <a href="#"><img src="files/images/insta.png" height="30px" /></a>
            <a href="#"><img src="files/images/fb.png" alt="" /></a>
            <a href="#"><img src="files/images/x.png" alt="" /></a>
            <a href="#"><img src="" alt="" /></a>
          </div>

          <div class="row row1">
            <ul>
              <li><a href="#">Contact us</a></li>
              <li><a href="#">Our Services</a></li>
              <li><a href="#">Privacy Policy</a></li>
              <li><a href="#">Terms & Conditions</a></li>
              <li><a href="#">Help</a></li>
            </ul>
          </div>

          <div class="row">
            LILBUD Copyright © 2024 - All rights reserved || Designed &
            Developed By: CodeTurbulent
          </div>
        </div>
    `;

function showmenu() {
  const menu = document.getElementsByClassName("menushow");
  if (menu[0].style.display == "flex") {
    menu[0].style.display = "none";
    menu[1].style.display = "none";
  } else {
    menu[0].style.display = "flex";
    menu[1].style.display = "flex";
  }
}


const imgs = document.querySelectorAll(".img-select a");
const imgBtns = [...imgs];
let imgId = 1;
imgBtns.forEach((imgItem) => {
  imgItem.addEventListener("click", (event) => {
    event.preventDefault();
    imgId = imgItem.dataset.id;
    slideImage();
  });
});
function slideImage() {
  const displayWidth = document.querySelector(
    ".img-showcase img:first-child"
  ).clientWidth;
  document.querySelector(".img-showcase").style.transform = `translateX(${-(imgId - 1) * displayWidth
    }px)`;
}
window.addEventListener("resize", slideImage);
function showmore() {
  if (document.getElementById("showmore").innerHTML == "show more") {
    document.getElementById("details").style.height = "auto";
    document.getElementById("showmore").innerText = "show less";
  } else {
    document.getElementById("details").style.height = "80px";
    document.getElementById("showmore").innerText = "show more";
  }
}

const shareData = {
  title: "LIL BUD",
  text: "Check out The Amazing Product We Got",
  url: "https://lilbud.org/product",
};


document.querySelector('.share-btn').addEventListener('click', function () {
  console.log('clicked');
  if (navigator.share) {
    navigator.share(shareData)
      .then(() => console.log('Successful share'))
      .catch((error) => console.log('Error sharing', error));
  }
});


