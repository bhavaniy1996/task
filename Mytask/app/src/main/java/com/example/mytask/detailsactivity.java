package com.example.mytask;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class detailsactivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView detailTitle = findViewById(R.id.detailTitle);
        TextView detailDate = findViewById(R.id.detailDate);
        TextView detailDesc = findViewById(R.id.detailDesc);
        Button backBtn = findViewById(R.id.backBtn);
        ImageButton backArrow = findViewById(R.id.backArrow);

        detailTitle.setText(getIntent().getStringExtra("title"));
        detailDate.setText(getIntent().getStringExtra("date"));
        detailDesc.setText("• " + getIntent().getStringExtra("desc"));

        View.OnClickListener backListener = v -> finish();
        backBtn.setOnClickListener(backListener);
        backArrow.setOnClickListener(backListener);
    }
}