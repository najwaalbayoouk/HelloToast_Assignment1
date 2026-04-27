package com.example.hellotoast; // تأكدي أن هذا السطر يشبه اللي عندك أصلاً

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private int mCount = 0;
    private TextView mShowCount;
    private Button mButtonCount;
    private Button mButtonZero;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mShowCount = findViewById(R.id.show_count);
        mButtonCount = findViewById(R.id.button_count);
        mButtonZero = findViewById(R.id.button_zero);
    }

    public void showToast(View view) {
        Toast.makeText(this, "Hello Toast!", Toast.LENGTH_SHORT).show();
    }

    public void countUp(View view) {
        mCount++;
        if (mShowCount != null) {
            mShowCount.setText(Integer.toString(mCount));
        }

        // تغيير لون زر الـ Count حسب الفردي والزوجي
        if (mCount % 2 == 0) {
            mButtonCount.setBackgroundColor(Color.BLUE); // زوجي أزرق
        } else {
            mButtonCount.setBackgroundColor(Color.GREEN); // فردي أخضر
        }

        // تلوين زر الصفر لأنه لم يعد صفراً
        mButtonZero.setBackgroundColor(Color.MAGENTA);
    }

    public void resetToZero(View view) {
        mCount = 0;
        mShowCount.setText(String.valueOf(mCount));

        // إرجاع الألوان للأصل
        mButtonCount.setBackgroundColor(Color.parseColor("#6200EE")); // اللون الأرجواني الأصلي
        mButtonZero.setBackgroundColor(Color.GRAY); // رمادي لأنه صفر
    }
}