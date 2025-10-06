import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Arrays;

public class CollectionsPractice {
    public static void main(String[] args) {


        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        // Latihan 1: Demonstrasi keterbatasan array vs keunggulan ArrayList
        // - Buat array integer dengan ukuran tetap 3
        int[] fixedArray = new int[3];
        System.out.println("Array integer dibuat dengan ukuran tetap: " + fixedArray.length);

        // - Buat ArrayList<Integer> kosong
        ArrayList<Integer> dynamicList = new ArrayList<>();
        System.out.println("ArrayList<Integer> dibuat kosong.");

        // - Coba tambahkan 5 elemen ke array (akan error/terbatas)
        System.out.println("Mencoba menambahkan 5 elemen ke Array (terbatas pada 3, hanya bisa mengisi index 0-2):");
        try {
            fixedArray[0] = 10;
            fixedArray[1] = 20;
            fixedArray[2] = 30;
            // fixedArray[3] = 40; // Jika diaktifkan, akan menyebabkan ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ERROR: Array Index Out Of Bounds!");
        }

        // - Tambahkan 5 elemen ke ArrayList (dinamis)
        System.out.println("Menambahkan 5 elemen ke ArrayList (dinamis):");
        dynamicList.add(100);
        dynamicList.add(200);
        dynamicList.add(300);
        dynamicList.add(400);
        dynamicList.add(500);
        System.out.println("Isi ArrayList: " + dynamicList);

        // - Print ukuran keduanya dan jelaskan perbedaannya dalam komentar
        System.out.println("Ukuran Array: " + fixedArray.length);
        System.out.println("Ukuran ArrayList: " + dynamicList.size());
        /*
         * Perbedaannya:
         * Array memiliki ukuran yang ditetapkan saat inisialisasi dan tidak dapat diubah (Statis).
         * ArrayList (Collections) dapat tumbuh atau menyusut secara dinamis sesuai kebutuhan (Dinamis).
         */

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");

        // Latihan 2: Memahami generics dan type safety
        // - Buat ArrayList tanpa generics (raw type) dan tambahkan berbagai tipe data
        @SuppressWarnings("rawtypes")
        ArrayList rawList = new ArrayList();
        rawList.add("String");
        rawList.add(123);
        rawList.add(true);
        System.out.println("Raw List (tidak type safe): " + rawList);

        // - Buat ArrayList<String> dengan generics dan tambahkan hanya String
        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("Java");
        stringList.add("Collections");
        // stringList.add(10); // Jika diaktifkan, akan menyebabkan error kompilasi
        System.out.println("String List (Type safe): " + stringList);

        // - Buat ArrayList<Double> untuk menyimpan nilai desimal
        ArrayList<Double> doubleList = new ArrayList<>();
        doubleList.add(3.14);
        doubleList.add(1.618);
        System.out.println("Double List: " + doubleList);

        // - Demonstrasikan type safety dengan mencoba menambahkan tipe yang salah
        System.out.println("Type Safety: Jika mencoba menambahkan Integer ke stringList, compiler akan error.");

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");

        // Latihan 3: Create - Menambah data
        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        // - Tambahkan 5 nama mahasiswa menggunakan add()
        daftarMahasiswa.add("Budi");
        daftarMahasiswa.add("Andi");
        daftarMahasiswa.add("Citra");
        daftarMahasiswa.add("Dewi");
        daftarMahasiswa.add("Eka");

        // - Tambahkan mahasiswa di posisi tertentu menggunakan add(index, element)
        daftarMahasiswa.add(2, "Fajar");

        // - Print daftar mahasiswa
        System.out.println("Daftar Mahasiswa (Setelah Create): " + daftarMahasiswa);

        // Latihan 4: Read - Membaca data
        // - Baca mahasiswa pertama menggunakan get(0)
        String mahasiswaPertama = daftarMahasiswa.get(0);
        System.out.println("Mahasiswa Pertama: " + mahasiswaPertama);

        // - Baca mahasiswa terakhir
        String mahasiswaTerakhir = daftarMahasiswa.get(daftarMahasiswa.size() - 1);
        System.out.println("Mahasiswa Terakhir: " + mahasiswaTerakhir);

        // - Cek apakah ada mahasiswa dengan nama tertentu menggunakan contains()
        boolean adaCitra = daftarMahasiswa.contains("Citra");
        System.out.println("Apakah ada 'Citra'? " + adaCitra);

        // - Temukan index mahasiswa tertentu menggunakan indexOf()
        int indexAndi = daftarMahasiswa.indexOf("Andi");
        System.out.println("Index 'Andi': " + indexAndi);

        // - Print ukuran ArrayList menggunakan size()
        System.out.println("Ukuran Daftar Mahasiswa: " + daftarMahasiswa.size());

        // Latihan 5: Update - Mengubah data
        // - Ubah nama mahasiswa di index tertentu menggunakan set()
        daftarMahasiswa.set(indexAndi, "Andi Wijaya");
        System.out.println("Nama Mahasiswa di index " + indexAndi + " diubah.");

        // - Print daftar setelah update
        System.out.println("Daftar Mahasiswa (Setelah Update): " + daftarMahasiswa);

        // Latihan 6: Delete - Menghapus data
        // - Hapus mahasiswa berdasarkan index menggunakan remove(index)
        String dihapusByIndex = daftarMahasiswa.remove(0); // Hapus Budi
        System.out.println("Mahasiswa dihapus (by index 0): " + dihapusByIndex);

        // - Hapus mahasiswa berdasarkan nama menggunakan remove(object)
        boolean dihapusByObject = daftarMahasiswa.remove("Eka");
        System.out.println("Mahasiswa 'Eka' dihapus (status): " + dihapusByObject);

        // - Print daftar setelah Delete
        System.out.println("Daftar Mahasiswa (Setelah Sebagian Delete): " + daftarMahasiswa);

        // - Hapus semua mahasiswa menggunakan clear()
        daftarMahasiswa.clear();

        // - Cek apakah ArrayList kosong menggunakan isEmpty()
        boolean isKosong = daftarMahasiswa.isEmpty();
        System.out.println("Apakah Daftar Mahasiswa kosong? " + isKosong);

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");

        // Latihan 7: Berbagai cara iterasi
        ArrayList<Integer> angka = new ArrayList<>();
        // Isi dengan angka 10, 20, 30, 40, 50
        angka.add(10);
        angka.add(20);
        angka.add(30);
        angka.add(40);
        angka.add(50);

        // - Iterasi menggunakan traditional for loop
        System.out.print("1. Traditional For Loop: ");
        for (int i = 0; i < angka.size(); i++) {
            System.out.print(angka.get(i) + (i < angka.size() - 1 ? ", " : ""));
        }
        System.out.println();

        // - Iterasi menggunakan enhanced for loop (for-each)
        System.out.print("2. Enhanced For Loop (for-each): ");
        for (int val : angka) {
            System.out.print(val + " ");
        }
        System.out.println();

        // - Iterasi menggunakan while loop
        System.out.print("3. While Loop: ");
        int index = 0;
        while (index < angka.size()) {
            System.out.print(angka.get(index) + " ");
            index++;
        }
        System.out.println();

        // - Iterasi menggunakan Iterator
        System.out.print("4. Iterator: ");
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");

        // Latihan 8: ArrayList of Arrays (simulasi objects)
        // - Buat ArrayList<String[]> untuk menyimpan data mahasiswa (nama, nim, jurusan)
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();

        // - Tambahkan 3 data mahasiswa
        // TODO: Tambahkan data mahasiswa
        dataMahasiswa.add(new String[]{"Joko", "12345", "Teknik Informatika"});
        dataMahasiswa.add(new String[]{"Rina", "67890", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Santi", "11223", "Desain Komunikasi Visual"});

        // - Print semua data dengan format tabel
        // TODO: Print dalam format tabel
        System.out.println("Data Mahasiswa:");
        System.out.printf("%-10s | %-7s | %s\n", "NAMA", "NIM", "JURUSAN");
        System.out.println("----------------------------------------");
        for (String[] mhs : dataMahasiswa) {
            System.out.printf("%-10s | %-7s | %s\n", mhs[0], mhs[1], mhs[2]);
        }

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");

        // Latihan 9: Eksplorasi Collections utility
        ArrayList<Integer> numbers = new ArrayList<>();
        // TODO: Isi dengan angka: 64, 34, 25, 12, 22, 11, 90
        numbers.addAll(Arrays.asList(64, 34, 25, 12, 22, 11, 90));
        System.out.println("Original: " + numbers);

        // - Gunakan Collections.sort() untuk mengurutkan
        // TODO: Sort list
        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);

        // - Gunakan Collections.reverse() untuk membalik urutan
        // TODO: Reverse list
        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);

        // - Gunakan Collections.shuffle() untuk mengacak
        // TODO: Shuffle list
        Collections.shuffle(numbers);
        System.out.println("Shuffled: " + numbers);

        // - Gunakan Collections.max() dan Collections.min()
        // TODO: Find max dan min
        int max = Collections.max(numbers);
        int min = Collections.min(numbers);
        System.out.println("Max: " + max + ", Min: " + min);

        // - Gunakan Collections.frequency() untuk menghitung kemunculan elemen
        // Tambahkan elemen duplikat untuk demo
        numbers.add(90);
        numbers.add(90);
        // TODO: Count frequency
        int freq90 = Collections.frequency(numbers, 90);
        System.out.println("Frequency of 90: " + freq90);

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");

        // Latihan 10: Implementasi search dan sort
        ArrayList<String> buah = new ArrayList<>();
        // TODO: Isi dengan: "Apel", "Jeruk", "Mangga", "Pisang", "Anggur"
        buah.addAll(Arrays.asList("Apel", "Jeruk", "Mangga", "Pisang", "Anggur"));
        String targetBuah = "Mangga";

        // - Sort secara alfabetis
        // TODO: Sort alphabetically
        Collections.sort(buah);
        System.out.println("Buah Sorted: " + buah);

        // - Implementasikan binary search pada list yang sudah diurutkan
        // TODO: Binary search
        int indexBinary = Collections.binarySearch(buah, targetBuah);
        System.out.println("Binary Search '" + targetBuah + "': Index " + indexBinary);

        // - Implementasikan linear search untuk list yang tidak diurutkan
        // TODO: Linear search
        ArrayList<String> buahUnsorted = new ArrayList<>();
        buahUnsorted.addAll(Arrays.asList("Apel", "Jeruk", "Mangga", "Pisang", "Anggur"));
        int indexLinear = linearSearch(buahUnsorted, targetBuah);
        System.out.println("Linear Search '" + targetBuah + "' pada list unsorted: Index " + indexLinear);

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");

        // Latihan 11: ArrayList of ArrayList (2D dynamic array)
        // - Buat ArrayList<ArrayList<Integer>> untuk merepresentasikan matriks dinamis
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();

        // - Buat 3 baris dengan panjang yang berbeda-beda (jagged array)
        // TODO: Create jagged 2D ArrayList
        ArrayList<Integer> row1 = new ArrayList<>(Arrays.asList(1, 2, 3));
        ArrayList<Integer> row2 = new ArrayList<>(Arrays.asList(4, 5));
        ArrayList<Integer> row3 = new ArrayList<>(Arrays.asList(6, 7, 8, 9));

        matrix2D.add(row1);
        matrix2D.add(row2);
        matrix2D.add(row3);

        // - Isi dengan nilai dan print dalam format matriks
        // TODO: Fill dan print matrix
        System.out.println("Matrix 2D (ArrayList of ArrayList):");
        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 12: Sistem manajemen perpustakaan sederhana
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        // Format: [judul, pengarang, tahun, status] // status: "tersedia" atau "dipinjam"

        // - Tambahkan 5 buku
        // TODO: Tambahkan data buku
        daftarBuku.add(new String[]{"Laskar Pelangi", "Andrea Hirata", "2005", "tersedia"});
        daftarBuku.add(new String[]{"Bumi Manusia", "Pramoedya Ananta Toer", "1980", "tersedia"});
        daftarBuku.add(new String[]{"Filosofi Kopi", "Dewi Lestari", "2001", "tersedia"});
        daftarBuku.add(new String[]{"Ayat-Ayat Cinta", "Habiburrahman El Shirazy", "2004", "tersedia"});
        daftarBuku.add(new String[]{"Pulang", "Leila S. Chudori", "2012", "dipinjam"});

        System.out.println("Daftar Buku Awal (judul, status):");
        for (String[] buku : daftarBuku) {
            System.out.println("- " + buku[0] + " (" + buku[3] + ")");
        }

        // - Implementasikan fungsi pinjam buku (ubah status)
        // TODO: Implementasikan pinjam buku
        String bukuPinjam = "Laskar Pelangi";
        boolean berhasilPinjam = pinjamBuku(daftarBuku, bukuPinjam);
        System.out.println("Pinjam '" + bukuPinjam + "': " + (berhasilPinjam ? "Berhasil" : "Gagal"));
        System.out.println("Status 'Laskar Pelangi' sekarang: " + (cariBuku(daftarBuku, bukuPinjam)[3]));

        // - Implementasikan fungsi kembalikan buku
        // TODO: Implementasikan kembalikan buku
        String bukuKembali = "Pulang";
        boolean berhasilKembali = kembalikanBuku(daftarBuku, bukuKembali);
        System.out.println("Kembalikan '" + bukuKembali + "': " + (berhasilKembali ? "Berhasil" : "Gagal"));
        System.out.println("Status 'Pulang' sekarang: " + (cariBuku(daftarBuku, bukuKembali)[3]));

        // - Implementasikan pencarian buku berdasarkan judul
        // TODO: Implementasikan search buku
        String bukuCari = "Bumi Manusia";
        String[] hasilCari = cariBuku(daftarBuku, bukuCari);
        System.out.println("Cari Buku '" + bukuCari + "': " + (hasilCari != null ? hasilCari[0] + " oleh " + hasilCari[1] : "Tidak Ditemukan"));

        // - Print daftar buku yang tersedia
        // TODO: Print available books
        System.out.println("Daftar Buku Tersedia:");
        for (String[] buku : daftarBuku) {
            if (buku[3].equalsIgnoreCase("tersedia")) {
                System.out.println("- " + buku[0] + " (" + buku[1] + ")");
            }
        }

        // Latihan 13: Sistem nilai mahasiswa dinamis
        // TODO: Implementasikan sistem nilai yang bisa menambah mahasiswa dinamis
        System.out.println("\n=== SISTEM NILAI MAHASISWA DINAMIS ===");
        // Menggunakan ArrayList<ArrayList<String>>: [[Nama, Nilai1, Nilai2, ...], ...]
        ArrayList<ArrayList<String>> sistemNilai = new ArrayList<>();

        // Tambah data mahasiswa 1
        ArrayList<String> mhs1 = new ArrayList<>(Arrays.asList("Gita", "80", "90", "75"));
        sistemNilai.add(mhs1);

        // Tambah data mahasiswa 2
        ArrayList<String> mhs2 = new ArrayList<>(Arrays.asList("Hadi", "95", "85", "90", "88"));
        sistemNilai.add(mhs2);

        System.out.println("Data Nilai Mahasiswa:");
        for (ArrayList<String> mhs : sistemNilai) {
            String nama = mhs.get(0);
            ArrayList<Integer> nilaiList = new ArrayList<>();
            for (int i = 1; i < mhs.size(); i++) {
                nilaiList.add(Integer.parseInt(mhs.get(i)));
            }
            double rataRata = hitungRataRata(nilaiList);
            System.out.println("- " + nama + " (Rata-rata: " + String.format("%.2f", rataRata) + ")");
        }

        // ===== PERFORMANCE COMPARISON (Hanya kerangka) =====
        System.out.println("\n=== PERFORMANCE COMPARISON (Hanya Kerangka) ===");

        // Latihan 14: Bandingkan performa Array vs ArrayList
        // TODO: Implementasikan comparison waktu akses, insert, search
        System.out.println("Perbandingan Performansi memerlukan implementasi pengukuran waktu (System.nanoTime()).");
        System.out.println("Secara teori, Array lebih cepat untuk *akses* (O(1)) karena index memori yang berdekatan.");
        System.out.println("ArrayList lebih efisien untuk *insert/delete* di akhir (amortized O(1)), tetapi lebih lambat di awal/tengah (O(n)).");
        // Implementasi sebenarnya ditinggalkan karena membutuhkan blok kode yang besar dan fokus pada System.nanoTime().
    }

    // ===== HELPER METHODS =====

    /**
     * Metode untuk mencetak ArrayList dengan judul (Generics untuk tipe data apa pun).
     * @param list ArrayList yang akan dicetak.
     * @param title Judul yang akan ditampilkan.
     */
    public static void printArrayList(ArrayList<?> list, String title) {
        // TODO: Print ArrayList dengan title
        System.out.println(title + ": " + list);
    }

    /**
     * Implementasi Linear Search.
     * @param list ArrayList string.
     * @param target String yang dicari.
     * @return Index elemen jika ditemukan, atau -1 jika tidak.
     */
    public static int linearSearch(ArrayList<String> list, String target) {
        // TODO: Implementasi linear search
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Mencetak ArrayList 2D (ArrayList of ArrayList) sebagai matriks.
     * @param matrix ArrayList 2D yang akan dicetak.
     */
    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        // TODO: Print 2D ArrayList matrix
        for (ArrayList<Integer> row : matrix) {
            for (int element : row) {
                System.out.print(element + "\t");
            }
            System.out.println();
        }
    }

    /**
     * Mengubah status buku menjadi "dipinjam".
     * @param daftarBuku Daftar buku ([judul, pengarang, tahun, status]).
     * @param judul Judul buku yang akan dipinjam.
     * @return true jika berhasil dipinjam (status "tersedia"), false jika gagal.
     */
    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        // TODO: Implementasi pinjam buku
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                if (buku[3].equalsIgnoreCase("tersedia")) {
                    buku[3] = "dipinjam";
                    return true;
                } else {
                    return false; // Sudah dipinjam
                }
            }
        }
        return false; // Buku tidak ditemukan
    }

    /**
     * Mengubah status buku menjadi "tersedia".
     * @param daftarBuku Daftar buku ([judul, pengarang, tahun, status]).
     * @param judul Judul buku yang akan dikembalikan.
     * @return true jika berhasil dikembalikan (status "dipinjam"), false jika gagal.
     */
    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        // TODO: Implementasi kembalikan buku
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                if (buku[3].equalsIgnoreCase("dipinjam")) {
                    buku[3] = "tersedia";
                    return true;
                } else {
                    return false; // Status sudah tersedia
                }
            }
        }
        return false; // Buku tidak ditemukan
    }

    /**
     * Mencari buku berdasarkan judul.
     * @param daftarBuku Daftar buku ([judul, pengarang, tahun, status]).
     * @param judul Judul buku yang dicari.
     * @return Array String buku jika ditemukan, atau null.
     */
    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        // TODO: Implementasi cari buku
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                return buku;
            }
        }
        return null;
    }

    /**
     * Menghitung rata-rata dari daftar nilai.
     * @param values ArrayList nilai integer.
     * @return Nilai rata-rata dalam double.
     */
    public static double hitungRataRata(ArrayList<Integer> values) {
        // TODO: Hitung rata-rata
        if (values.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int val : values) {
            sum += val;
        }
        return (double) sum / values.size();
    }
}