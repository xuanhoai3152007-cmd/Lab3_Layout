package com.example.appcaculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView txtDisplay;
    String current = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtDisplay = findViewById(R.id.txtDisplay);

        // số
        setNumber(R.id.btn0,"0");
        setNumber(R.id.btn1,"1");
        setNumber(R.id.btn2,"2");
        setNumber(R.id.btn3,"3");
        setNumber(R.id.btn4,"4");
        setNumber(R.id.btn5,"5");
        setNumber(R.id.btn6,"6");
        setNumber(R.id.btn7,"7");
        setNumber(R.id.btn8,"8");
        setNumber(R.id.btn9,"9");
    }

    private void setNumber(int id, String number){
        Button btn = findViewById(id);

        btn.setOnClickListener(v -> {
            current += number;
            txtDisplay.setText(current);
        });
    }
}