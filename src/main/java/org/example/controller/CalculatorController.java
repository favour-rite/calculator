package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CalculatorController {

    @GetMapping("/")
    public String showForm() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculateLogic( double number1, double number2, String operator, Model model) {
        String result;
        try {
            switch (operator) {
                case "+": result = String.valueOf(number1 + number2); break;
                case "-": result = String.valueOf(number1 - number2); break;
                case "*": result = String.valueOf(number1 * number2); break;
                case "/":
                    if (number1 == 0) {
                        result = "Error: Cannot divide by zero";
                    } else {
                        result = String.valueOf(number1 / number2);
                    }
                    break;
                default: result = "Invalid operator";
            }
        } catch (Exception e) {
            result = "Error: " + e.getMessage();
        }
        model.addAttribute("result", result);
        return "index";

    }
}
