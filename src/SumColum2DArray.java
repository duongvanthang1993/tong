import java.util.Scanner;

public class SumColum2DArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("nhap so hang cua mang: ");
        int rows = scanner.nextInt();
        System.out.print("nhap so cot cua mang: ");
        int cols = scanner.nextInt();

        double[][] matrix = new double[rows][cols];

        System.out.println("nhap phan tu cho mang");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("nhap phan tu tai vi tri [" + i + "][" + j + "]");
                matrix[i][j] = scanner.nextDouble();
            }

        }
        System.out.println("\n nhap thu tu cua cot ban tinh tong (tu 0 den" + (cols - 1) + "):");
        int targetCol = scanner.nextInt();

        if (targetCol < 0 || targetCol >= cols) {
            System.out.println("cot cua ban ko on tai torng mang");

        } else {
            double sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += matrix[i][targetCol];
            }
            System.out.println(" tong ca phan tu trong cot " + targetCol + "la " + sum);
        }
        scanner.close();

    }
}
