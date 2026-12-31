package lab2;

import java.math.BigInteger;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Tasks {
    public static double pow(double x, int n) {
        if (n <= 0) throw new IllegalArgumentException("n должно быть натуральным");
        double result = 1;
        for (int i = 0; i < n; i++) {
            result *= x;
        }
        return result;
    }

    public static long gcd(long a, long b) {
        if (a < 0 || b < 0) throw new IllegalArgumentException("Отрицательное число");
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static int minDigit(long x) {
        if (x < 0) throw new IllegalArgumentException("Отрицательное число");
        if (x == 0) return 0;
        int min = 9;
        while (x > 0) {
            int digit = (int) (x % 10);
            if (digit < min) min = digit;
            x /= 10;
        }
        return min;
    }

    public static BigInteger fibb(int n) {
        if (n < 0 || n > 1000) throw new IllegalArgumentException("n от 0 до 1000");
        BigInteger a = BigInteger.ZERO;
        BigInteger b = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            BigInteger next = a.add(b);
            a = b;
            b = next;
        }
        return a;
    }

    public static String pluralizeRecords(long n) {
        if (n < 0) throw new IllegalArgumentException("Отрицательное число");
        long last = n % 10;
        long lastTwo = n % 100;
        String prefix = "В результате выполнения запроса ";
        if (last == 1 && lastTwo != 11) {
            return prefix + "была найдена " + n + " запись";
        }
        if (last >= 2 && last <= 4 && (lastTwo < 12 || lastTwo > 14)) {
            return prefix + "было найдено " + n + " записи";
        }
        return prefix + "было найдено " + n + " записей";
    }

    public static List<Map<String, Object>> getSortedArray(List<Map<String, Object>> array, String key) {
        List<Map<String, Object>> result = new ArrayList<>(array);
        for (int i = 1; i < result.size(); i++) {
            Map<String, Object> current = result.get(i);
            int j = i - 1;
            while (j >= 0 && compare(result.get(j).get(key), current.get(key)) > 0) {
                result.set(j + 1, result.get(j));
                j--;
            }
            result.set(j + 1, current);
        }
        return result;
    }

    // Числа сравниваются по величине, строки — посимвольно.
    private static int compare(Object a, Object b) {
        if (a instanceof Number && b instanceof Number) {
            return new BigDecimal(a.toString()).compareTo(new BigDecimal(b.toString()));
        }
        if (a instanceof Number) return -1;
        if (b instanceof Number) return 1;
        String left = (String) a;
        String right = (String) b;
        int i = 0;
        while (i < left.length() && i < right.length()) {
            if (left.charAt(i) != right.charAt(i)) {
                return left.charAt(i) - right.charAt(i);
            }
            i++;
        }
        return left.length() - right.length();
    }

    private static final String LOWER = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String UPPER = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";

    public static String cesar(String str, int shift, String action) {
        shift %= 33;
        if ("decode".equals(action)) shift = -shift;
        else if (!"encode".equals(action)) throw new IllegalArgumentException("Неизвестное действие");

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int index = LOWER.indexOf(c);
            if (index >= 0) {
                result.append(LOWER.charAt((index + shift + 33) % 33));
            } else {
                index = UPPER.indexOf(c);
                if (index >= 0) result.append(UPPER.charAt((index + shift + 33) % 33));
                else result.append(c);
            }
        }
        return result.toString();
    }

    // cesar("эзтыхз фзъзъз", 8, "decode") = "хакуна матата"

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
