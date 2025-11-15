package com.example.wallpaperchange;

import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    private Button changewallpaper;
    private Timer mytimer;
    private WallpaperManager wpm;
    private int id = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // If you want edge-to-edge, use WindowCompat / WindowInsetsController APIs instead;
        setContentView(R.layout.activity_main);

        mytimer = new Timer();
        wpm = WallpaperManager.getInstance(this);
        changewallpaper = findViewById(R.id.btn_click);
        changewallpaper.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                setWallpaper();
            }
        });
    }

    private void setWallpaper() {
        // schedule on a background thread
        mytimer.schedule(new TimerTask() {
            @Override
            public void run() {
                final int resId;
                if (id == 1) {
                    resId = R.drawable.one;
                    id = 2;
                } else if (id == 2) {
                    resId = R.drawable.two;
                    id = 3;
                } else if (id == 3) {
                    resId = R.drawable.three;
                    id = 4;
                } else if (id == 4) {
                    resId = R.drawable.four;
                    id = 5;
                } else { // id == 5
                    resId = R.drawable.five;
                    id = 1;
                }

                // Try to get a Bitmap from the drawable safely
                Bitmap wallpaperBitmap = null;
                Drawable drawable = ContextCompat.getDrawable(MainActivity.this, resId);

                if (drawable instanceof BitmapDrawable) {
                    wallpaperBitmap = ((BitmapDrawable) drawable).getBitmap();
                } else {
                    // fallback: decode the resource directly (works for vectors & bitmaps)
                    wallpaperBitmap = BitmapFactory.decodeResource(getResources(), resId);
                }

                try {
                    if (wallpaperBitmap != null) {
                        wpm.setBitmap(wallpaperBitmap);
                    } else {
                        runOnUiThread(() -> Toast.makeText(MainActivity.this,
                                "Failed to decode wallpaper", Toast.LENGTH_SHORT).show());
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    runOnUiThread(() -> Toast.makeText(MainActivity.this,
                            "Error setting wallpaper: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                }
            }
        }, 0, 30000); // 30 seconds
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mytimer != null) {
            mytimer.cancel();
            mytimer = null;
        }
    }
}
