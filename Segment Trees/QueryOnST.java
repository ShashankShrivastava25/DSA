public class QueryOnST {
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

    public static int getSum(int arr[], int qi, int qj) {
        int n = arr.length;
        return getSumHelper(0, 0, n - 1, qi, qj);
    }

    public static int getSumHelper(int i, int si, int sj, int qi, int qj) { // TC O(logn)
        if (qj < si || qi > sj) { // non overlapping
            return 0;
        } else if (si >= qi && sj <= qj) { // complete overlapping
            return tree[i];
        } else { // partial overlapping
            int mid = (si + sj) / 2;
            int left = getSumHelper(2 * i + 1, si, mid, qi, qj);
            int right = getSumHelper(2 * i + 2, mid + 1, sj, qi, qj);
            return left + right;
        }
    }

    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
        int n = arr.length;
        init(n);
        buildST(arr, 0, 0, n - 1);

        System.out.print(getSum(arr, 2, 5));

    }
}
