package com.marketmaster.utils;
import java.util.regex.Pattern;

public class InputValidator {
    public static boolean isValidPrice(double price) {
        return price > 0;
    }
    
    public static boolean isValidId(String id) {
        return Pattern.matches("[A-Z0-9]+", id);
    }
}