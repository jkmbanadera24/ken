package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnGroundFloor, btnSecondFloor, btnThirdFloor, btnFourthFloor, btnFifthFloor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnGroundFloor = findViewById(R.id.btnGroundFloor);
        btnSecondFloor = findViewById(R.id.btnSecondFloor);
        btnThirdFloor = findViewById(R.id.btnThirdFloor);
        btnFourthFloor = findViewById(R.id.btnFourthFloor);
        btnFifthFloor = findViewById(R.id.btnFifthFloor);

        btnGroundFloor.setOnClickListener(v ->
                Toast.makeText(this, "Ground Floor clicked", Toast.LENGTH_SHORT).show());

        btnSecondFloor.setOnClickListener(v ->
                Toast.makeText(this, "Second Floor clicked", Toast.LENGTH_SHORT).show());

        btnThirdFloor.setOnClickListener(v ->
                Toast.makeText(this, "Third Floor clicked", Toast.LENGTH_SHORT).show());

        btnFourthFloor.setOnClickListener(v ->
                Toast.makeText(this, "Fourth Floor clicked", Toast.LENGTH_SHORT).show());

        btnFifthFloor.setOnClickListener(v ->
                Toast.makeText(this, "Fifth Floor clicked", Toast.LENGTH_SHORT).show());

        Button btnFifthFloor;

        btnFifthFloor = findViewById(R.id.btnFifthFloor);

        btnFifthFloor.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FifthFloorActivity.class);
            startActivity(intent);
        });
    }
}