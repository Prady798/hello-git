public class PowerofTwo {

        public static void main(String[] args) {
            // Command-line argument check
            if (args.length != 1) {
                System.out.println("Usage: java PowerOfTwo <N>   (0 <= N < 31)");
                return;
            }

            int n;
            try {
                n = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. N must be an integer.");
                return;
            }

            // 2^31 overflows an int, so N must be less than 31
            if (n < 0 || n >= 31) {
                System.out.println("N must satisfy 0 <= N < 31.");
                return;
            }

            int power = 1; // 2^0
            for (int i = 0; i <= n; i++) {
                System.out.println("2^" + i + " = " + power);
                power = power * 2;
            }
        }
}
