package com.example.qest13;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;







        public class SecondActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {

            ListView lv;
            TextView tv;
            Button btnBack;
            int[] values = new int[20];
            String[] display = new String[20];

            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_second);

                lv = findViewById(R.id.ListView);
                tv = findViewById(R.id.textView);
                btnBack = findViewById(R.id.button);

                int start = getIntent().getIntExtra("start", 0);
                int step = getIntent().getIntExtra("step", 1);
                int base = getIntent().getIntExtra("base", 10);

                for (int z = 0; z < 20; z++) {
                    values[z] = start + z * step;

                    if (base == 2) {
                        display[z] = Integer.toBinaryString(values[z]);
                    } else if (base == 16) {
                        display[z] = Integer.toHexString(values[z]).toUpperCase();
                    } else {
                        display[z] = String.valueOf(values[z]);
                    }
                }

                lv.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
                lv.setOnItemClickListener(this);
                ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, display);
                lv.setAdapter(adapter);

                btnBack.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        finish();
                    }
                });
            }

            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                int num = values[i];
                String bin = Integer.toBinaryString(num);
                String hex = Integer.toHexString(num).toUpperCase();
                String parity;
                if (num % 2 == 0) {
                    parity = "זוגי";
                } else {
                    parity = "אי-זוגי";
                }
                int ones = Integer.bitCount(num);

                String info = "DEC: " + num
                        + "\nBIN: " + bin
                        + "\nHEX: " + hex
                        + "\nסוג: " + parity
                        + "\nביטים דולקים (1): " + ones;
                tv.setText(info);
            }
        }




