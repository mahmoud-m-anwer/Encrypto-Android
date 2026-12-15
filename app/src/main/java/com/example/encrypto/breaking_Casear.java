package com.example.encrypto;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class breaking_Casear extends AppCompatActivity {
    private EditText inputField;
    private Button encryptButton;
    private EditText outputEditText;
    private List<Character> letters = new ArrayList<>(Arrays.asList(
            'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's',
            't', 'u', 'v', 'w', 'x', 'y', 'z'));
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breaking_casear);
        inputField = findViewById(R.id.inputField);
        outputEditText = findViewById(R.id.outputEditText);
        encryptButton = findViewById(R.id.breakButton);


        encryptButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String sentence = inputField.getText().toString().toLowerCase();

                if (sentence.isEmpty()) {
                    outputEditText.setText("The sentence is empty");
                    return;
                }

                outputEditText.setText("");

                for (int key = 1; key <= 26; key++) {
                    String result = "";

                    for (char c : sentence.toCharArray()) {
                        if (!Character.isLetter(c)) {
                            if (c == ' ') {
                                result += ' ';
                            }
                            continue;
                        }

                        int num = letters.indexOf(c);
                        num -= key;

                        if (num < 0) {
                            num += letters.size();
                        }

                        result += letters.get(num);
                    }

                    String output = String.format("Key (%d): %s   ", key, result);
                    outputEditText.append(output + "\n" );

                }
            }
        });
    }
}
