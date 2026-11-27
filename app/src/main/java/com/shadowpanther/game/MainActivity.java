
package com.shadowpanther.game;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.graphics.Color;
import android.view.Gravity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setGravity(Gravity.CENTER);
        menu.setBackgroundColor(Color.rgb(12, 18, 24));

        TextView title = new TextView(this);
        title.setText("SHADOW PANTHER");
        title.setTextColor(Color.GREEN);
        title.setTextSize(32);
        title.setGravity(Gravity.CENTER);

        Button play = new Button(this);
        play.setText("INICIAR MISION");

        menu.addView(title);
        menu.addView(play);

        setContentView(menu);
    }
}
