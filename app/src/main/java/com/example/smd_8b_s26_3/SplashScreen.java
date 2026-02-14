package com.example.smd_8b_s26_3;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashScreen extends AppCompatActivity {
    View first, second, third, fourth;
    ImageView ivLogo;
    TextView tvSlogan;
    Animation top_to_bottom, bouncing_ball, left_to_right;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        first = findViewById(R.id.first);
        second = findViewById(R.id.second);
        third = findViewById(R.id.third);
        fourth = findViewById(R.id.fourth);
        ivLogo = findViewById(R.id.ivLogo);
        tvSlogan = findViewById(R.id.tvSlogan);
        top_to_bottom = AnimationUtils.loadAnimation(this, R.anim.top_to_bottom);
        bouncing_ball = AnimationUtils.loadAnimation(this, R.anim.bouncing_call);
        left_to_right = AnimationUtils.loadAnimation(this, R.anim.left_to_right);
        first.setAnimation(top_to_bottom);
        second.setAnimation(top_to_bottom);
        third.setAnimation(top_to_bottom);
        fourth.setAnimation(top_to_bottom);
        ivLogo.setAnimation(bouncing_ball);
        tvSlogan.setAnimation(left_to_right);

    }
}