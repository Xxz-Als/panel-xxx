package com.fredetendo.trainer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.view.Gravity;
import java.util.Random;

public class AimTrainerActivity extends Activity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(7,13,25));
        TextView heading = new TextView(this);
        heading.setText("PRÁCTICA DE PUNTERÍA  •  TOCA EL OBJETIVO");
        heading.setTextColor(Color.CYAN);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(8,22,8,18);
        root.addView(heading);
        root.addView(new TargetView());
        setContentView(root);
    }

    private class TargetView extends View {
        Paint p = new Paint(3);
        Random random = new Random();
        float x = 250, y = 350, radius = 48;
        int score = 0;
        TextView unused;
        TargetView() { super(AimTrainerActivity.this); setFocusable(true); }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            c.drawColor(Color.rgb(10,20,35));
            p.setColor(Color.WHITE);
            p.setTextSize(42);
            c.drawText("PUNTOS: " + score, 28, 65, p);
            p.setColor(Color.rgb(0,220,255));
            c.drawCircle(x,y,radius,p);
            p.setColor(Color.WHITE);
            c.drawCircle(x,y,radius*0.62f,p);
            p.setColor(Color.rgb(0,110,160));
            c.drawCircle(x,y,radius*0.25f,p);
            p.setColor(Color.LTGRAY);
            p.setTextSize(27);
            c.drawText("Toca el círculo para sumar puntos", 24, getHeight()-45, p);
        }
        @Override public boolean onTouchEvent(MotionEvent e) {
            if (e.getAction() == MotionEvent.ACTION_DOWN) {
                float dx=e.getX()-x, dy=e.getY()-y;
                if (dx*dx+dy*dy <= radius*radius) {
                    score++;
                    x = radius + random.nextFloat()*Math.max(1,getWidth()-2*radius);
                    y = 130 + random.nextFloat()*Math.max(1,getHeight()-220);
                    invalidate();
                }
                return true;
            }
            return true;
        }
    }
}
