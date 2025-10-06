import java.util.Arrays;
import java.util.stream.IntStream;

public class MethodsAdvancedPractice {

    // Static variable untuk demonstrasi
    private static int counter = 0;

    // Instance variable untuk demonstrasi
    private String instanceName;

    // Constructor
    public MethodsAdvancedPractice(String name) {
        this.instanceName = name;
        counter++;
    }

    public static void main(String[] args) {
        // ===== METHOD SIGNATURE DAN DECLARATION =====
        System.out.println("=== METHOD SIGNATURE DAN DECLARATION ===");

        // Latihan 1: Memahami komponen method signature
        // - Panggil method dengan signature berbeda untuk melihat perbedaannya
        // - Gunakan method overloading untuk mendemonstrasikan signature

        // Contoh pemanggilan method calculate dengan signature berbeda
        System.out.println("calculate(10, 5): " + calculate(10, 5));
        System.out.println("calculate(10.5, 5.5): " + calculate(10.5, 5.5));
        System.out.println("calculate(1, 2, 3): " + calculate(1, 2, 3));
        System.out.println("calculate(\"Hello\", \"World\"): " + calculate("Hello", "World"));

        // ===== METHOD OVERLOADING =====
        System.out.println("\n=== METHOD OVERLOADING ===");

        // Latihan 2: Implementasi dan penggunaan method overloading
        // - Panggil semua variasi method calculate yang di-overload
        System.out.println("Overloaded calculate(int, int): " + calculate(20, 10));
        System.out.println("Overloaded calculate(double, double): " + calculate(2.5, 3.5));
        System.out.println("Overloaded calculate(int, int, int): " + calculate(5, 5, 5));
        System.out.println("Overloaded calculate(String, String): " + calculate("Java", "Programming"));

        // - Panggil semua variasi method print yang di-overload
        System.out.print("Print(int): ");
        print(123);
        System.out.print("Print(double): ");
        print(12.34);
        System.out.print("Print(String): ");
        print("Overloading Demo");
        System.out.print("Print(int[]): ");
        print(new int[]{1, 5, 9});

        // - Demonstrasikan bagaimana compiler memilih method yang tepat
        // Compiler memilih berdasarkan tipe data dan jumlah parameter yang cocok.
        System.out.println("Compiler memilih calculate(20, 10) -> int");
        System.out.println("Compiler memilih calculate(2.5, 3.5) -> double");
        System.out.println("Compiler memilih calculate(\"Java\", \"Programming\") -> String");

        // ===== STATIC VS INSTANCE METHODS =====
        System.out.println("\n=== STATIC VS INSTANCE METHODS ===");

        // Latihan 3: Perbedaan static dan instance methods
        // - Panggil static method tanpa membuat object
        System.out.println("Static Counter (before object): " + MethodsAdvancedPractice.getCounter());

        // - Buat instance object dan panggil instance method
        MethodsAdvancedPractice instance1 = new MethodsAdvancedPractice("ObjectA");
        MethodsAdvancedPractice instance2 = new MethodsAdvancedPractice("ObjectB");
        System.out.println("Instance 1 Name: " + instance1.getInstanceName());
        System.out.println("Instance 2 Name: " + instance2.getInstanceName());

        // - Demonstrasikan akses ke static vs instance variables
        System.out.println("Static Counter (after objects): " + MethodsAdvancedPractice.getCounter());
        instance1.displayInfo();
        instance2.displayInfo();

        // - Coba akses instance method dari static context (akan error jika tidak di-comment)
        // System.out.println(getInstanceName()); // Akan menyebabkan error kompilasi: non-static method cannot be referenced from a static context

        // ===== PASS BY VALUE - PRIMITIVES =====
        System.out.println("\n=== PASS BY VALUE - PRIMITIVES ===");

        // Latihan 4: Demonstrasi pass by value untuk primitive types
        int originalNumber = 10;
        System.out.println("Original Number sebelum: " + originalNumber);

        // - Panggil method modifyPrimitive dengan originalNumber
        modifyPrimitive(originalNumber);

        // - Print originalNumber sebelum dan sesudah method call
        System.out.println("Original Number sesudah: " + originalNumber);

        // - Jelaskan mengapa nilai tidak berubah
        System.out.println("Penjelasan: Nilai primitive originalNumber disalin ke parameter number di dalam method modifyPrimitive. Perubahan hanya terjadi pada salinan di dalam method, bukan pada variabel originalNumber yang asli.");

        // ===== PASS BY VALUE OF REFERENCE - OBJECTS =====
        System.out.println("\n=== PASS BY VALUE OF REFERENCE - OBJECTS ===");

        // Latihan 5: Demonstrasi pass by value of reference untuk objects
        int[] originalArray = {1, 2, 3, 4, 5};

        // - Print array sebelum modification
        System.out.println("Original Array sebelum: " + Arrays.toString(originalArray));

        // - Panggil method modifyArray dengan originalArray
        modifyArray(originalArray);

        // - Print array setelah modification
        System.out.println("Original Array setelah: " + Arrays.toString(originalArray));

        // - Jelaskan mengapa isi array berubah tetapi reference tidak
        System.out.println("Penjelasan: Reference ke array disalin (pass by value of reference). Method modifyArray menggunakan reference salinan untuk mengakses dan memodifikasi isi array di heap, sehingga perubahan terlihat pada array asli. Namun, reference originalArray itu sendiri tidak berubah.");

        // Latihan 6: Reference reassignment dalam method
        int[] anotherArray = {10, 20, 30};

        // - Print array sebelum reassignment
        System.out.println("Another Array sebelum reassign: " + Arrays.toString(anotherArray));

        // - Panggil method reassignArray dengan anotherArray
        reassignArray(anotherArray);

        // - Print array setelah method call
        System.out.println("Another Array setelah reassign: " + Arrays.toString(anotherArray));

        // - Jelaskan mengapa reference asli tidak berubah
        System.out.println("Penjelasan: Meskipun reassignArray menunjuk parameter array ke array baru, reference anotherArray yang asli di main tetap menunjuk ke array {10, 20, 30}. Reassignment hanya terjadi pada salinan reference di dalam method.");

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        // Latihan 7: Method yang menerima dan mengembalikan array
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        // - Panggil method yang mengembalikan copy array yang diurutkan
        int[] sortedNumbers = sortArrayCopy(numbers);
        System.out.println("Original Array: " + Arrays.toString(numbers));
        System.out.println("Sorted Copy: " + Arrays.toString(sortedNumbers));

        // - Panggil method yang mengembalikan statistik array (min, max, avg)
        double[] stats = getArrayStats(numbers);
        System.out.println("Array Stats [Min, Max, Avg]: " + Arrays.toString(stats));

        // - Panggil method yang merge dua array
        int[] array1 = {1, 3, 5};
        int[] array2 = {2, 4, 6, 8};
        int[] mergedArray = mergeArrays(array1, array2);
        System.out.println("Merged Array: " + Arrays.toString(mergedArray));

        // ===== VARIABLE ARGUMENTS (VARARGS) =====
        System.out.println("\n=== VARIABLE ARGUMENTS (VARARGS) ===");

        // Latihan 8: Implementasi dan penggunaan varargs
        // - Panggil method sum dengan jumlah parameter berbeda-beda
        System.out.println("Sum (2 args): " + sum(1, 2));
        System.out.println("Sum (5 args): " + sum(1, 2, 3, 4, 5));
        System.out.println("Sum (0 args): " + sum());

        // - Panggil method printInfo dengan berbagai kombinasi parameter
        printInfo("Nilai Ujian", 80, 90, 75);
        printInfo("Data Acak");

        // ===== METHOD CHAINING =====
        System.out.println("\n=== METHOD CHAINING ===");

        // Latihan 9: Implementasi method chaining
        // - Gunakan Calculator dengan method chaining untuk operasi berurutan
        double finalResult = new Calculator(10.0)
                .add(5.0)       // 10.0 + 5.0 = 15.0
                .multiply(2.0)  // 15.0 * 2.0 = 30.0
                .subtract(4.0)  // 30.0 - 4.0 = 26.0
                .getResult();

        System.out.println("Chained Calculation Result: " + finalResult + " (Expected: 26.0)");

        // ===== RECURSIVE METHODS =====
        System.out.println("\n=== RECURSIVE METHODS ===");

        // Latihan 10: Implementasi dan penggunaan recursive methods
        // - Hitung faktorial menggunakan recursion
        System.out.println("Factorial of 5: " + factorial(5)); // 120

        // - Hitung fibonacci menggunakan recursion
        System.out.println("Fibonacci of 7: " + fibonacci(7)); // 13

        // - Implementasikan binary search recursive
        int[] sortedArr = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int targetValue = 23;
        int index = binarySearchRecursive(sortedArr, targetValue, 0, sortedArr.length - 1);
        System.out.println("Binary Search (23): Index " + index + " (Expected: 5)");

        // ===== UTILITY STATIC METHODS =====
        System.out.println("\n=== UTILITY STATIC METHODS ===");

        // Latihan 11: Membuat utility class dengan static methods
        // - Gunakan MathUtils untuk berbagai operasi matematika
        System.out.println("MathUtils.power(2, 3): " + MathUtils.power(2, 3));
        System.out.println("MathUtils.isPrime(17): " + MathUtils.isPrime(17));
        System.out.println("MathUtils.gcd(48, 18): " + MathUtils.gcd(48, 18));

        // - Gunakan StringUtils untuk manipulasi string
        System.out.println("StringUtils.reverse(\"hello\"): " + StringUtils.reverse("hello"));
        System.out.println("StringUtils.isPalindrome(\"madam\"): " + StringUtils.isPalindrome("madam"));
        System.out.println("StringUtils.countWords(\"One two three\"): " + StringUtils.countWords("One two three"));

        // - Gunakan ArrayUtils untuk operasi array
        int[][] matrix = {{1, 2}, {3, 4}};
        System.out.println("ArrayUtils.printMatrix:");
        ArrayUtils.printMatrix(matrix);

        int[] dataWithDuplicates = {1, 2, 2, 3, 4, 4, 5, 5, 5};
        int[] duplicates = ArrayUtils.findDuplicates(dataWithDuplicates);
        System.out.println("ArrayUtils.findDuplicates: " + Arrays.toString(duplicates));

        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = {3, 2, 1};
        System.out.println("ArrayUtils.areEqual (1, 2): " + ArrayUtils.areEqual(arr1, arr2));
        System.out.println("ArrayUtils.areEqual (1, 3): " + ArrayUtils.areEqual(arr1, arr3));


        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 12: Sistem kalkulator dengan method overloading (sudah dilakukan dengan calculate)
        // Latihan 13: Sistem processing data dengan static utilities (sudah dilakukan dengan ArrayUtils)
        System.out.println("Skenario aplikasi nyata ditangani oleh implementasi di atas (overloading, static utilities, dll.).");
    }

    // ===== METHOD OVERLOADING EXAMPLES =====

    // Implementasikan method calculate yang di-overload
    public static int calculate(int a, int b) {
        // Penjumlahan dua integer
        return a + b;
    }

    public static double calculate(double a, double b) {
        // Penjumlahan dua double
        return a + b;
    }

    public static int calculate(int a, int b, int c) {
        // Penjumlahan tiga integer
        return a + b + c;
    }

    public static String calculate(String a, String b) {
        // Concatenation dua string
        return a + b;
    }

    // Implementasikan method print yang di-overload
    public static void print(int value) {
        // Print integer dengan format khusus
        System.out.println("[INT] -> " + value);
    }

    public static void print(double value) {
        // Print double dengan format khusus
        System.out.println("[DOUBLE] -> " + String.format("%.2f", value));
    }

    public static void print(String value) {
        // Print string dengan format khusus
        System.out.println("[STRING] -> \"" + value + "\"");
    }

    public static void print(int[] array) {
        // Print array dengan format khusus
        System.out.println("[ARRAY] -> " + Arrays.toString(array));
    }

    // ===== STATIC VS INSTANCE METHODS =====

    public static int getCounter() {
        // Return nilai counter static
        return counter;
    }

    public static void incrementCounter() {
        // Increment counter static
        counter++;
    }

    public String getInstanceName() {
        // Return instance name
        return this.instanceName;
    }

    public void setInstanceName(String name) {
        // Set instance name
        this.instanceName = name;
    }

    public void displayInfo() {
        // Display instance dan static information
        System.out.println("Instance: " + this.instanceName + ", Total Objects (Static Counter): " + counter);
    }

    // ===== PASS BY VALUE DEMONSTRATIONS =====

    public static void modifyPrimitive(int number) {
        // Modify parameter dan print perubahan
        number = 99;
        System.out.println("Nilai di dalam method: " + number);
    }

    public static void modifyArray(int[] array) {
        // Modify isi array
        if (array.length > 0) {
            array[0] = 999;
        }
        System.out.println("Array di dalam modifyArray: " + Arrays.toString(array));
    }

    public static void reassignArray(int[] array) {
        // Reassign reference array
        array = new int[]{50, 60, 70};
        System.out.println("Array di dalam reassignArray: " + Arrays.toString(array));
    }

    // ===== ARRAY METHODS =====

    public static int[] sortArrayCopy(int[] original) {
        // Return sorted copy tanpa mengubah original
        int[] copy = Arrays.copyOf(original, original.length);
        Arrays.sort(copy);
        return copy;
    }

    public static double[] getArrayStats(int[] array) {
        // Return array [min, max, average]
        if (array == null || array.length == 0) {
            return new double[]{0, 0, 0};
        }
        int min = array[0];
        int max = array[0];
        long sum = 0;

        for (int value : array) {
            if (value < min) min = value;
            if (value > max) max = value;
            sum += value;
        }
        double average = (double) sum / array.length;
        return new double[]{min, max, average};
    }

    public static int[] mergeArrays(int[] array1, int[] array2) {
        // Merge dua array dan return hasil
        int len1 = array1.length;
        int len2 = array2.length;
        int[] merged = new int[len1 + len2];
        System.arraycopy(array1, 0, merged, 0, len1);
        System.arraycopy(array2, 0, merged, len1, len2);
        return merged;
    }

    // ===== VARIABLE ARGUMENTS (VARARGS) =====

    public static int sum(int... numbers) {
        // Hitung sum dari varargs
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    public static void printInfo(String title, int... values) {
        // Print title dan semua values
        System.out.print(title + ": ");
        if (values.length == 0) {
            System.out.println("Tidak ada nilai.");
        } else {
            System.out.println(Arrays.toString(values));
        }
    }

    // ===== RECURSIVE METHODS =====

    public static long factorial(int n) {
        // Implementasi factorial recursive
        if (n < 0) throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        // Implementasi fibonacci recursive
        if (n < 0) throw new IllegalArgumentException("Fibonacci sequence starts from index 0");
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int binarySearchRecursive(int[] array, int target, int left, int right) {
        // Implementasi binary search recursive
        if (left > right) {
            return -1; // Target not found
        }

        int mid = left + (right - left) / 2;

        if (array[mid] == target) {
            return mid; // Target found
        }

        if (array[mid] < target) {
            // Search in the right half
            return binarySearchRecursive(array, target, mid + 1, right);
        } else {
            // Search in the left half
            return binarySearchRecursive(array, target, left, mid - 1);
        }
    }

    // ===== UTILITY CLASSES (INNER STATIC CLASSES) =====

    public static class MathUtils {
        public static double power(double base, int exponent) {
            // Implementasi power function
            return Math.pow(base, exponent);
        }

        public static boolean isPrime(int number) {
            // Check apakah number adalah prime
            if (number <= 1) return false;
            for (int i = 2; i * i <= number; i++) {
                if (number % i == 0) return false;
            }
            return true;
        }

        public static int gcd(int a, int b) {
            // Greatest Common Divisor (Euclidean algorithm)
            if (b == 0) {
                return a;
            }
            return gcd(b, a % b);
        }
    }

    public static class StringUtils {
        public static String reverse(String str) {
            // Reverse string
            if (str == null) return null;
            return new StringBuilder(str).reverse().toString();
        }

        public static boolean isPalindrome(String str) {
            // Check palindrome
            if (str == null) return false;
            String cleanStr = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            String reversed = new StringBuilder(cleanStr).reverse().toString();
            return cleanStr.equals(reversed);
        }

        public static int countWords(String str) {
            // Count words in string
            if (str == null || str.isEmpty()) return 0;
            String[] words = str.trim().split("\\s+");
            return words.length;
        }
    }

    public static class ArrayUtils {
        public static void printMatrix(int[][] matrix) {
            // Print 2D array dengan format rapi
            for (int[] row : matrix) {
                System.out.println(Arrays.toString(row));
            }
        }

        public static int[] findDuplicates(int[] array) {
            // Find duplicate elements (Menggunakan Stream untuk kemudahan)
            if (array == null) return new int[0];
            return IntStream.of(array)
                    .boxed() // Konversi ke Integer agar bisa menggunakan Map
                    .collect(java.util.stream.Collectors.groupingBy(i -> i, java.util.stream.Collectors.counting()))
                    .entrySet().stream()
                    .filter(entry -> entry.getValue() > 1)
                    .mapToInt(java.util.Map.Entry::getKey)
                    .toArray();
        }

        public static boolean areEqual(int[] array1, int[] array2) {
            // Compare dua array
            return Arrays.equals(array1, array2);
        }
    }

    // ===== METHOD CHAINING EXAMPLE =====

    public static class Calculator {
        private double value;

        public Calculator(double initial) {
            this.value = initial;
        }

        public Calculator add(double n) {
            // Add dan return this untuk chaining
            this.value += n;
            return this;
        }

        public Calculator multiply(double n) {
            // Multiply dan return this untuk chaining
            this.value *= n;
            return this;
        }

        public Calculator subtract(double n) {
            // Subtract dan return this untuk chaining
            this.value -= n;
            return this;
        }

        public double getResult() {
            return value;
        }

    }
}
