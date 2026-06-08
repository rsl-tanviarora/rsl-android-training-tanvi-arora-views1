package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnTextView)
                .setOnClickListener(v ->
                        startActivity(new Intent(this, TextViewActivity.class)));

        findViewById(R.id.btnEditText)
                .setOnClickListener(v ->
                        startActivity(new Intent(this, EditTextActivity.class)));

        findViewById(R.id.btnButton)
                .setOnClickListener(v ->
                        startActivity(new Intent(this, ButtonActivity.class)));

        findViewById(R.id.btnImageView)
                .setOnClickListener(v ->
                        startActivity(new Intent(this, ImageViewActivity.class)));
    }
}