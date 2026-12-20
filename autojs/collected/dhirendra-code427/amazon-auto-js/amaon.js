function check()
{
  var num=document.getElementById("h").innerHTML;
  window.alert(num);
  var g=document.getElementById("pt").value;
  window.alert(g);
  var res=parseInt(num)*g;
  document.getElementById("h").innerHTML=res;


}