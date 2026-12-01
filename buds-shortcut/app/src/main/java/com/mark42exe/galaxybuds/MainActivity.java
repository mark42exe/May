package com.mark42exe.galaxybuds;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public final class MainActivity extends Activity {
    private static final String BUDS_PACKAGE = "com.samsung.accessory.budsunitemgr";
    private static final String BUDS_ACTIVITY = "com.samsung.accessory.hearablemgr.WelcomeActivity";
    private static final String BUDS_ACTION = "com.samsung.accessory.hearablemgr.ACTION_START_BUDS_UNITE_APPLICATION";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent launch = new Intent(BUDS_ACTION);
        launch.setComponent(new ComponentName(BUDS_PACKAGE, BUDS_ACTIVITY));
        try {
            startActivity(launch);
        } catch (Exception firstError) {
            try {
                Intent fallback = new Intent();
                fallback.setComponent(new ComponentName(BUDS_PACKAGE, BUDS_ACTIVITY));
                startActivity(fallback);
            } catch (Exception secondError) {
                Toast.makeText(this, "Samsung Galaxy Buds app is unavailable.", Toast.LENGTH_LONG).show();
            }
        }
        finish();
    }
}
