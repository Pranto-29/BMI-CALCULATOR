package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText edWeight,edFeet,edInch;
    Button buttonCalculate;
    TextView tvDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edWeight=findViewById(R.id.edWeight);
        edFeet=findViewById(R.id.edFeet);
        edInch=findViewById(R.id.edInch);
        buttonCalculate=findViewById(R.id.buttonCalculate);
        tvDisplay=findViewById(R.id.tvDisplay);

        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double weight=Double.parseDouble(edWeight.getText().toString());
                double feet=Double.parseDouble(edFeet.getText().toString());
                double inch=Double.parseDouble(edInch.getText().toString());
                double hight = feet * 0.3048 + inch * 0.0254;
                double BMI = weight / (hight * hight);
                tvDisplay.setText("Your BMI is " + BMI);
            }
        });


    }
}