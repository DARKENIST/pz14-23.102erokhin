package com.example.pz_14_23102erokhin;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView tvResult;
    private String currentNumber = "";
    private String expression = "";
    private String lastOperator = "";
    private double result = 0;
    private boolean isNewOperation = true;
    private boolean isError = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);

        int[] buttonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
                R.id.btnDot, R.id.btnClear, R.id.btnSign, R.id.btnPercent,
                R.id.btnDivide, R.id.btnMultiply, R.id.btnSubtract, R.id.btnAdd,
                R.id.btnEquals
        };

        for (int id : buttonIds) {
            findViewById(id).setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {
        if (isError) {
            clearAll();
        }

        int id = v.getId();
        if (id == R.id.btn0) addNumber("0");
        else if (id == R.id.btn1) addNumber("1");
        else if (id == R.id.btn2) addNumber("2");
        else if (id == R.id.btn3) addNumber("3");
        else if (id == R.id.btn4) addNumber("4");
        else if (id == R.id.btn5) addNumber("5");
        else if (id == R.id.btn6) addNumber("6");
        else if (id == R.id.btn7) addNumber("7");
        else if (id == R.id.btn8) addNumber("8");
        else if (id == R.id.btn9) addNumber("9");
        else if (id == R.id.btnDot) addDot();
        else if (id == R.id.btnClear) clearAll();
        else if (id == R.id.btnSign) changeSign();
        else if (id == R.id.btnPercent) calculatePercentage();
        else if (id == R.id.btnDivide) setOperator("÷");
        else if (id == R.id.btnMultiply) setOperator("×");
        else if (id == R.id.btnSubtract) setOperator("-");
        else if (id == R.id.btnAdd) setOperator("+");
        else if (id == R.id.btnEquals) calculateResult();

        updateDisplay();
    }

    private void addNumber(String num) {
        if (isNewOperation) {
            currentNumber = "";
            isNewOperation = false;
        }
        if (currentNumber.length() < 15) {
            currentNumber += num;
        }
    }

    private void addDot() {
        if (isNewOperation) {
            currentNumber = "0";
            isNewOperation = false;
        }
        if (!currentNumber.contains(".")) {
            currentNumber += ".";
        }
    }

    private void clearAll() {
        currentNumber = "";
        expression = "";
        lastOperator = "";
        result = 0;
        isNewOperation = true;
        isError = false;
        tvResult.setText("0");
    }

    private void changeSign() {
        if (currentNumber.isEmpty()) return;
        if (currentNumber.startsWith("-")) {
            currentNumber = currentNumber.substring(1);
        } else {
            currentNumber = "-" + currentNumber;
        }
    }

    private void calculatePercentage() {
        if (currentNumber.isEmpty()) return;
        double value = Double.parseDouble(currentNumber);
        value = value / 100;
        currentNumber = formatNumber(value);
        isNewOperation = true;
    }

    private void setOperator(String operator) {
        if (currentNumber.isEmpty()) return;

        if (!lastOperator.isEmpty() && !isNewOperation) {
            calculateResult();
        }

        lastOperator = operator;
        result = Double.parseDouble(currentNumber);
        isNewOperation = true;
    }

    private void calculateResult() {
        if (lastOperator.isEmpty() || currentNumber.isEmpty()) return;

        double secondNumber = Double.parseDouble(currentNumber);
        double calculationResult = 0;

        switch (lastOperator) {
            case "+":
                calculationResult = result + secondNumber;
                break;
            case "-":
                calculationResult = result - secondNumber;
                break;
            case "×":
                calculationResult = result * secondNumber;
                break;
            case "÷":
                if (secondNumber == 0) {
                    tvResult.setText("Ошибка");
                    isError = true;
                    return;
                }
                calculationResult = result / secondNumber;
                break;
        }

        String formattedResult = formatNumber(calculationResult);
        tvResult.setText(formattedResult);

        currentNumber = formattedResult;
        result = calculationResult;
        lastOperator = "";
        isNewOperation = true;
    }

    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        }
        String formatted = String.format("%.10f", number);
        formatted = formatted.replaceAll("0*$", "");
        formatted = formatted.replaceAll("\\.$", "");
        return formatted;
    }

    private void updateDisplay() {
        if (currentNumber.isEmpty()) {
            tvResult.setText("0");
        } else {
            tvResult.setText(currentNumber);
        }
    }
}