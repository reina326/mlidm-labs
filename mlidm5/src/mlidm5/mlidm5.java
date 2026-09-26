package mlidm5;

public class mlidm5 {

    // Метод для умножения двух матриц
    private static int[][] multiplyMatrices(int[][] a, int[][] b) {
        int n = a.length; 
        int[][] result = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                result[i][j] = 0;
                for (int k = 0; k < n; k++) {  // Вычисление элемента result[i][j]
                    result[i][j] += a[i][k] * b[k][j];
                }
                if (result[i][j] > 1) {
                    result[i][j] = 1;
                }
            }
        }
        return result;
    }

    // Метод для вычисления матрицы достижимости
    public static String[] calculateReachabilityMatrix(String matrixInput) {
        String[] rows = matrixInput.split("\n");  // Разделение входной строки на строки матрицы
        int n = rows.length;
        int[][] adj = new int[n][n]; //матрица смежности
        int[][] currentPower = new int[n][n]; //матрица текущей степени
        int[][] reachabilityMatrix = new int[n][n]; //матрица достижимости

        //Инициализация матриц
        for (int i = 0; i < n; i++) {
            String[] elements = rows[i].trim().split("\\s+"); //Разделение строки на элементы
            for (int j = 0; j < n; j++) {
                int value = Integer.parseInt(elements[j]);  // Преобразование строки в целое число
                adj[i][j] = value;
                currentPower[i][j] = value;
                reachabilityMatrix[i][j] = value;
            }
        }

        // Формирование строки результата для m^1
        String powersResult = "m^1:\n" + matrixToString(currentPower) + "\n";

        // Вычисление m^2, m^3, ..., m^n и обновление матрицы достижимости
        for (int step = 2; step <= n; step++) {
            currentPower = multiplyMatrices(currentPower, adj);  // Умножение матрицы на саму себя
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // Обновление матрицы достижимости
                    reachabilityMatrix[i][j] = Math.min(reachabilityMatrix[i][j] + currentPower[i][j], 1);
                }
            }
            // Добавление текущей степени матрицы в результат
            powersResult += "m^" + step + ":\n" + matrixToString(currentPower) + "\n";
        }

        String reachabilityResult = "Матрица достижимости:\n" + matrixToString(reachabilityMatrix);
        return new String[]{powersResult.trim(), reachabilityResult.trim()};
    }

    // Метод для форматирования матрицы в строку
    private static String matrixToString(int[][] matrix) {
        String result = "";
        for (int[] row : matrix) {
            for (int element : row) {
                result += element + " ";
            }
            result = result.trim() + "\n";  // Удаление лишнего пробела и добавление новой строки
        }
        return result.trim();  // Удаление последней новой строки и возврат результата
    }
}
