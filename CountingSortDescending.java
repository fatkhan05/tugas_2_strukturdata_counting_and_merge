public class CountingSortDescending {

    public static void countingSort(int[] arr) {
        int max = arr[0];

        // Cari nilai maksimum
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }

        int[] count = new int[max + 1];

        // Menghitung frekuensi setiap nilai
        for (int value : arr) {
            count[value]++;
        }

        // Mengisi kembali array dalam urutan descending
        int index = 0;
        for (int i = max; i >= 0; i--) {
            while (count[i] > 0) {
                arr[index] = i;
                index++;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        int[] data = {12, 7, 25, 30, 18, 10, 5, 22};

        System.out.println("Data sebelum diurutkan:");
        for (int d : data) System.out.print(d + " ");

        countingSort(data);

        System.out.println("\nData setelah diurutkan (Descending):");
        for (int d : data) System.out.print(d + " ");
    }
}
