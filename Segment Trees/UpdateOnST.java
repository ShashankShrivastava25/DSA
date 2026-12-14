public class UpdateOnST {
    static int tree[];

    public static void init(int n) {
        tree = new int[4 * n];
    }

    public static int buildST(int arr[], int i, int start, int end) {
        if (start == end) {
            tree[i] = arr[start];
            return tree[i];
        }
        int mid = (start + end) / 2;
        int left = buildST(arr, 2 * i + 1, start, mid);
        int right = buildST(arr, 2 * i + 2, mid + 1, end);
        tree[i] = left + right;
        return tree[i];
    }

    public static void updateST(int arr[], int idx, int newVal) {
        int diff = newVal - arr[idx];
        arr[idx] = newVal;
        updateUtil(0, 0, arr.length - 1, idx, diff);
    }

    public static void updateUtil(int i, int si, int sj, int idx, int diff) { // TC O(logn)
        if (idx < si || idx > sj) { // do not lies in range si to sj
            return;
        } else { // lies in range
            tree[i] += diff;
            if (si != sj) {
                int mid = (si + sj) / 2;
                updateUtil(2 * i + 1, si, mid, idx, diff);
                updateUtil(2 * i + 2, mid + 1, sj, idx, diff);
            }
        }
    }

    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
        int n = arr.length;
        init(n);
        buildST(arr, 0, 0, n - 1);

        for (int i = 0; i < tree.length; i++) {
            System.out.print(tree[i] + " ");
        }

        System.out.println();

        int idx = 2; // index at which we have to change the value
        int newVal = 2; // new value

        updateST(arr, idx, newVal);

        for (int i = 0; i < tree.length; i++) {
            System.out.print(tree[i] + " ");
        }
    }
}
