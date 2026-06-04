package com.example.simplegame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import android.widget.LinearLayout;
public class MainActivity extends AppCompatActivity {

    Spinner spinnerLanguage;
    RadioGroup radioLevel;

    Button btnSave;
    Button btnStartGame;

    TextView txtvLanguage;
    TextView txtvLevel;
    TextView txtvMathGame;

    RadioButton rbEasy;
    RadioButton rbMedium;
    RadioButton rbHard;

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pagegame);

        spinnerLanguage = findViewById(R.id.spinnerLanguage);
        radioLevel = findViewById(R.id.radioLevel);

        btnSave = findViewById(R.id.btnSave);
        btnStartGame = findViewById(R.id.btnStartGame);

        txtvLanguage = findViewById(R.id.txtv_Language);
        txtvLevel = findViewById(R.id.txtv_Level);
        txtvMathGame = findViewById(R.id.txtv_MathGame);

        rbEasy = findViewById(R.id.rbEasy);
        rbMedium = findViewById(R.id.rbMedium);
        rbHard = findViewById(R.id.rbHard);

        prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);

        String[] languages = {"English", "العربية"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                languages
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerLanguage.setAdapter(adapter);

        String savedLanguage =
                prefs.getString("language", "English");

        String savedLevel =
                prefs.getString("level", "Easy");

        applyLanguage(savedLanguage);

        if (savedLanguage.equals("العربية")) {
            spinnerLanguage.setSelection(1);
        } else {
            spinnerLanguage.setSelection(0);
        }

        if (savedLevel.equals("Easy")) {
            rbEasy.setChecked(true);
        } else if (savedLevel.equals("Medium")) {
            rbMedium.setChecked(true);
        } else {
            rbHard.setChecked(true);
        }

        spinnerLanguage.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        String language =
                                parent.getItemAtPosition(position).toString();

                        applyLanguage(language);
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent) {
                    }
                });

        btnSave.setOnClickListener(v -> {

            String language =
                    spinnerLanguage.getSelectedItem().toString();

            int selectedId =
                    radioLevel.getCheckedRadioButtonId();

            if (selectedId == -1) {

                if (language.equals("العربية")) {
                    Toast.makeText(
                            this,
                            "اختر مستوى",
                            Toast.LENGTH_SHORT
                    ).show();
                } else {
                    Toast.makeText(
                            this,
                            "Select level",
                            Toast.LENGTH_SHORT
                    ).show();
                }

                return;
            }

            String level;

            if(selectedId == R.id.rbEasy){
                level = "Easy";
            }
            else if(selectedId == R.id.rbMedium){
                level = "Medium";
            }
            else{
                level = "Hard";
            }

            prefs.edit()
                    .putString("language", language)
                    .putString("level", level)
                    .apply();

            if (language.equals("العربية")) {

                Toast.makeText(
                        this,
                        "تم حفظ الإعدادات بنجاح",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        this,
                        "Settings Saved Successfully",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        btnStartGame.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            GameActivity.class
                    );

            startActivity(intent);
        });
    }

    private void applyLanguage(String language) {

        LinearLayout languageLayout =
                findViewById(R.id.languageLayout);

        if (language.equals("العربية")) {

            languageLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            languageLayout.setGravity(android.view.Gravity.RIGHT);
            radioLevel.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

            txtvLanguage.setText("اللغة:");
            txtvLevel.setText("المستوى:");
            txtvMathGame.setText("لعبة الرياضيات");

            rbEasy.setText("سهل");
            rbMedium.setText("متوسط");
            rbHard.setText("صعب");

            btnSave.setText("حفظ الإعدادات");
            btnStartGame.setText("ابدأ اللعبة");

        } else {

            languageLayout.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
            languageLayout.setGravity(android.view.Gravity.LEFT);
            radioLevel.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

            txtvLanguage.setText("Language:");
            txtvLevel.setText("Level:");
            txtvMathGame.setText("Math Game");

            rbEasy.setText("Easy");
            rbMedium.setText("Medium");
            rbHard.setText("Hard");

            btnSave.setText("Save Settings");
            btnStartGame.setText("Start Game");
        }
    }
}