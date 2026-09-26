package mlidm4;

public class mlidm4 {
    private int[][] adjacencyMatrix;
    private int numVertices;

    public mlidm4(int[][] matrix) {
        adjacencyMatrix = matrix;
        numVertices = matrix.length;
    }

    // Метод для проверки, что граф неориентированный
    public boolean isUndirected() {
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                if (adjacencyMatrix[i][j] != adjacencyMatrix[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public String dijkstra(int startVertex, int endVertex) {
        int[] distances = new int[numVertices]; // Массив для хранения расстояний от стартовой вершины
        boolean[] visited = new boolean[numVertices]; // Массив для отслеживания посещенных вершин
        int[] parents = new int[numVertices]; // Массив для хранения предков для восстановления пути

        // Инициализация массивов
        for (int i = 0; i < numVertices; i++) {
            distances[i] = Integer.MAX_VALUE;
            visited[i] = false;
            parents[i] = -1; // У всех вершин нет предков
        }

        distances[startVertex] = 0; // Расстояние от стартовой вершины до самой себя равно 0

        // Основной цикл алгоритма Дейкстры
        for (int count = 0; count < numVertices - 1; count++) {
            int u = findMinDistanceVertex(distances, visited); // Находим вершину с минимальным расстоянием
            visited[u] = true; // Помечаем вершину как посещенную

            // Обновляем значения расстояний соседних вершин
            for (int v = 0; v < numVertices; v++) {
                if (!visited[v] && adjacencyMatrix[u][v] != 0 && distances[u] != Integer.MAX_VALUE
                        && distances[u] + adjacencyMatrix[u][v] < distances[v]) {
                    distances[v] = distances[u] + adjacencyMatrix[u][v]; // Обновляем расстояние
                    parents[v] = u; // Обновляем предка
                }
            }
        }

        // Проверка, достигли ли конечной вершины
        if (distances[endVertex] == Integer.MAX_VALUE) {
            return "Ошибка: путь не найден.";
        }

        // Построение пути от startVertex до endVertex
        String path = buildPath(startVertex, endVertex, parents);
        return "Маршрут: " + path + ". Стоимость: " + distances[endVertex];
    }

    // Метод для нахождения вершины с минимальным расстоянием среди непосещенных
    private int findMinDistanceVertex(int[] distances, boolean[] visited) {
        int minDistance = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < numVertices; v++) {
            if (!visited[v] && distances[v] <= minDistance) {
                minDistance = distances[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    // Метод для построения пути от начальной до конечной вершины
    private String buildPath(int startVertex, int endVertex, int[] parents) {
        String path = "";
        int currentVertex = endVertex;

        while (currentVertex != -1) {
            path = (currentVertex + 1) + " " + path; // путь от конечной к начальной вершине
            currentVertex = parents[currentVertex]; // Переходим к предку
        }

        return path.trim(); // Убираем лишние пробелы
    }

    //метод для вычисления кратчайшего пути из текстового представления матрицы
    public static String calculateShortestPath(String matrixText, int startVertex, int endVertex) {
        // Разделяем текст на строки
        String[] rows = split(matrixText, '\n');
        int n = rows.length;
        int[][] matrix = new int[n][n];

        // Заполняем матрицу значениями из текста
        for (int i = 0; i < n; i++) {
            String[] cols = split(rows[i], ' ');
            for (int j = 0; j < n; j++) {
                matrix[i][j] = toInt(cols[j]);
            }
        }

        mlidm4 graph = new mlidm4(matrix);
        return graph.dijkstra(startVertex - 1, endVertex - 1); // Запускаем алгоритм Дейкстры и возвращаем результат
    }

    // функция для разделения строки на массив подстрок
    private static String[] split(String str, char delimiter) {
        int count = 1;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == delimiter) {
                count++;
            }
        }

        String[] parts = new String[count];
        int partIndex = 0;
        String currentPart = "";

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == delimiter) {
                parts[partIndex++] = currentPart;
                currentPart = "";
            } else {
                currentPart += str.charAt(i);
            }
        }

        parts[partIndex] = currentPart;
        return parts;
    }

    // функция для преобразования строки в целое число
    private static int toInt(String s) {
        int num = 0;
        for (int i = 0; i < s.length(); i++) {
            num = num * 10 + (s.charAt(i) - '0');
        }
        return num;
    }
}
