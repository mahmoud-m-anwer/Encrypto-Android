package com.example.encrypto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Activity2_Caesar extends AppCompatActivity {
    private Button back;
    private Button breaking;
    private Button encryption;
    private Button decryption;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activity2_caesar);
        decryption = findViewById(R.id.Decryption);
        decryption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openDecryptionActivity();
            }
        });
        back = findViewById(R.id.back1);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openMainActivity();
            }
        });

        breaking = findViewById(R.id.Breaking);
        breaking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openBreakingActivity();
            }
        });

        encryption = findViewById(R.id.Encryption);
        encryption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openEncryptionActivity();
            }
        });
    }

    @Override
    public void onBackPressed() {
        openMainActivity();
    }

    private void openMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    private void openBreakingActivity() {
        Intent intent = new Intent(this, breaking_Casear.class);
        startActivity(intent);
    }

    private void openEncryptionActivity() {
        Intent intent = new Intent(this, Caesar_encryption.class);
        startActivity(intent);
    }

    private void openDecryptionActivity() {
        Intent intent = new Intent(this, Caesar_Decryption.class);
        startActivity(intent);
    }
}
