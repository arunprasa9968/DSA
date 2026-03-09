import java.util.Scanner;

public class waveform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of rows:");
        int row = sc.nextInt();

        System.out.println("Enter number of columns:");
        int col = sc.nextInt();

        int matrix[][] = new int[row][col];

        // Input matrix
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        // Waveform Traversal
        for(int i = 0; i < row; i++){
            if(i % 2 == 0){  // Even row → Left to Right
                for(int j = 0; j < col; j++){
                    System.out.print(matrix[i][j] + " ");
                }
            } else {         // Odd row → Right to Left
                for(int j = col - 1; j >= 0; j--){
                    System.out.print(matrix[i][j] + " ");
                }
            }
        }

        sc.close();
    }
}