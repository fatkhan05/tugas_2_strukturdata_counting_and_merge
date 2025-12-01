public class MergeSortDescending {

    // Merge Sort adalah algoritma sorting yang bekerja dengan cara:

    // 1. Membagi array menjadi dua bagian → rekursif
    // 2. Mengurutkan masing-masing bagian
    // 3. Menggabungkan dua bagian yang sudah terurut


    public static void main(String[] args) {
        int[] data = {45, 12, 78, 34, 23, 67, 90, 10};

        System.out.println("Data sebelum diurutkan:");
        for (int d : data) System.out.print(d + " ");

        mergeSort(data, 0, data.length - 1);

        System.out.println("\nData setelah diurutkan (Descending):");
        for (int d : data) System.out.println(d + " ");
    }

    // Fungsi merge sort
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    // Fungsi merge untuk menggabungkan dua subarray (descending)
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        // Menggabungkan array secara descending
        while (i < n1 && j < n2) {
            if (L[i] >= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // Salin elemen sisa, untuk memastikan semua elemen dimasukkan
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

}