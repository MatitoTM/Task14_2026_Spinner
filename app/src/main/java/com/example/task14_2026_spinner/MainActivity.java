package com.example.task14_2026_spinner;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

    /**
     * מסך הפתיחה של מחשבון בסיסי הספירה.
     * אחראי על קליטת מספר שלם התחלתי, גודל קפיצה (Step) ובחירת בסיס ספירה (עשרוני, בינארי או הקסדצימלי),
     * ביצוע בדיקת תקינות לקלט (ולידציה) והעברת הנתונים למסך השני.
     */
    public class MainActivity extends AppCompatActivity {

        EditText etStartNum, etStep;
        RadioGroup rgBase;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            etStartNum = findViewById(R.id.etStartNum);
            etStep = findViewById(R.id.etStep);
            rgBase = findViewById(R.id.rgBase);
        }

        /**
         * מטפלת בלחיצה על כפתור "הצג סדרה".
         * בודקת שהקלטים אינם ריקים וניתנים להמרה למספרים שלמים תקינים, מזהה את הבסיס שנבחר,
         * ומעבירה את הנתונים אל {@link SecondActivity} באמצעות {@link Intent}.
         */
        public void onClick(View view) {
            etStartNum.setHint("הכנס מספר שלם התחלתי");
            etStartNum.setHintTextColor(Color.parseColor("#64748B"));

            etStep.setHint("הכנס גודל קפיצה (Step)");
            etStep.setHintTextColor(Color.parseColor("#64748B"));

            String startStr = etStartNum.getText().toString();
            String stepStr = etStep.getText().toString();

            if (startStr.isEmpty()) {
                showHintError(etStartNum, "שגיאה: חובה להזין מספר התחלתי");
                return;
            }
            if (stepStr.isEmpty()) {
                showHintError(etStep, "שגיאה: חובה להזין גודל קפיצה");
                return;
            }

            if (!isValidInteger(startStr)) {
                showHintError(etStartNum, "שגיאה: מספר לא תקין");
                return;
            }
            if (!isValidInteger(stepStr)) {
                showHintError(etStep, "שגיאה: מספר לא תקין");
                return;
            }

            int startNum = Integer.parseInt(startStr);
            int step = Integer.parseInt(stepStr);

            int selectedRadioId = rgBase.getCheckedRadioButtonId();
            int base = 10;
            if (selectedRadioId == R.id.rbDec) {
                base = 10;
            } else if (selectedRadioId == R.id.rbBin) {
                base = 2;
            } else if (selectedRadioId == R.id.rbHex) {
                base = 16;
            }

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("START_NUM", startNum);
            intent.putExtra("STEP", step);
            intent.putExtra("BASE", base);
            startActivity(intent);

        }

        /**
         * בודקת האם מחרוזת נתונה מייצגת מספר שלם תקין הניתן להמרה לטיפוס {@code int}, ללא שימוש בחריגות.
         * הפעולה מוודאת שהמחרוזת אינה ריקה, מאפשרת סימן פלוס או מינוס בתו הראשון בלבד,
         * בודקת שכל שאר התווים הם ספרות, ומוודאת שהערך אינו חורג מגבולות הטווח של {@link Integer}.
         *
         * @return {@code true} אם המחרוזת מייצגת מספר שלם תקין בטווח של {@code int}; אחרת {@code false}.
         */
        private boolean isValidInteger(String str) {
            if (str == null || str.isEmpty()) {
                return false;
            }

            int startIndex = 0;
            if (str.charAt(0) == '-' || str.charAt(0) == '+') {
                if (str.length() == 1) {
                    return false;
                }
                startIndex = 1;
            }

            for (int i = startIndex; i < str.length(); i++) {
                if (!Character.isDigit(str.charAt(i))) {
                    return false;
                }
            }

            if (str.length() - startIndex > 10) {
                return false;
            }
            long value = Long.parseLong(str);
            return value >= Integer.MIN_VALUE && value <= Integer.MAX_VALUE;
        }

        private void showHintError(EditText editText, String errorMessage) {
            editText.setText("");
            editText.setHint(errorMessage);
            editText.setHintTextColor(Color.RED);
        }

        /**
         * מופעלת בכל פעם שהמסך חוזר לחזית (למשל בחזרה מהמסך השני).
         * מאפסת את הודעות השגיאה והצבעים של שדות הקלט למצבם המקורי.
         */
        protected void onResume() {
            super.onResume();

            etStartNum.setHint("הכנס מספר שלם התחלתי");
            etStartNum.setHintTextColor(Color.parseColor("#64748B"));
            etStartNum.setText("");

            etStep.setHint("הכנס גודל קפיצה (Step)");
            etStep.setHintTextColor(Color.parseColor("#64748B"));
            etStep.setText("");
        }
}