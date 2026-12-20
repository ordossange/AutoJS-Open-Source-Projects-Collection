package io.github.supermonster003.autojs6.toolsample.javasample;

import android.app.Activity;
import android.os.Bundle;

/** Started by AutoJs6 to wake the plugin on systems that refuse to bind apps that never ran; it shows nothing. */
public class WakeActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        finish();
    }
}
