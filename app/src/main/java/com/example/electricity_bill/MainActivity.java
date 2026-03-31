package com.example.electricity_bill;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText units, phone;
    Button calcBtn;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        units = findViewById(R.id.units);
        phone = findViewById(R.id.phone);
        calcBtn = findViewById(R.id.calcBtn);
        result = findViewById(R.id.result);

        calcBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String unitStr = units.getText().toString();
                String phoneStr = phone.getText().toString();

                if (unitStr.isEmpty() || phoneStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                int unit = Integer.parseInt(unitStr);
                double bill = calculateBill(unit);

                String message = "Your Electricity Bill is ₹" + bill;

                result.setText(message);

                // Open SMS App
                openSMS(phoneStr, message);
            }
        });
    }
    private double calculateBill(int units) {
        double bill;

        if (units <= 100)
            bill = units * 1.5;
        else if (units <= 200)
            bill = (100 * 1.5) + (units - 100) * 2;
        else if (units <= 300)
            bill = (100 * 1.5) + (100 * 2) + (units - 200) * 3;
        else
            bill = (100 * 1.5) + (100 * 2) + (100 * 3) + (units - 300) * 5;

        return bill;
    }

    private void openSMS(String phoneNumber, String message) {
        try {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("smsto:" + phoneNumber));
            intent.putExtra("sms_body", message);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "SMS App not found", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }
}