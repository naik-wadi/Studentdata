package com.example.studentdata;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView textView = new TextView(this);
        textView.setTextSize(18);

        String info = "Student Information:\n\n" +
                "First Name: " + getIntent().getStringExtra("firstName") + "\n" +
                "Middle Name: " + getIntent().getStringExtra("middleName") + "\n" +
                "Last Name: " + getIntent().getStringExtra("lastName") + "\n" +
                "Date of Birth: " + getIntent().getStringExtra("dob") + "\n" +
                "Address: " + getIntent().getStringExtra("address") + "\n" +
                "Email ID: " + getIntent().getStringExtra("email");

        textView.setText(info);
        setContentView(textView);
    }
}
