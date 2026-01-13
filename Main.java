package honestcalculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        while(true) {
            System.out.println(Messages.ASK_INPUT);
            String command = scanner.nextLine();
            String[] parts = command.split(" ");
            String x = parts[0];
            String oper = parts[1];
            String y = parts[2];

            if (!x.matches("\\d+(\\.\\d+)?|M")
                    || !y.matches("\\d+(\\.\\d+)?|M")) {
                print(Messages.ERROR_1);
                continue;
            }
            if (!oper.matches("[-+*/]")) {
                print(Messages.ERROR_2);
                continue;
            }
            if (oper.equals("/") && y.equals("0")) {
                print(Messages.DIV_BY_ZERO);
                continue;
            }

            double a = (x.equals("M")) ? calc.getMemory() : Double.parseDouble(parts[0]);
            double b = (y.equals("M")) ? calc.getMemory() : Double.parseDouble(parts[2]);
            double res = 0;

            check(a, b, oper);

            switch (oper) {
                case "+" -> res = calc.sum(a, b);
                case "-" -> res = calc.sub(a, b);
                case "*" -> res = calc.mul(a, b);
                case "/" -> res = calc.div(a, b);
            }
            print(res);

            print(Messages.ASK_STORE);
            String answer = scanner.nextLine().trim();
            if (answer.equals("y")) {

                if (isOneDigit(res)) {
                    print(Messages.ONE_DIGIT);
                    if (scanner.nextLine().equals("y")) {
                        print(Messages.ONE_DIGIT_2);
                        if (scanner.nextLine().equals("y")) {
                            print(Messages.LAST_CHANCE);
                            if (scanner.nextLine().equals("y")) {
                                calc.setMemory(res);
                            }
                        }
                    }
                } else {
                    calc.setMemory(res);
                }
            }
            print(Messages.ASK_CONTINUE);
            if (scanner.nextLine().equals("y")) continue;
            break;
        }
    }

    public static void print(double result) {
        System.out.println(result);
    }

    public static void print(Messages msg) {
        System.out.println(msg);
    }

    public static boolean isOneDigit(double v) {
        boolean isInteger = v == Math.floor(v);
        return v > -10 && v < 10 && isInteger;
    }

    public static void check(double a, double b, String oper) {
        String msg = "";

        if(isOneDigit(a) && isOneDigit(b)) {
            msg += Messages.LAZY_1;
        }
        if((a == 1 || b == 1) && oper.equals("*")) {
            msg += Messages.LAZY_2;
        }
        if((a == 0 || b == 0) &&
                (oper.equals("+") || oper.equals("-") || oper.equals("*"))) {
            msg += Messages.LAZY_3;
        }
        if(!msg.isEmpty()) {
            msg = "You are" + msg;
            System.out.println(msg);
        }
    }

}
