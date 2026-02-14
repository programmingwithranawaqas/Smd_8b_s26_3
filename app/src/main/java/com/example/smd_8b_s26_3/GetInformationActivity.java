package com.example.smd_8b_s26_3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GetInformationActivity extends AppCompatActivity {
    Button btnCancel, btnSubmit;
    EditText etSecondName, etPhone, etAddress, etUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_get_information);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        btnCancel.setOnClickListener((v)->{
            setResult(RESULT_CANCELED);
            finish();
        });
        btnSubmit.setOnClickListener((v)->{
            Intent intent = new Intent();


            String secondName = etSecondName.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String url = etUrl.getText().toString().trim();

            if(secondName.isEmpty() || address.isEmpty() || phone.isEmpty() || url.isEmpty())
            {
                Toast.makeText(this, "Something is empty.", Toast.LENGTH_SHORT).show();
                return;
            }

            intent.putExtra(KeyUtils.KEY_SECONDNAME, secondName);
            intent.putExtra(KeyUtils.KEY_ADDRESS, address);
            intent.putExtra(KeyUtils.KEY_URL, url);
            intent.putExtra(KeyUtils.KEY_PHONE, phone);
            setResult(RESULT_OK, intent);
            finish();

        });
    }

    private void init()
    {
        btnCancel = findViewById(R.id.btnCancel);
        btnSubmit = findViewById(R.id.btnSubmit);
        etAddress = findViewById(R.id.etAddress);
        etPhone = findViewById(R.id.etPhone);
        etUrl = findViewById(R.id.etUrl);
        etSecondName = findViewById(R.id.etSecondName);
    }
}