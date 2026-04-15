package com.example.exemplo;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView tv;

    EditText editTextMin, editTextMax;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button b=findViewById(R.id.button);
        tv = findViewById(R.id.textView);
        editTextMin = findViewById(R.id.edMin);
        editTextMax = findViewById(R.id.edMax);
        b.setOnClickListener( v -> {
            String strEdMin = editTextMin.getText().toString();
            String strEdMax = editTextMax.getText().toString();

            if ( strEdMin.isEmpty()){
                editTextMin.setError("informe o valor min");
                editTextMin.requestFocus();
                return;
            }
            if ( strEdMax.isEmpty()){
                editTextMax.setError("informe o valor min");
                editTextMax.requestFocus();
                return;
            }
            int min, max;
            min = Integer.parseInt(strEdMin);
            max = Integer.parseInt(strEdMax);

            Random random = new Random();
            int i;

            tv.setText(Integer.toString(random.nextInt( max - min )));
        });



    }

}
