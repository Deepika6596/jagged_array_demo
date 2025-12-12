import java.util.Scanner;

class JaggedArrayDemo {
    public static void main(String args[]) {
        int[][] jaggedArray;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows for the jagged array: ");
        int numRows = sc.nextInt();
        jaggedArray = new int[numRows][];

        for (int i = 0; i < numRows; i++) {
            System.out.print("Enter the number of columns for row " + i + ": ");
            int numCols = sc.nextInt();
            jaggedArray[i] = new int[numCols];
        }

        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                System.out.print("Enter the element at [" + i + "][" + j + "]: ");
                jaggedArray[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nJagged Array:");
        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                System.out.print(jaggedArray[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
