package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class FifthFloorActivity extends AppCompatActivity {

    FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fifth_floor);

        fabAdd = findViewById(R.id.fabAdd);

        fabAdd.setOnClickListener(v ->
                Toast.makeText(this, "", Toast.LENGTH_SHORT).show()
        );
    }
}