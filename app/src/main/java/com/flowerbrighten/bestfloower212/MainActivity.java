package com.flowerbrighten.bestfloower212;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTemp;
    private Spinner spinnerUnit;
    private AppCompatButton btnConvert, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textAquaTempResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    private final String[] units = {"Celsius (°C)", "Fahrenheit (°F)"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTemp = findViewById(R.id.editTextTemp);
        spinnerUnit = findViewById(R.id.spinnerUnit);
        btnConvert = findViewById(R.id.btnConvertAquaTemp);
        btnCopy = findViewById(R.id.btnCopyAquaTemp);
        btnShare = findViewById(R.id.btnShareAquaTemp);
        btnReset = findViewById(R.id.btnResetAquaTemp);
        resultCard = findViewById(R.id.resultCardAquaTemp);
        textAquaTempResult = findViewById(R.id.textAquaTempResult);

        resultCard.setVisibility(View.VISIBLE);
        textAquaTempResult.setText("Converted temperature will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        // Setup spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, units);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUnit.setAdapter(adapter);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertTemperature();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void convertTemperature() {
        String tempStr = editTextTemp.getText().toString().trim();
        if (tempStr.isEmpty()) {
            Toast.makeText(this, "Please enter a temperature value.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double temp = Double.parseDouble(tempStr);
            int selected = spinnerUnit.getSelectedItemPosition();
            if (selected == 0) {
                // Celsius to Fahrenheit
                double fahr = temp * 9 / 5 + 32;
                resultText = format.format(temp) + " °C = " + format.format(fahr) + " °F";
            } else {
                // Fahrenheit to Celsius
                double cels = (temp - 32) * 5 / 9;
                resultText = format.format(temp) + " °F = " + format.format(cels) + " °C";
            }
            textAquaTempResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
            // Do not clear input on calculate
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("AquaTemp Result", resultText);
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
        editTextTemp.setText("");
        spinnerUnit.setSelection(0);
        resultText = "";
        textAquaTempResult.setText("Converted temperature will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}