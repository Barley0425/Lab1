import java.util.Scanner;

public class Lab1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Впиши сюда восьмизначное число: ");
        String userInput = scanner.nextLine();
        scanner.close();

        if (userInput.length() != 8 || !userInput.matches("\\d+")) //т.е. если их не 8 или они не цифры {
            System.out.println("Это не 8 цифр бро");
            return;
        }

        char[] ops = {'+', '-', '*', '/'};
        int gapCount = userInput.length() - 1; //7 промежутков между 8 числами
        int totalCombinations = (int) Math.pow(4, gapCount); //4^7=16384

        for (int i = 0; i < totalCombinations; i++) {
            char[] operators = new char [gapCount];
            int temp = i;

            for (int j = 0; j < gapCount; j++) {
                operators[j] = ops[temp % 4];
                temp /= 4;
            }

            String expr = buildExpression(userInput, operators);
            double result = calculate(expr);

            if (Math.abs(result - 100.0) < 0.000001) {
                System.out.println(expr + "=100");
            }
        }
    }

    private static String buildExpression(String digits, char[] operators) {
        StringBuilder expression = new StringBuilder();

        for (int i=0; i < digits.length(); i++) {
            expression.append(digits.charAt(i)); //это должно добавть новую цифру

            //а вот это вставляет операторы между
            if (i < operators.length) {
                expression.append(operators[i]);
            }
        }

        return expression.toString();
    }

    private static double calculate(String expr) {
        String[] parts = new String[15];
        int count = 0;

        StringBuilder current = new StringBuilder();
        for (char c : expr.toCharArray()) {
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                if (current.length() > 0) {
                    parts[count++] = current.toString();
                    current = new StringBuilder();
                }
                parts[count++] = String.valueOf(c);
            } else {
                current.append(c);
            }
        }
        if (current.length() > 0) {
            parts[count++] = current.toString();
        }

        //вот тут умеожене и деление
        for (int i = 0; i < count; i++) {
            if (parts[i].equals("*") || parts[i].equals("/")) {
                double left = Double.parseDouble(parts[i - 1]);
                double right = Double.parseDouble(parts[i + 1]);
                double result = parts[i].equals("*") ? left * right : left / right;

                parts[i - 1] = String.valueOf(result);
                for (int j = i; j < count - 2; j++) {
                    parts[j] = parts[j + 2];
                }
                count -= 2;
                i--;
            }
        }
        
        // а тут плюс и минус
        double result = Double.parseDouble(parts[0]);
        for (int i = 1; i < count; i += 2) {
            if (parts[i].equals("+")) {
                result += Double.parseDouble(parts[i+1]);
            } else if (parts[i].equals("-")) {
                result -= Double.parseDouble(parts[i+1]);
            }
        }

        return result;
    }
}