package com.example.SpringLearningProject.util;

public class Utility {

    public static String genRandomString(int length) {
        String input = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "0123456789" + "abcdefghijklmnopqrstuvxyz";
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = (int) (input.length() * Math.random());
            sb.append(input.charAt(index));
        }
        return sb.toString();
    }
}
