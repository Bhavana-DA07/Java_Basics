public class MergeSort {
    public static void main(String[] args) {

        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};

        int n1 = a.length;
        int n2 = b.length;

        int[] c = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        // merge logic
        while (i < n1 && j < n2) {
            if (a[i] < b[j]) {
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }
            k++;
        }

        // copy remaining elements
        while (i < n1) {
            c[k] = a[i];
            i++;
            k++;
        }

        while (j < n2) {
            c[k] = b[j];
            j++;
            k++;
        }

        // print merged array
        for (int x = 0; x < c.length; x++) {
            System.out.print(c[x] + " ");
        }
    }
}