package com.airtamarindo.util;

public class Validador {
    public static boolean esEmailValido(String email) {
    return email != null && email.contains("@");
}
    public static boolean esTelefonoValido(String tel) {
    return tel != null && tel.replaceAll("\\D", "").length() >= 7; 
}
}
