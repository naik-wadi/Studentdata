package com.example.studentdata;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editFirstName, editMiddleName, editLastName, editDob, editAddress, editEmail;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editFirstName = findViewById(R.id.editFirstName);
        editMiddleName = findViewById(R.id.editMiddleName);
        editLastName = findViewById(R.id.editLastName);
        editDob = findViewById(R.id.editDob);
        editAddress = findViewById(R.id.editAddress);
        editEmail = findViewById(R.id.editEmail);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);

                intent.putExtra("firstName", editFirstName.getText().toString());
                intent.putExtra("middleName", editMiddleName.getText().toString());
                intent.putExtra("lastName", editLastName.getText().toString());
                intent.putExtra("dob", editDob.getText().toString());
                intent.putExtra("address", editAddress.getText().toString());
                intent.putExtra("email", editEmail.getText().toString());

                startActivity(intent);
            }
        });
    }
}
