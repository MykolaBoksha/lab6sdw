import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import java.util.Scanner;

class SquareMatrix {
    private int[][] data;
    private int size;

    public SquareMatrix(int size) {
        this.size = size;
        this.data = new int[size][size];
    }

    public void fillRandomly() {
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                this.data[i][j] = rand.nextInt(9) + 1;
            }
        }
    }

    public SquareMatrix add(SquareMatrix other) {
        SquareMatrix result = new SquareMatrix(this.size);
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                result.data[i][j] = this.data[i][j] + other.data[i][j];
            }
        }
        return result;
    }

    public SquareMatrix multiply(SquareMatrix other) {
        SquareMatrix result = new SquareMatrix(this.size);
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                for (int k = 0; k < size; k++) {
                    result.data[i][j] += this.data[i][k] * other.data[k][j];
                }
            }
        }
        return result;
    }

    public void print() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.printf("%4d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
}

public class MatrixApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість матриць у списках: ");
        int listSize = scanner.nextInt();

        System.out.print("Введіть розмірність квадратної матриці (наприклад, 2 для 2x2): ");
        int matrixDimension = scanner.nextInt();

        LinkedList<SquareMatrix> list1 = new LinkedList<>();
        LinkedList<SquareMatrix> list2 = new LinkedList<>();
        LinkedList<SquareMatrix> sumList = new LinkedList<>();
        LinkedList<SquareMatrix> productList = new LinkedList<>();

        for (int i = 0; i < listSize; i++) {
            SquareMatrix m1 = new SquareMatrix(matrixDimension);
            m1.fillRandomly();
            list1.add(m1);

            SquareMatrix m2 = new SquareMatrix(matrixDimension);
            m2.fillRandomly();
            list2.add(m2);
        }

        Iterator<SquareMatrix> it1 = list1.iterator();
        Iterator<SquareMatrix> it2 = list2.iterator();

        while (it1.hasNext() && it2.hasNext()) {
            SquareMatrix m1 = it1.next();
            SquareMatrix m2 = it2.next();

            sumList.add(m1.add(m2));
            productList.add(m1.multiply(m2));
        }

        System.out.println("\n--- РЕЗУЛЬТАТИ ---");
        for (int i = 0; i < listSize; i++) {
            System.out.println("Пара матриць №" + (i + 1) + ":");
            System.out.println("Матриця A:");
            list1.get(i).print();

            System.out.println("Матриця B:");
            list2.get(i).print();

            System.out.println("Результат додавання (A + B):");
            sumList.get(i).print();

            System.out.println("Результат множення (A * B):");
            productList.get(i).print();

            System.out.println("-------------------------");
        }

        scanner.close();
    }
}