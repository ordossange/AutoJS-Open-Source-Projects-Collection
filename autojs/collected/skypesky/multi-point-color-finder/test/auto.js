/// <reference types="@sm003/autojs6-dts/declarations" /> 
home();
sleep(1000)
const image = captureScreen();
const point = findMultiColors(image, 

    "#FFFFFF",[[24,-5,"#ACCE4C"],[75,45,"#FFFFFF"],[40,53,"#FFFFFF"],[47,-4,"#C3D983"],[48,0,"#C7CEB3"],[45,0,"#B3C18C"]]

)
toastLog(`this point is ${point?.x}, ${point?.y}`)