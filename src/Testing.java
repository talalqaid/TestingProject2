public class Testing {
    public static void main(String[] args) {
        int[][] arr = { {1, 2, 3, 4, 5},
                        {4, 5, 6, 8, 9},
                        {7, 8, 9, 8, 5},
                        {2, 3, 4, 5, 6},
                        {8, 6, 4, 3, 2} };
    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr[i].length; j++) {
            if (i < j) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
    }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
                }
                System.out.print("\n ");
            }
    }

}
