package com.example.simplegame;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;
import android.widget.LinearLayout;
import android.graphics.Color;
public class GameActivity extends AppCompatActivity {

    ImageView imagevBack;

    TextView txtv_FirstNumber;
    TextView txtv_SecondNumber;
    TextView txtv_Operation;
    TextView txtv_CorrectOrWrong;

    EditText etAnswer;

    Button btn_CheckAnswer;
    Button btn_ChangeEquation;

    Random random = new Random();

    int num1;
    int num2;
    int correctAnswer;
    String level;

    String language;

    TextView txtv_WriteAnswer;
    TextView txtv_Result;

    LinearLayout equationLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        equationLayout = findViewById(R.id.equationLayout);
        txtv_WriteAnswer = findViewById(R.id.txtv_WriteAnswer);
        txtv_Result = findViewById(R.id.txtv_Result);
        
        SharedPreferences prefs =  getSharedPreferences("GamePrefs", MODE_PRIVATE);
        language = prefs.getString("language", "English");

        level = prefs.getString("level", "Easy");

        imagevBack = findViewById(R.id.imagev_Back);

        txtv_FirstNumber = findViewById(R.id.txtv_FirstNumber);
        txtv_SecondNumber = findViewById(R.id.txtv_SecondNumber);
        txtv_Operation = findViewById(R.id.txtv_Operation);
        txtv_CorrectOrWrong = findViewById(R.id.txtv_CorrectOrWrong);

        etAnswer = findViewById(R.id.etAnswer);

        btn_CheckAnswer = findViewById(R.id.btn_CheckAnswer);
        btn_ChangeEquation = findViewById(R.id.btn_ChangeEquation);
        applyLanguage();

        generateEquation();


        imagevBack.setOnClickListener(v -> finish());


        btn_CheckAnswer.setOnClickListener(v -> {

            String answer = etAnswer.getText().toString();

            if (answer.isEmpty()) {
                if(language.equals("العربية")) {
                    txtv_CorrectOrWrong.setText("أدخل الإجابة");
                } else {
                    txtv_CorrectOrWrong.setText("Enter Answer");
                }
                txtv_CorrectOrWrong.setTextColor(Color.WHITE);
                return;
            }

            int userAnswer = Integer.parseInt(answer);

            if (userAnswer == correctAnswer) {
                if(language.equals("العربية")) {
                    txtv_CorrectOrWrong.setText("صحيح ✔");
                } else {
                    txtv_CorrectOrWrong.setText("Correct ✔");
                }
                txtv_CorrectOrWrong.setTextColor(Color.GREEN);
            } else {
                if(language.equals("العربية")) {
                    txtv_CorrectOrWrong.setText("خطأ ✘");
                } else {
                    txtv_CorrectOrWrong.setText("Wrong ✘");
                }
                txtv_CorrectOrWrong.setTextColor(Color.RED);
            }
        });


        btn_ChangeEquation.setOnClickListener(v -> {
            generateEquation();
        });
    }

    private void generateEquation() {
        
        if(level.equals("Easy")) {

            num1 = random.nextInt(10) + 1;
            num2 = random.nextInt(10) + 1;

        }
        else if(level.equals("Medium")) {

            num1 = random.nextInt(50) + 1;
            num2 = random.nextInt(50) + 1;

        }
        else {

            num1 = random.nextInt(100) + 1;
            num2 = random.nextInt(100) + 1;
        }

        int operationType = random.nextInt(4);

        switch (operationType) {

            case 0:

                txtv_Operation.setText("+");
                correctAnswer = num1 + num2;
                break;

            case 1:

                if (num1 < num2) {

                    int temp = num1;
                    num1 = num2;
                    num2 = temp;
                }

                txtv_Operation.setText("-");
                correctAnswer = num1 - num2;
                break;

            case 2:

                txtv_Operation.setText("×");
                correctAnswer = num1 * num2;
                break;

            case 3:

                if(level.equals("Easy") || level.equals("سهل")) {

                    correctAnswer = random.nextInt(10) + 1;
                    num2 = random.nextInt(10) + 1;

                }
                else if(level.equals("Medium") || level.equals("متوسط")) {

                    correctAnswer = random.nextInt(20) + 1;
                    num2 = random.nextInt(20) + 1;

                }
                else {

                    correctAnswer = random.nextInt(30) + 1;
                    num2 = random.nextInt(30) + 1;
                }

                num1 = correctAnswer * num2;

                txtv_Operation.setText("÷");
                break;
        }

        txtv_FirstNumber.setText(String.valueOf(num1));
        txtv_SecondNumber.setText(String.valueOf(num2));

        etAnswer.setText("");
        txtv_CorrectOrWrong.setText("");
    }

    private void applyLanguage() {

        if(language.equals("العربية")) {

            getWindow().getDecorView()
                    .setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

            equationLayout.setLayoutDirection(
                    View.LAYOUT_DIRECTION_LTR);

            txtv_WriteAnswer.setText("اكتب إجابتك");
            btn_CheckAnswer.setText("تحقق من الإجابة");
            btn_ChangeEquation.setText("معادلة جديدة");
            txtv_Result.setText("النتيجة:");

            etAnswer.setHint("أدخل الإجابة");

        }
        else {

            getWindow().getDecorView()
                    .setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

            equationLayout.setLayoutDirection(
                    View.LAYOUT_DIRECTION_LTR);

            txtv_WriteAnswer.setText("Write your answer");
            btn_CheckAnswer.setText("Check Answer");
            btn_ChangeEquation.setText("Change Equation");
            txtv_Result.setText("Result:");

            etAnswer.setHint("Enter Answer");
        }
    }
}