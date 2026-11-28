package com.shadowpanther.game;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setGravity(Gravity.CENTER);
        menu.setPadding(30, 30, 30, 30);
        menu.setBackgroundColor(Color.rgb(10, 10, 20));

        TextView title = new TextView(this);
        title.setText("SHADOW PANTHER");
        title.setTextSize(32);
        title.setTextColor(Color.GREEN);
        title.setGravity(Gravity.CENTER);

        menu.addView(title);

        Button play = new Button(this);
        play.setText("JUGAR");
        menu.addView(play);

        Button options = new Button(this);
        options.setText("OPCIONES");
        menu.addView(options);

        Button exit = new Button(this);
        exit.setText("SALIR");
        menu.addView(exit);

        play.setOnClickListener(v -> {
            TextView game = new TextView(this);
            game.setText("¡BIENVENIDO A SHADOW PANTHER!");
            game.setTextColor(Color.WHITE);
            game.setTextSize(24);
            game.setGravity(Gravity.CENTER);
            game.setBackgroundColor(Color.BLACK);
            setContentView(game);
        });

        options.setOnClickListener(v -> {
            TextView settings = new TextView(this);
            settings.setText("OPCIONES\n\nSonido: Activado\nDificultad: Normal");
            settings.setTextColor(Color.WHITE);
            settings.setTextSize(22);
            settings.setGravity(Gravity.CENTER);
            settings.setBackgroundColor(Color.DKGRAY);
            setContentView(settings);
        });

        exit.setOnClickListener(v -> finish());

        setContentView(menu);
    }
}
