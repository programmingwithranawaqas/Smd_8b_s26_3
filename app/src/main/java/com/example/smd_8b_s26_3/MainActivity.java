package com.example.smd_8b_s26_3;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnDashboard, btnGetInformation;
    EditText etFirstName;
    TextView tvSecondName;
    ImageView ivCall, ivMap, ivBrowser;
    ActivityResultLauncher<Intent> getInfoLauncher;
    String name, phone, address, url;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        btnDashboard.setOnClickListener((v)->{
            String firstname = etFirstName.getText().toString().trim();

            if(TextUtils.isEmpty(firstname))
            {
                etFirstName.setError("Name can't be empty.");
                return;
            }

            Intent intent = new Intent(MainActivity.this, Dashboard.class);
            intent.putExtra(KeyUtils.KEY_FIRSTNAME, firstname);
            startActivity(intent);
            finish();

        });
        btnGetInformation.setOnClickListener((v)->{
            getInfoLauncher.launch(new Intent(MainActivity.this, GetInformationActivity.class));
        });
        ivCall.setOnClickListener((v)->{
            Intent i = new Intent(Intent.ACTION_DIAL);
            i.setData(Uri.parse("tel:"+phone));
            startActivity(i);
        });
        ivBrowser.setOnClickListener((v)->{
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });
        ivMap.setOnClickListener((v)->{
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse("google.navigation:q="+address));
            if(i.resolveActivity(getPackageManager())!=null)
            {

                startActivity(i);
            }



           // i.setPackage("com.google.maps.apps.navigation");


        });

    }
    public boolean isGoogleMapsEnabled(Context context) {
        try {
            String packageName = "com.google.android.apps.maps"; // The package name for the official Google Maps app
            PackageManager pm = context.getPackageManager();
            ApplicationInfo appInfo = pm.getApplicationInfo(packageName, 0);
            return appInfo.enabled;
        } catch (PackageManager.NameNotFoundException e) {
            // Google Maps app is not installed
            return false;
        }
    }

    private void init()
    {
        btnDashboard = findViewById(R.id.btnDashboard);
        etFirstName = findViewById(R.id.etFirstname);
        tvSecondName = findViewById(R.id.tvSecondName);
        ivBrowser = findViewById(R.id.ivBrowser);
        ivCall = findViewById(R.id.ivCall);
        ivMap = findViewById(R.id.ivMap);
        btnGetInformation = findViewById(R.id.btnGetInformation);

        toggleVisibility(0);
        getInfoLauncher =
                registerForActivityResult(
                        new ActivityResultContracts.StartActivityForResult(),
                        (result)->{
                            if(result.getResultCode() == RESULT_CANCELED)
                            {
                                Toast.makeText(this, "Give the information to proceed", Toast.LENGTH_SHORT).show();
                                return;
                            }

                            if(result.getResultCode() == RESULT_OK && result.getData()!=null)
                            {
                                Intent data = result.getData();
                                url = data.getStringExtra(KeyUtils.KEY_URL);
                                name = data.getStringExtra(KeyUtils.KEY_SECONDNAME);
                                phone = data.getStringExtra(KeyUtils.KEY_PHONE);
                                address = data.getStringExtra(KeyUtils.KEY_ADDRESS);
                                tvSecondName.setText(name);
                                toggleVisibility(1);
                            }
                        }
                );
    }

    private void toggleVisibility(int i) {
        if(i == 0)
        {
            tvSecondName.setVisibility(GONE);
            ivMap.setVisibility(GONE);
            ivBrowser.setVisibility(GONE);
            ivCall.setVisibility(GONE);
        }
        else
        {
            tvSecondName.setVisibility(VISIBLE);
            ivMap.setVisibility(VISIBLE);
            ivBrowser.setVisibility(VISIBLE);
            ivCall.setVisibility(VISIBLE);
            btnGetInformation.setVisibility(GONE);
        }
    }
}