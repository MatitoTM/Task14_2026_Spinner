package com.example.task14_2026_spinner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

/**
 * המסך השני של האפליקציה.
 * מציג ב-Spinner את 20 האיברים הראשונים של הסדרה החשבונית בבסיס שנבחר,
 * ומאפשר לבחור כל איבר להצגת "תעודת הזהות" המלאה שלו (DEC, BIN, HEX, זוגיות וביטים דולקים).
 */
public class SecondActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    Spinner spSeries;
    TextView tvNumberId;

    private int[] decimalValues = new int[20];
    private ArrayList<String> displayList = new ArrayList<>();

    /**
     * מתודת אתחול של המסך השני.
     * קולטת את הנתונים שהועברו מהמסך הראשון, מחשבת את 20 האיברים הראשונים של הסדרה
     * ומחברת אותם אל ה-Spinner באמצעות ArrayAdapter.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        spSeries = findViewById(R.id.spSeries);
        tvNumberId = findViewById(R.id.tvNumberId);

        spSeries.setOnItemSelectedListener(this);

        Intent gi = getIntent();
        int startNum = gi.getIntExtra("START_NUM", 0);
        int step = gi.getIntExtra("STEP", 1);
        int base = gi.getIntExtra("BASE", 10);


        for (int i = 0; i < 20; i++) {
            int currentVal = startNum + (i * step);
            decimalValues[i] = currentVal;

            String formattedVal = Integer.toString(currentVal, base);
            displayList.add(formattedVal);
        }

        ArrayAdapter<String> adp = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1, displayList);
        spSeries.setAdapter(adp);
    }

    /**
     * מופעלת כאשר נבחר איבר מתוך רשימת ה-Spinner.
     * שולפת את הערך העשרוני המקורי של האיבר הנבחר, מחשבת את הייצוגים שלו בשלושת הבסיסים,
     * בודקת את זוגיותו ואת מספר הביטים הדולקים (1), ומציגה את הנתונים ב-TextView.
     *
     * @param adapterView רכיב ה-AdapterView שבו התבצעה הבחירה (ה-Spinner).
     * @param view        התצוגה הספציפית שנלחצה בתוך ה-Spinner.
     * @param pos         המיקום (האינדקס) של האיבר שנבחר ברשימה.
     * @param l           המזהה הייחודי (Row ID) של השורה שנבחרה.
     */
    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int pos, long l) {
        int num = decimalValues[pos];
        String decStr = String.valueOf(num);
        String binStr = Integer.toBinaryString(num);
        String hexStr = Integer.toHexString(num);
        String parity;
        if (num % 2 == 0) {
            parity = "זוגי";
        }
        else {
            parity = "אי זוגי";
        }


        int activeBits = Integer.bitCount(num);

        String idCard = "תעודת זהות למספר:\n" +
                "• עשרוני (DEC): " + decStr + "\n" +
                "• בינארי (BIN): " + binStr + "\n" +
                "• הקסדצימלי (HEX): " + hexStr + "\n" +
                "• זוגיות: " + parity + "\n" +
                "• מספר ביטים דולקים (1): " + activeBits;

        tvNumberId.setText(idCard);
    }
    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    /**
     * מטפלת בלחיצה על כפתור "חזור למסך הראשי".
     * סוגרת את המסך הנוכחי ומחזירה את המשתמש אל {@link MainActivity}.
     */
    public void onClick(View view) {
        finish();
    }
}