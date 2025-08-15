package Main;
import java.util.Random;
public class Soma_Matriz {
    public static void main(String[] args) {
        int[][] matrizA = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
 
        int[][] matrizB = {
            {10, 11, 12},
            {13, 14, 15},
            {16, 17, 18}
        };
 
        int[][] matrizResultado = new int[3][3];
 
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrizResultado[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }
 
        System.out.print("Resultado: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrizResultado[i][j] + " ");
            }
        }
    }
}
 