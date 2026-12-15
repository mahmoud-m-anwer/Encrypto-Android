    package com.example.encrypto;

    import androidx.appcompat.app.AppCompatActivity;
    import android.os.Bundle;
    import android.view.View;
    import android.widget.Button;
    import android.widget.EditText;
    import android.widget.TextView;

    public class Vigenere_Encryption extends AppCompatActivity {
        private EditText inputEditText;
        private EditText keyEditText;
        private Button decryptButton;
        private EditText resultEditText;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_vigenere_encryption);

            inputEditText = findViewById(R.id.inputEditText);
            keyEditText = findViewById(R.id.keyEditText);
            decryptButton = findViewById(R.id.encryptButton);
            resultEditText = findViewById(R.id.resultEditText);

            decryptButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String input = inputEditText.getText().toString();
                    String keyString = keyEditText.getText().toString();
                    if (input.isEmpty()) {
                        resultEditText.setText("Input field is empty");
                        return;
                    }
                    if (keyString.isEmpty()) {
                        resultEditText.setText("Key field is empty");
                        return;
                    }
                    String result = "";
                    int key_index = 0;
                    while (true) {
                        char[] mylist = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

                        String sentence = input.toUpperCase();
                        String key = keyString.toUpperCase();

                        int[] keyList = new int[key.length()];

                        for (int i = 0; i < key.length(); i++) {
                            if (key.charAt(i) < 'A' || key.charAt(i) > 'Z') {
                                resultEditText.setText("Key should contain only alphabets");
                                return;
                            }
                            int num = key.charAt(i) - 'A';
                            keyList[i] = num;
                        }

                        if (keyList.length == 0) {
                            resultEditText.setText("The key is empty.");
                            break;
                        }

                        int keyListLength = keyList.length;
                        for (int i2 = 0; i2 < sentence.length(); i2++) {
                            char c = sentence.charAt(i2);
                            if (c < 'A' || c > 'Z') {
                                if (c == ' ') {
                                    result += " ";
                                    continue;
                                }
                                continue;

                            }
                            int num2 = c - 'A';

                            int shift = keyList[key_index];

                            int result_index = (num2 + shift) % 26;
                            result += mylist[result_index];
                            key_index = (key_index + 1) % keyListLength;
                        }
                        break;
                    }
                    resultEditText.setText(result);
                }
            });


        }
}