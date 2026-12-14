public class MinElementQueries {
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
        tree[i] = Math.min(left, right);
        return tree[i];
    }

    public static int getMin(int arr[], int qi, int qj) { // give min val for subarray [i,j]
        int n = arr.length;
        return getMinUtil(0, 0, n - 1, qi, qj);
    }

    public static int getMinUtil(int i, int si, int sj, int qi, int qj) { // TC O(logn)
        if (qj < si || qi > sj) { // non overlapping
            return Integer.MAX_VALUE;
        } else if (si >= qi && sj <= qj) { // complete overlapping
            return tree[i];
        } else { // partial overlapping
            int mid = (si + sj) / 2;
            int left = getMinUtil(2 * i + 1, si, mid, qi, qj);
            int right = getMinUtil(2 * i + 2, mid + 1, sj, qi, qj);
            return Math.min(left, right);
        }
    }

    public static void updateST(int arr[], int idx, int newVal) {
        arr[idx] = newVal;
        updateUtil(0, 0, arr.length - 1, idx, newVal);
    }

    public static void updateUtil(int i, int si, int sj, int idx, int newVal) { // TC O(logn)
        if (idx < si || idx > sj) { // do not lies in range si to sj
            return;
        } 
        
        if (si == sj) {
            tree[i] = newVal;
            return;
        }

        int mid = (si + sj) / 2;

        updateUtil(2 * i + 1, si, mid, idx, newVal);
        updateUtil(2 * i + 2, mid + 1, sj, idx, newVal);

        tree[i] = Math.min(tree[2 * i + 1], tree[2 * i + 2]);

    }

    public static void main(String args[]) {
        int arr[] = { 6, 8, -1, 2, 17, 1, 3, 3, 2, 4 };
        int n = arr.length;
        init(n);
        buildST(arr, 0, 0, n - 1);

        for (int i = 0; i < tree.length; i++) {
            System.out.print(tree[i] + " ");
        }

        System.out.println();

        System.out.println(getMin(arr, 2, 5));

        int idx = 2; // index at which we have to change the value
        int newVal = 2; // new value

        updateST(arr, idx, newVal);

        for (int i = 0; i < tree.length; i++) {
            System.out.print(tree[i] + " ");
        }

    }
}
