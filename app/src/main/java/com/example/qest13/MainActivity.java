package com.example.qest13;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    EditText et;
    EditText et2;
    RadioGroup rg;
    Button btn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn = findViewById(R.id.btnNext);
        rg = findViewById(R.id.rgBase);
        et = findViewById(R.id.etStart);
        et2 = findViewById(R.id.etStep);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String start = et.getText().toString();
                String step = et2.getText().toString();
                int base = 0;

            if (start.isEmpty() || step.isEmpty()) {
                Toast.makeText(MainActivity.this, "יש למלא את כל השדות", Toast.LENGTH_SHORT).show();
                return;
            }
                int startNum;
                int stepNum;
                try {
                    startNum = Integer.parseInt(start);
                    stepNum = Integer.parseInt(step);
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "יש להזין מספרים שלמים תקינים", Toast.LENGTH_SHORT).show();
                    return;
                }
                int checkedId = rg.getCheckedRadioButtonId();
                if (checkedId == R.id.rbDec) {
                    base = 10;
                } else if (checkedId == R.id.rbBin) {
                    base = 2;
                } else if (checkedId == R.id.rbHex) {
                    base = 16;
                } else {
                    Toast.makeText(MainActivity.this, "יש לבחור בסיס להצגה", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("start", startNum);
                intent.putExtra("step", stepNum);
                intent.putExtra("base", base);
                startActivity(intent);
            }
        });




    }
}