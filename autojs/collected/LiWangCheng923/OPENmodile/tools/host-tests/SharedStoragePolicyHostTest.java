package org.openmobile.agent;
public final class SharedStoragePolicyHostTest {
    public static void main(String[] args) {
        int n=0;
        for(String path:new String[]{"","Download/test.apk","DCIM/Camera/IMG.jpg","Documents/复习.txt","Music/a.mp3","Android-notes/test.txt"}){
            if(!SharedStoragePolicy.allowedRelative(path))throw new AssertionError(path);
            n++;
        }
        for(String path:new String[]{null,"Android","Android/data/com.example/private","android/media/a","Android/obb/game","/sdcard/a","../file","Documents/../file",".hidden","DCIM/.nomedia","Download//file","Download/","\\file","a\\b","a\0b"}){
            if(SharedStoragePolicy.allowedRelative(path))throw new AssertionError(path);
            n++;
        }
        System.out.println("PASS SharedStoragePolicyHostTest: "+n+" assertions");
    }
}
