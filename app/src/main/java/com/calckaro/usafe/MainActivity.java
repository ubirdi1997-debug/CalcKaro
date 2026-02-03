package com.calckaro.usafe;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private TextView display;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = 0;
    private boolean isNewOperation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        // Number buttons
        setNumberButtonListener(R.id.btn0, "0");
        setNumberButtonListener(R.id.btn1, "1");
        setNumberButtonListener(R.id.btn2, "2");
        setNumberButtonListener(R.id.btn3, "3");
        setNumberButtonListener(R.id.btn4, "4");
        setNumberButtonListener(R.id.btn5, "5");
        setNumberButtonListener(R.id.btn6, "6");
        setNumberButtonListener(R.id.btn7, "7");
        setNumberButtonListener(R.id.btn8, "8");
        setNumberButtonListener(R.id.btn9, "9");
        setNumberButtonListener(R.id.btnDecimal, ".");

        // Operator buttons
        setOperatorButtonListener(R.id.btnAdd, "+");
        setOperatorButtonListener(R.id.btnSubtract, "-");
        setOperatorButtonListener(R.id.btnMultiply, "×");
        setOperatorButtonListener(R.id.btnDivide, "÷");

        // Clear button
        MaterialButton btnClear = findViewById(R.id.btnClear);
        btnClear.setOnClickListener(v -> {
            currentInput = "";
            operator = "";
            firstValue = 0;
            isNewOperation = true;
            display.setText("0");
        });

        // Equals button
        MaterialButton btnEquals = findViewById(R.id.btnEquals);
        btnEquals.setOnClickListener(v -> {
            if (!operator.isEmpty() && !currentInput.isEmpty()) {
                double secondValue = Double.parseDouble(currentInput);
                double result = performOperation(firstValue, secondValue, operator);
                display.setText(formatResult(result));
                currentInput = String.valueOf(result);
                operator = "";
                isNewOperation = true;
            }
        });
    }

    private void setNumberButtonListener(int buttonId, String number) {
        MaterialButton button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            if (isNewOperation) {
                currentInput = "";
                isNewOperation = false;
            }
            
            // Prevent multiple decimals
            if (number.equals(".") && currentInput.contains(".")) {
                return;
            }
            
            currentInput += number;
            display.setText(currentInput);
        });
    }

    private void setOperatorButtonListener(int buttonId, String op) {
        MaterialButton button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                if (!operator.isEmpty()) {
                    double secondValue = Double.parseDouble(currentInput);
                    firstValue = performOperation(firstValue, secondValue, operator);
                    display.setText(formatResult(firstValue));
                } else {
                    firstValue = Double.parseDouble(currentInput);
                }
                operator = op;
                isNewOperation = true;
            }
        });
    }

    private double performOperation(double first, double second, String op) {
        switch (op) {
            case "+":
                return first + second;
            case "-":
                return first - second;
            case "×":
                return first * second;
            case "÷":
                if (second != 0) {
                    return first / second;
                } else {
                    // Display error for division by zero
                    display.setText("Error");
                    currentInput = "";
                    operator = "";
                    firstValue = 0;
                    isNewOperation = true;
                    return 0;
                }
            default:
                return second;
        }
    }

    private String formatResult(double result) {
        // Remove unnecessary decimal places
        if (result == (long) result) {
            return String.format("%d", (long) result);
        } else {
            return String.format("%s", result);
        }
    }
}
