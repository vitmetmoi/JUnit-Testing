public class Calculator {

    // Phương thức kiểm tra số nguyên tố
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false; // rẽ nhánh 1
        }

        for (int i = 2; i <= Math.sqrt(n); i++) { // vòng lặp
            if (n % i == 0) {
                return false; // rẽ nhánh 2
            }
        }

        return true; // rẽ nhánh 3
    }

    // Phương thức tính tổng từ 1 đến n
    public static int sumToN(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) { // vòng lặp
            sum += i;
        }
        return sum;
    }
}