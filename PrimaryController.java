package com.example;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class PrimaryController {
    double number = 0.;
    String num = "";
    String action = "";
    Calcu calc = new Calcu();

    @FXML
    private Label display;

    public void button0(ActionEvent actionEvent) {
        num += "0";
        display.setText(num);
    }

    public void button1(ActionEvent actionEvent) {
        num += "1";
        display.setText(num);
    }

    public void button2(ActionEvent actionEvent) {
        num += "2";
        display.setText(num);
    }

    public void button3(ActionEvent actionEvent) {
        num += "3";
        display.setText(num);
    }

    public void button4(ActionEvent actionEvent) {
        num += "4";
        display.setText(num);
    }

    public void button5(ActionEvent actionEvent) {
        num += "5";
        display.setText(num);
    }
     public void button6(ActionEvent actionEvent) {
        num += "6";
        display.setText(num);
    }
     public void button7(ActionEvent actionEvent) {
        num += "7";
        display.setText(num);
    }
     public void button8(ActionEvent actionEvent) {
        num += "8";
        display.setText(num);
    }
     public void button9(ActionEvent actionEvent) {
        num += "9";
        display.setText(num);
    }

    private void selectOperation(String operation) {
        number = Double.parseDouble(num);
        num = "";
        action = operation;
        display.setText(num);
    }

    public void btnAdd(ActionEvent actionEvent) {
        selectOperation("+");
    }

    public void btnSubtract(ActionEvent actionEvent) {
        selectOperation("-");
    }

    public void btnMultiplication(ActionEvent actionEvent) {
        selectOperation("*");
    }

    public void btnDivision(ActionEvent actionEvent) {
        selectOperation("/");
    }

    public void btnModulus(ActionEvent actionEvent) {
        selectOperation("%");
    }

    public void buttonEqualsPressed(ActionEvent actionEvent) {
        double number2 = Double.parseDouble(num);
        calc = new Calcu();
        calc.Addition(number);
        switch (action) {
            case "+": 
                calc.Addition(number2);
                break;
            case "-":
                calc.Subtraction(number2);
                break;
            case "*":
                calc.Multiplication(number2);
                break;
            case "/":
                calc.Division(number2);
                break;
            case "%":
                calc.Modulus(number2);
                break;
        }

        double result = calc.Total();
        display.setText(Double.toString(result));

        num = Double.toString(result);
        action = "";
    }

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
}
