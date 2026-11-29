package com.fredetendo.trainer;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private int cyan = Color.rgb(0, 220, 255);
    private int bg = Color.rgb(7, 13, 25);

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(bg);
        LinearLayout page = new LinearLayout(this);
        page.setPadding(24, 32, 24, 28);
        page.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(page);

        TextView title = text("F R 3 D E T E N D O", 25, cyan, true);
        title.setGravity(Gravity.CENTER);
        page.addView(title);

        TextView sub = text("TRAINING COMMAND CENTER  •  ANDROID", 12,
                Color.LTGRAY, true);
        sub.setGravity(Gravity.CENTER);
        page.addView(sub);

        page.addView(spacer(22));
        page.addView(section("MÓDULOS DE ENTRENAMIENTO"));

        addSwitch(page, "HEAD AIM TRAINER",
                "Activa objetivos altos dentro del simulador de práctica.");
        addSwitch(page, "NECK AIM TRAINER",
                "Activa objetivos centrales dentro del simulador de práctica.");
        addSwitch(page, "SESSION STATS",
                "Muestra puntuación y precisión de tus sesiones locales.");

        page.addView(spacer(12));
        Button train = button("ABRIR ENTRENAMIENTO");
        train.setOnClickListener(v ->
                startActivity(new Intent(this, AimTrainerActivity.class)));
        page.addView(train);

        Button launch = button("ABRIR FREE FIRE");
        launch.setOnClickListener(v -> launchFreeFire());
        page.addView(launch);

        page.addView(spacer(18));
        page.addView(section("ESTADO DEL SISTEMA"));
        page.addView(text("• Aplicación independiente", 14, Color.WHITE, false));
        page.addView(text("• Sin root, Shizuku ni permisos especiales", 14, Color.WHITE, false));
        page.addView(text("• No modifica memoria, archivos ni controles del juego", 14, Color.WHITE, false));
        page.addView(text("• Los módulos solo afectan al simulador de entrenamiento", 14, Color.WHITE, false));

        page.addView(spacer(18));
        TextView note = text(
                "NOTA: Esta app puede abrir Free Fire si está instalado, " +
                "pero sus controles no se aplican dentro del juego. " +
                "No ofrece aimbot, disparo automático ni protección contra baneos.",
                12, Color.LTGRAY, false);
        page.addView(note);

        setContentView(scroll);
    }

    private void launchFreeFire() {
        String[] packages = {"com.dts.freefireth", "com.dts.freefiremax"};
        PackageManager pm = getPackageManager();
        for (String pkg : packages) {
            Intent launch = pm.getLaunchIntentForPackage(pkg);
            if (launch != null) {
                startActivity(launch);
                return;
            }
        }
        Toast.makeText(this,
                "No encontré Free Fire. Instala el juego oficial y vuelve a intentarlo.",
                Toast.LENGTH_LONG).show();
        try {
            startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.dts.freefireth")));
        } catch (Exception ignored) { }
    }

    private void addSwitch(LinearLayout parent, String label, String detail) {
        Switch sw = new Switch(this);
        sw.setText(label);
        sw.setTextColor(cyan);
        sw.setTextSize(15);
        sw.setPadding(0, 14, 0, 4);
        parent.addView(sw);
        TextView desc = text(detail, 12, Color.LTGRAY, false);
        parent.addView(desc);
    }

    private TextView section(String s) {
        TextView t = text(s, 14, cyan, true);
        t.setPadding(0, 12, 0, 10);
        return t;
    }

    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(0, 5, 0, 5);
        return t;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                Color.rgb(0, 105, 145)));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 7, 0, 7);
        b.setLayoutParams(lp);
        return b;
    }

    private View spacer(int h) {
        View v = new View(this);
        v.setLayoutParams(new LinearLayout.LayoutParams(1, h));
        return v;
    }
}
