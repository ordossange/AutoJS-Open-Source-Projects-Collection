package org.openmobile.agent;

import java.util.Arrays;

public class VisualRobotHostTest {
    private static int count = 0;
    private static void check(boolean ok, String label) {
        if (!ok) throw new AssertionError(label);
        ++count;
    }
    private static boolean close(float x,float y) { return Math.abs(x-y)<.0001f; }
    public static void main(String[] args) {
        check(Arrays.equals(VisualCapturePolicy.crop(new int[]{0,24,1080,1920},1080,1920),
            new int[]{0,24,1080,1896}),"target window crop");
        check(Arrays.equals(VisualCapturePolicy.crop(new int[]{-10,-10,200,200},100,100),
            new int[]{0,0,100,100}),"clamp to bitmap");
        check(VisualCapturePolicy.crop(new int[]{100,0,140,100},100,100)==null,"offscreen rejected");
        check(VisualCapturePolicy.crop(new int[]{20,20,20,30},100,100)==null,"zero width rejected");
        check(VisualCapturePolicy.crop(null,100,100)==null,"missing bounds rejected");
        check(VisualCapturePolicy.crop(new int[]{0,0,100},100,100)==null,"malformed bounds rejected");
        check(VisualCapturePolicy.crop(new int[]{0,0,100,100},0,100)==null,"invalid bitmap rejected");
        for (int code : new int[]{400,415,422}) check(VisualCapturePolicy.mayRetryText("HTTP "+code+" · invalid"),"compatible fallback "+code);
        for (int code : new int[]{401,403,404,429,500}) check(!VisualCapturePolicy.mayRetryText("HTTP "+code+" · error"),"no fallback "+code);
        check(!VisualCapturePolicy.mayRetryText(null),"null error");
        // Four key points per motion cycle, plus seamless return to start.
        for (int mode=0;mode<3;mode++) {
            boolean working=mode==1,happy=mode==2;
            long period=happy?880:working?1200:2400;
            float amplitude=happy?2.1f:working?1.6f:1.15f;
            for(int q=0;q<=4;q++) {
                long t=period*q/4;
                float b=RobotMotion.bob(t,working,happy);
                check(close(b,(float)(amplitude*Math.sin(q*Math.PI/2))),"bob keyframe "+mode+"/"+q);
                check(8-4.7f+b>=0 && 101+b<108,"vertical chassis bounds");
                check(Math.abs(RobotMotion.arm(t,working,happy))<=17.001f,"arm amplitude");
                check(Math.abs(RobotMotion.tilt(t,working,false))<=2.001f,"head tilt");
                float pulse=RobotMotion.pulse(t,working);
                check(pulse>=0&&pulse<=1,"lamp pulse bounds");
            }
        }
        check(close(RobotMotion.blink(0),1),"eyes open start");
        check(RobotMotion.blink(3650)<.1f,"eyes close midpoint");
        check(close(RobotMotion.blink(3800),1),"eyes reopen");
        check(RobotMotion.delay(true,false)<RobotMotion.delay(false,false),"active faster");
        check(RobotMotion.delay(true,true)>RobotMotion.delay(true,false),"power saver active");
        check(RobotMotion.delay(false,true)>RobotMotion.delay(false,false),"power saver idle");
        System.out.println("PASS VisualRobotHostTest: "+count+" assertions");
    }
}
