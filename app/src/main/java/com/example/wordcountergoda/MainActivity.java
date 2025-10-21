package com.example.wordcountergoda;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {
    EditText inpUserInput;
    Spinner spChoice;
    Button btnCount;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        inpUserInput = findViewById(R.id.inpUserInput);
        spChoice = findViewById(R.id.spChoice);
        btnCount = findViewById(R.id.btnCount);
        txtResult = findViewById(R.id.txtResult);

        Spinner spChoice = findViewById(R.id.spChoice);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.optionsArray,
                android.R.layout.simple_spinner_item
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spChoice.setAdapter(adapter);

        Button btnCount = findViewById(R.id.btnCount);
        btnCount.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                Counter counter = new Counter();
                inpUserInput = findViewById(R.id.inpUserInput);
                txtResult = findViewById(R.id.txtResult);

                if (inpUserInput.getText().toString().trim().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Įveskite tekstą!", Toast.LENGTH_SHORT).show();
                } else {
                    if (spChoice.getSelectedItem().toString().equals("Žodžiai")) {
                        int wordCount = counter.countWords(inpUserInput.getText().toString());
                        txtResult.setText(String.valueOf(wordCount));
                    }
                    else {
                        int charCount = counter.countChars(inpUserInput.getText().toString());
                        txtResult.setText(String.valueOf(charCount));
                    }
                }
            }
        });
    }
}