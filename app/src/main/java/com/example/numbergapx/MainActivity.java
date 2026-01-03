package com.example.numbergapx;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextA, editTextB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextA = findViewById(R.id.editTextA);
        editTextB = findViewById(R.id.editTextB);
        btnCalculate = findViewById(R.id.btnCalculateNumberGap);
        btnCopy = findViewById(R.id.btnCopyNumberGap);
        btnShare = findViewById(R.id.btnShareNumberGap);
        btnReset = findViewById(R.id.btnResetNumberGap);
        resultCard = findViewById(R.id.resultCardNumberGapX);
        textResult = findViewById(R.id.textNumberGapResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateNumberGap());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateNumberGap() {
        String aStr = editTextA.getText().toString().trim();
        String bStr = editTextB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        double a, b;
        try {
            a = Double.parseDouble(aStr.replaceAll("[^0-9.\\-]", ""));
            b = Double.parseDouble(bStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        double diff = Math.abs(a - b);
        String direction;
        if (a > b) {
            direction = "A > B";
        } else if (a < b) {
            direction = "A < B";
        } else {
            direction = "A = B";
        }

        DecimalFormat df = new DecimalFormat("#.######");
        resultText = "Difference = " + df.format(diff) + "\nGap direction: " + direction;
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("NumberGapX Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextA.setText("");
        editTextB.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}