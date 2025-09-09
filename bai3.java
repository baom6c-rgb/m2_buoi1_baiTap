import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (0-999): ");
        int num = sc.nextInt();

        if (num < 0 || num > 999) {
            System.out.println("out of ability");
            return;
        }

        System.out.println(convert(num));
    }

    public static String convert(int n) {
        if (n < 10) return oneDigit(n);
        if (n < 20) return below20(n);
        if (n < 100) return twoDigits(n);
        return threeDigits(n);
    }

    static String oneDigit(int n) {
        switch (n) {
            case 0: return "zero";
            case 1: return "one";
            case 2: return "two";
            case 3: return "three";
            case 4: return "four";
            case 5: return "five";
            case 6: return "six";
            case 7: return "seven";
            case 8: return "eight";
            case 9: return "nine";
        }
        return "";
    }

    static String below20(int n) {
        switch (n) {
            case 10: return "ten";
            case 11: return "eleven";
            case 12: return "twelve";
            case 13: return "thirteen";
            case 14: return "fourteen";
            case 15: return "fifteen";
            case 16: return "sixteen";
            case 17: return "seventeen";
            case 18: return "eighteen";
            case 19: return "nineteen";
        }
        return "";
    }

    static String twoDigits(int n) {
        int tens = n / 10, ones = n % 10;
        String t = "";
        switch (tens) {
            case 2: t = "twenty"; break;
            case 3: t = "thirty"; break;
            case 4: t = "forty"; break;
            case 5: t = "fifty"; break;
            case 6: t = "sixty"; break;
            case 7: t = "seventy"; break;
            case 8: t = "eighty"; break;
            case 9: t = "ninety"; break;
        }
        return (ones == 0) ? t : t + " " + oneDigit(ones);
    }

    static String threeDigits(int n) {
        int h = n / 100, r = n % 100;
        String result = oneDigit(h) + " hundred";
        if (r > 0) result += " and " + convert(r);
        return result;
    }
}
