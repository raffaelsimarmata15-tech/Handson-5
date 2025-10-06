import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1: Membuat dan mengisi array 2D (matriks)
        System.out.println("Latihan 1: Matriks 3x4");
        // - Buat array 2D integer dengan ukuran 3x4 (3 baris, 4 kolom)
        int[][] matrix3x4 = new int[3][4];

        // - Isi array dengan nilai: baris 0: [1,2,3,4], baris 1: [5,6,7,8], baris 2: [9,10,11,12]
        int counter = 1;
        for (int i = 0; i < matrix3x4.length; i++) {
            for (int j = 0; j < matrix3x4[i].length; j++) {
                matrix3x4[i][j] = counter++;
            }
        }

        // - Print seluruh matriks menggunakan nested loop dengan format yang rapi
        displayMatrix(matrix3x4);
        System.out.println(Arrays.deepToString(matrix3x4)); // Alternatif singkat

        System.out.println("\nLatihan 2: Papan Catur 3x3");
        // Latihan 2: Array 2D dengan inisialisasi langsung
        // - Buat array 2D string yang merepresentasikan papan catur 3x3 dengan nilai awal "."
        String[][] board = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };

        // - Tempatkan "X" di posisi [0][0], [1][1], dan [2][2] (diagonal)
        board[0][0] = "X";
        board[1][1] = "X";
        board[2][2] = "X";

        // - Tempatkan "O" di posisi [0][2], [1][0], dan [2][1]
        board[0][2] = "O";
        board[1][0] = "O";
        board[2][1] = "O";

        // - Print papan dengan format grid yang rapi
        for (String[] row : board) {
            System.out.println(Arrays.toString(row).replace(",", " |").replace("[", "| ").replace("]", " |"));
        }

        // ===== ARRAY JAGGED (IRREGULAR) =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");

        // Latihan 3: Array dengan panjang baris yang berbeda
        System.out.println("Latihan 3: Array Jagged");
        // - Buat array 2D integer dengan 4 baris: baris 0 panjang 2, baris 1 panjang 4, baris 2 panjang 3, baris 3 panjang 5
        int[][] jaggedArray = new int[4][];
        jaggedArray[0] = new int[2];
        jaggedArray[1] = new int[4];
        jaggedArray[2] = new int[3];
        jaggedArray[3] = new int[5];

        // - Isi setiap baris dengan angka berurutan dimulai dari 1
        counter = 1;
        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                jaggedArray[i][j] = counter++;
            }
        }

        // - Print array jagged dengan menampilkan panjang setiap baris
        for (int i = 0; i < jaggedArray.length; i++) {
            System.out.print("Baris " + i + " (P: " + jaggedArray[i].length + "): ");
            System.out.println(Arrays.toString(jaggedArray[i]));
        }

        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");

        // Latihan 4: Operasi matematika pada array 2D
        System.out.println("Latihan 4: Operasi Matriks");
        // - Buat dua matriks 2x3 dengan nilai bebas
        int[][] A = {{1, 2, 3}, {4, 5, 6}};
        int[][] B = {{6, 5, 4}, {3, 2, 1}};

        System.out.println("Matriks A:");
        displayMatrix(A);
        System.out.println("Matriks B:");
        displayMatrix(B);

        // - Implementasikan penjumlahan matriks (panggil method addMatrices)
        int[][] C = addMatrices(A, B);
        System.out.println("Hasil Penjumlahan A + B:");
        displayMatrix(C);

        // - Implementasikan perkalian setiap elemen dengan scalar 2 (panggil method multiplyByScalar)
        int scalar = 2;
        int[][] D = multiplyByScalar(A, scalar);
        System.out.println("Hasil Perkalian Skalar A * " + scalar + ":");
        displayMatrix(D);

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        // Latihan 5: Method yang menerima dan mengembalikan array
        System.out.println("Latihan 5: Array Parameter/Return");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Array Awal: " + Arrays.toString(numbers));

        // - Panggil method sortArray untuk mengurutkan array
        int[] sortedNumbers = sortArray(Arrays.copyOf(numbers, numbers.length)); // Copy agar numbers tidak berubah
        System.out.println("Array Terurut: " + Arrays.toString(sortedNumbers));

        // - Panggil method reverseArray untuk membalik array
        int[] reversedNumbers = reverseArray(Arrays.copyOf(sortedNumbers, sortedNumbers.length)); // Membalik yang sudah terurut
        System.out.println("Array Dibalik: " + Arrays.toString(reversedNumbers));

        // - Panggil method findMinMax untuk mencari nilai minimum dan maksimum
        int[] minMax = findMinMax(numbers);
        System.out.println("Nilai Min & Max: " + Arrays.toString(minMax) + " (Min: " + minMax[0] + ", Max: " + minMax[1] + ")");

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");

        // Latihan 6: Eksplorasi utility methods Arrays
        System.out.println("Latihan 6: Utility Methods");
        int[] data = {5, 2, 8, 1, 9, 3};
        int[] data2 = {5, 2, 8, 1, 9, 3};
        int[] data3 = {5, 2, 8, 1, 9, 4}; // Berbeda

        // - Gunakan Arrays.toString() untuk print array
        System.out.println("Arrays.toString(): " + Arrays.toString(data));

        // - Gunakan Arrays.sort() untuk mengurutkan array
        Arrays.sort(data);
        System.out.println("Arrays.sort(): " + Arrays.toString(data));

        // - Gunakan Arrays.binarySearch() untuk mencari elemen (array harus sudah diurutkan)
        int searchVal = 8;
        int index = Arrays.binarySearch(data, searchVal);
        System.out.println("Arrays.binarySearch(" + searchVal + "): Index = " + index);
        searchVal = 10;
        index = Arrays.binarySearch(data, searchVal);
        System.out.println("Arrays.binarySearch(" + searchVal + "): Index = " + index + " (Negatif berarti tidak ditemukan)");


        // - Gunakan Arrays.fill() untuk mengisi array dengan nilai tertentu
        int[] fillArray = new int[5];
        Arrays.fill(fillArray, 7);
        System.out.println("Arrays.fill(7): " + Arrays.toString(fillArray));

        // - Gunakan Arrays.equals() untuk membandingkan dua array
        System.out.println("Arrays.equals(data, data2): " + Arrays.equals(data, data2)); // Harus true setelah sort data
        System.out.println("Arrays.equals(data, data3): " + Arrays.equals(data, data3)); // Harus false

        // - Gunakan Arrays.copyOf() untuk membuat copy array dengan ukuran berbeda
        int[] smallerCopy = Arrays.copyOf(data, 3);
        System.out.println("Arrays.copyOf(size 3): " + Arrays.toString(smallerCopy));
        int[] largerCopy = Arrays.copyOf(data, 10); // sisanya diisi 0
        System.out.println("Arrays.copyOf(size 10): " + Arrays.toString(largerCopy));


        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");

        // Latihan 7: Array 3 dimensi
        System.out.println("Latihan 7: Array 3D (2x3x4)");
        // - Buat array 3D integer ukuran 2x3x4 (seperti 2 buah matriks 3x4)
        int[][][] array3D = new int[2][3][4];

        // - Isi dengan nilai berurutan dari 1
        counter = 1;
        for (int i = 0; i < array3D.length; i++) { // Dimensi 1 (Plane)
            for (int j = 0; j < array3D[i].length; j++) { // Dimensi 2 (Row)
                for (int k = 0; k < array3D[i][j].length; k++) { // Dimensi 3 (Column)
                    array3D[i][j][k] = counter++;
                }
            }
        }

        // - Print menggunakan triple nested loop dengan format yang jelas
        for (int i = 0; i < array3D.length; i++) {
            System.out.println("Plane/Block " + i + ":");
            for (int j = 0; j < array3D[i].length; j++) {
                System.out.print("  ");
                System.out.println(Arrays.toString(array3D[i][j]));
            }
        }
        // System.out.println("Arrays.deepToString(array3D): \n" + Arrays.deepToString(array3D)); // Alternatif singkat

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 8: Sistem nilai mahasiswa
        System.out.println("Latihan 8: Sistem Nilai Mahasiswa");
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int numStudents = namaMahasiswa.length;
        int numCourses = mataKuliah.length;
        int[][] grades = new int[numStudents][numCourses];

        // - Isi dengan nilai random antara 60-100
        fillRandomGrades(grades, 60, 100);

        // Header Tabel
        System.out.print("Mahasiswa\t");
        for (String course : mataKuliah) {
            System.out.print(course + "\t");
        }
        System.out.println("Avg Mhs");
        System.out.println("----------------------------------------------------------------");

        // Perhitungan rata-rata per mahasiswa dan pencetakan tabel
        double[] avgStudents = new double[numStudents];
        int highestGrade = -1;
        String topStudent = "";

        for (int i = 0; i < numStudents; i++) {
            System.out.print(namaMahasiswa[i] + "\t\t");
            int sum = 0;
            for (int j = 0; j < numCourses; j++) {
                int grade = grades[i][j];
                System.out.print(grade + "\t");
                sum += grade;
            }
            avgStudents[i] = (double) sum / numCourses;
            System.out.printf("%.2f%n", avgStudents[i]);

            // Tentukan mahasiswa dengan nilai tertinggi (berdasarkan total/rata-rata)
            if (sum > highestGrade) {
                highestGrade = sum;
                topStudent = namaMahasiswa[i];
            }
        }
        System.out.println("----------------------------------------------------------------");

        // - Hitung rata-rata per mata kuliah
        System.out.print("Avg MK\t\t");
        double[] avgCourses = new double[numCourses];
        for (int j = 0; j < numCourses; j++) {
            int[] courseGrades = new int[numStudents];
            for (int i = 0; i < numStudents; i++) {
                courseGrades[i] = grades[i][j];
            }
            avgCourses[j] = calculateAverage(courseGrades);
            System.out.printf("%.2f\t", avgCourses[j]);
        }
        System.out.println("\n");

        // - Tentukan mahasiswa dengan nilai tertinggi
        System.out.println("Mahasiswa dengan nilai total tertinggi: " + topStudent);

        // Latihan 9: Game Tic-Tac-Toe sederhana
        System.out.println("\nLatihan 9: Tic-Tac-Toe Sederhana");
        // - Buat array 2D char 3x3 untuk papan permainan
        char[][] tictactoeBoard = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };

        // - Simulasikan beberapa langkah permainan
        tictactoeBoard[0][0] = 'X';
        tictactoeBoard[1][1] = 'O';
        tictactoeBoard[2][2] = 'X';
        tictactoeBoard[0][2] = 'O';
        tictactoeBoard[0][1] = 'X'; // X menang di baris 0

        // - Implementasikan method untuk menampilkan papan
        displayTicTacToeBoard(tictactoeBoard);

        // - Implementasikan method untuk mengecek apakah ada pemenang
        char winner = checkTicTacToeWinner(tictactoeBoard);
        if (winner != ' ') {
            System.out.println("Pemenang: " + winner);
        } else {
            System.out.println("Belum ada pemenang atau seri.");
        }
    }

    // ===== IMPLEMENTASI METHODS =====

    /**
     * Method untuk menampilkan matriks (int) dengan format rapi.
     */
    public static void displayMatrix(int[][] matrix) {
        if (matrix == null) {
            System.out.println("Matriks kosong.");
            return;
        }
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    /**
     * Method untuk penjumlahan matriks.
     * Mengembalikan matriks baru hasil penjumlahan.
     * Asumsi: kedua matriks memiliki dimensi yang sama.
     */
    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        if (matrix1 == null || matrix2 == null || matrix1.length != matrix2.length || matrix1[0].length != matrix2[0].length) {
            System.out.println("Error: Dimensi matriks harus sama untuk penjumlahan.");
            return null;
        }

        int rows = matrix1.length;
        int cols = matrix1[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }

    /**
     * Method untuk perkalian scalar pada matriks.
     * Mengembalikan matriks baru hasil perkalian.
     */
    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        if (matrix == null) return null;

        int rows = matrix.length;
        int[][] result = new int[rows][];

        for (int i = 0; i < rows; i++) {
            int cols = matrix[i].length;
            result[i] = new int[cols];
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }
        return result;
    }

    /**
     * Method untuk sorting array (menggunakan Arrays.sort).
     * Menerima array, mengurutkan salinannya, dan mengembalikan array yang sudah diurutkan.
     */
    public static int[] sortArray(int[] arr) {
        if (arr == null) return null;
        int[] sortedArr = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sortedArr); // Sorting di tempat
        return sortedArr;
    }

    /**
     * Method untuk reverse array.
     * Menerima array, membalikkan salinannya, dan mengembalikan array yang sudah dibalik.
     */
    public static int[] reverseArray(int[] arr) {
        if (arr == null) return null;

        int n = arr.length;
        int[] reversedArr = new int[n];

        for (int i = 0; i < n; i++) {
            reversedArr[i] = arr[n - 1 - i];
        }
        return reversedArr;
    }

    /**
     * Method untuk find min dan max.
     * Mengembalikan array dengan format [min, max].
     */
    public static int[] findMinMax(int[] arr) {
        if (arr == null || arr.length == 0) return new int[]{0, 0};

        int min = arr[0];
        int max = arr[0];

        for (int value : arr) {
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
        }
        return new int[]{min, max};
    }

    /**
     * Method untuk mengisi array 2D dengan nilai random.
     */
    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = rand.nextInt(max - min + 1) + min;
            }
        }
    }

    /**
     * Method untuk menghitung rata-rata array.
     */
    public static double calculateAverage(int[] values) {
        if (values == null || values.length == 0) return 0.0;
        long sum = 0;
        for (int value : values) {
            sum += value;
        }
        return (double) sum / values.length;
    }

    /**
     * Method untuk menampilkan papan Tic-Tac-Toe.
     */
    public static void displayTicTacToeBoard(char[][] board) {
        System.out.println("  1 2 3");
        System.out.println("-------");
        for (int i = 0; i < board.length; i++) {
            System.out.print(i + 1 + "|");
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + "|");
            }
            System.out.println("\n-------");
        }
    }

    /**
     * Method untuk mengecek apakah ada pemenang di papan Tic-Tac-Toe.
     * Mengembalikan 'X', 'O', atau ' ' (belum ada pemenang).
     */
    public static char checkTicTacToeWinner(char[][] board) {
        int n = board.length;

        // Cek Baris dan Kolom
        for (int i = 0; i < n; i++) {
            // Cek Baris
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return board[i][0];
            }
            // Cek Kolom
            if (board[0][i] != ' ' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return board[0][i];
            }
        }

        // Cek Diagonal Utama (\)
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }

        // Cek Diagonal Sekunder (/)
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }

        return ' '; // Belum ada pemenang
    }
}