package com.example.imagejob;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    // Объявляем переменные для EditText
    EditText fio;
    EditText phone;
    EditText adress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим элементы по ID
        fio = findViewById(R.id.fio);
        phone = findViewById(R.id.phone);
        adress = findViewById(R.id.adress);
        Button button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Order(v);
            }
        });
    }

    // Функция для отображения диалогового окна (подсказки)
    public void AlertDialog(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle(title)
                .setMessage(message)
                .setCancelable(false)
                .setNegativeButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    // Функция для обработки нажатия на кнопку "Оформить заказ"
    public void Order(View view) {
        // Проверяем, заполнено ли поле ФИО
        if (fio.getText().length() == 0) {
            AlertDialog("Внимание", "Пожалуйста, укажите Фамилию, Имя и Отчество.");
        }
        // Проверяем, заполнено ли поле Телефон
        else if (phone.getText().length() == 0) {
            AlertDialog("Внимание", "Пожалуйста, укажите номер телефона.");
        }
        // Проверяем, заполнено ли поле Адрес доставки
        else if (adress.getText().length() == 0) {
            AlertDialog("Внимание", "Пожалуйста, укажите адрес доставки.");
        }
        // Если все поля заполнены, показываем сообщение об успешном оформлении
        else {
            AlertDialog("Уведомление", "Заказ оформлен!");
        }
    }
}