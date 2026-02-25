package com.example.lab1_bilyi_variant3;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

/**
 * ЛАБОРАТОРНА РОБОТА № 1
 * ТЕМА: ДОСЛІДЖЕННЯ РОБОТИ З ЕЛЕМЕНТАМИ КЕРУВАННЯ
 * Мета: дослідити створення простого застосунку під платформу Андроїд
 * Виконав: Білий Іван Віталійович
 * Варіант: 3
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Встановлюю зв'язок з XML-файлом розмітки
        setContentView(R.layout.activity_main);

        // Ініціалізація елементів керування інтерфейсу
        final EditText inputEditText = findViewById(R.id.inputEditText);
        final RadioGroup fontRadioGroup = findViewById(R.id.fontRadioGroup);
        final Button btnOk = findViewById(R.id.btnOk);
        final Button btnCancel = findViewById(R.id.btnCancel);
        final TextView resultTextView = findViewById(R.id.resultTextView);
        // Обробка натискання кнопки «ОК»
        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Отримує введений рядок
                String text = inputEditText.getText().toString();
                // Отримує ID обраної опції в групі радіо-батонів
                int selectedId = fontRadioGroup.getCheckedRadioButtonId();

                // перевірка: якщо не всі дані введені або обрані
                if (text.trim().isEmpty() || selectedId == -1) {
                    // Відобразити вікно, що спливає, з повідомленням завершити введення
                    Toast.makeText(MainActivity.this,
                            "заповніть всі дані!",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                // Виводить введений рядок у текстове поле
                resultTextView.setText(text);

                // Вибір шрифту згідно варіанту
                if (selectedId == R.id.radioSans) {
                    resultTextView.setTypeface(Typeface.SANS_SERIF);
                } else if (selectedId == R.id.radioSerif) {
                    resultTextView.setTypeface(Typeface.SERIF);
                } else if (selectedId == R.id.radioMonospace) {
                    resultTextView.setTypeface(Typeface.MONOSPACE);
                }
            }
        });

        // Обробка натискання кнопки «Cancel» — очищення полів
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputEditText.setText(""); // Очистити поле введення
                fontRadioGroup.clearCheck(); // Зняти вибір з радіо-кнопок
                resultTextView.setText(""); // Очистити результат
            }
        });
    }
}