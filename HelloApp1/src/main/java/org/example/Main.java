package org.example;
public class Main {
    public static void main(String[] args) {
        StringBuilder nameBuilder = new StringBuilder();
        for (String name : args) {
            nameBuilder.append(name).append(", ");
        }
        String finalNames = "hansika";
        if (nameBuilder.length() > 0) {
            finalNames = nameBuilder.substring(0, nameBuilder.length() - 2);
        }
        if (!finalNames.isEmpty()) {
            System.out.println("Hello " + finalNames + "!");
        } else {
            System.out.println("No names provided.");
        }
    }
}

