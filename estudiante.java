import java.util.Scanner;
public class estudiante {
    private double[][] notas = new double[2][3];

    public void calcularPromedio() {
        Scanner lea = new Scanner(System.in);

        System.out.println("=== Registro de notas de estudiantes ===");

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Ingresando notas para estudiante " + (i + 1));
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print("Ingresa nota " + (j + 1) + ": ");
                notas[i][j] = lea.nextDouble();
            }
        }

        for (int i = 0; i < notas.length; i++) {
            double suma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                suma += notas[i][j];
            }
            double promedio = suma / notas[i].length;
            System.out.println("Promedio del estudiante " + (i + 1) + ": " + promedio);

            // Condicional
            if (promedio >= 3.0) {
                System.out.println("✅ Aprobado");
            } else {
                System.out.println("❌ Reprobado");
            }
        }
    }
}
