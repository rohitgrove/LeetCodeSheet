public class CountOfGreaterElementsToTheRight {
    public static int[] countGreater(int[] arr, int[] query) {
        int ans[] = new int[query.length];

        int idx = 0;

        while (idx < query.length) {
            int ele = arr[query[idx]];
            int count = 0;
            for (int i = query[idx]; i < arr.length; i++) {
                if (ele < arr[i]) {
                    count++;
                }
            }
            ans[idx] = count;

            idx++;
        }

        return ans;
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr1[] = { 5, 2, 10, 4 }, query1[] = { 0, 1 };
        printArr(countGreater(arr1, query1));

        int arr2[] = { 1, 3, 6, 5, 8, 9, 13, 4 }, query2[] = { 0, 1, 5 };
        printArr(countGreater(arr2, query2));

        int arr3[] = { 1, 2, 3, 4 }, query3[] = { 0, 1, 2, 3 };
        printArr(countGreater(arr3, query3));
    }
}
