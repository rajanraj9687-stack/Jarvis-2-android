package com.jarvis.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("J.A.R.V.I.S");
        title.setTextColor(Color.CYAN);
        title.setTextSize(36);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("ONLINE - READY TO ASSIST");
        status.setTextColor(Color.WHITE);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);

        Button voiceButton = new Button(this);
        voiceButton.setText("TALK TO JARVIS");

        voiceButton.setOnClickListener(v ->
            status.setText("JARVIS IS READY")
        );

        layout.addView(title);
        layout.addView(status);
        layout.addView(voiceButton);

        setContentView(layout);
    }
}
