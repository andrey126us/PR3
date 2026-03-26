package com.example.clickprocessinglab; // замените на свой пакет

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private boolean isModeA = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.number5); // ← используем новый XML-файл

        Button actionButton = findViewById(R.id.buttonAction);
        Button switchButton = findViewById(R.id.buttonSwitch);


        actionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isModeA) {
                    Toast.makeText(MainActivity.this, "Саньков А.А.", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Группа ИНС-24-1", Toast.LENGTH_SHORT).show();
                }
            }
        });


        switchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isModeA = !isModeA; // переключаем флаг
                String mode = isModeA ? "режим А (фамилия)" : "режим Б (группа)";
                Toast.makeText(MainActivity.this, "Переключено на " + mode, Toast.LENGTH_SHORT).show();
            }
        });
    }
}