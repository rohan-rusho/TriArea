package com.Randomshuhan.spokenenglish;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText inputBase, inputHeight;
    private AppCompatButton btnCalculate, btnShare, btnCopy;
    private TextView textResult, textResultPlaceholder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputBase = findViewById(R.id.inputBase);
        inputHeight = findViewById(R.id.inputHeight);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);
        textResult = findViewById(R.id.textResult);
        textResultPlaceholder = findViewById(R.id.textResultPlaceholder);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String baseStr = inputBase.getText().toString().trim();
                String heightStr = inputHeight.getText().toString().trim();

                if (TextUtils.isEmpty(baseStr) || TextUtils.isEmpty(heightStr)) {
                    textResult.setText("");
                    textResultPlaceholder.setText("Please enter both base and height");
                    hideActionButtons();
                    return;
                }
                try {
                    double base = Double.parseDouble(baseStr);
                    double height = Double.parseDouble(heightStr);

                    double area = 0.5 * base * height;
                    String resultText = (area == Math.floor(area) && !Double.isInfinite(area)) ?
                            String.format("%.0f", area) : String.format("%.8f", area);

                    textResult.setText(resultText);
                    textResultPlaceholder.setText("Area:");
                    showActionButtons();
                } catch (NumberFormatException e) {
                    textResult.setText("");
                    textResultPlaceholder.setText("Invalid input");
                    hideActionButtons();
                }
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String result = textResult.getText().toString();
                if (!TextUtils.isEmpty(result)) {
                    ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                    ClipData clip = ClipData.newPlainText("Triangle Area", result);
                    clipboard.setPrimaryClip(clip);
                    Toast.makeText(MainActivity.this, "Copied to clipboard", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String result = textResult.getText().toString();
                String baseStr = inputBase.getText().toString().trim();
                String heightStr = inputHeight.getText().toString().trim();
                if (!TextUtils.isEmpty(result) && !TextUtils.isEmpty(baseStr) && !TextUtils.isEmpty(heightStr)) {
                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("text/plain");
                    shareIntent.putExtra(Intent.EXTRA_TEXT, "TriArea: Base = " + baseStr + ", Height = " + heightStr + " → Area = " + result);
                    startActivity(Intent.createChooser(shareIntent, "Share using"));
                }
            }
        });

        hideActionButtons();
    }

    private void showActionButtons() {
        btnShare.setVisibility(View.VISIBLE);
        btnCopy.setVisibility(View.VISIBLE);
    }

    private void hideActionButtons() {
        btnShare.setVisibility(View.GONE);
        btnCopy.setVisibility(View.GONE);
    }
}