package com.example.table;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button button;
    TextView text;
    EditText n;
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
        Toast.makeText(this, "Good Morning!", Toast.LENGTH_SHORT).show();
        text = findViewById(R.id.text);
        n = findViewById(R.id.n);
        button = findViewById(R.id.button);
        button.setOnClickListener(View -> {
            try {
                int num = Integer.parseInt(n.getText().toString());
                StringBuilder table = new StringBuilder();
                for(int i = 1; i < 11; i++) {
                    table.append(num).append(" * ").append(i).append(" = ").append(num * i).append("\n");
                }
                text.setText(table.toString());
            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this, "Please enter a valid number", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
