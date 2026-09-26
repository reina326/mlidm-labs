package mlidm3;

public class mlidm3 {

    public static String processInput(String input) {
        if (input.trim().isEmpty()) {
            return "Ошибка ввода: Пустая строка.";
        }

        String[] lines = input.split("\n");
        int rows = lines.length;
        int cols = lines[0].split(" ").length;
        int[][] relation = new int[rows][cols];

        StringBuilder resultText = new StringBuilder();

        try {
            for (int i = 0; i < rows; i++) {
                String[] row = lines[i].split(" ");
                for (int j = 0; j < cols; j++) {
                    relation[i][j] = Integer.parseInt(row[j]);
                }
            }

            if (validate(relation)) {
                if (isFunction(relation)) {
                    resultText.append("Является функцией.\n");
                    if (isInjective(relation)) {
                        resultText.append("Функция инъективна.\n");
                    } else {
                        resultText.append("Функция не инъективна.\n");
                    }

                    if (isSurjective(relation)) {
                        resultText.append("Функция сюръективна.\n");
                    } else {
                        resultText.append("Функция не сюръективна.\n");
                    }
                    if (isInjective(relation) && isSurjective(relation)) {
                        resultText.append("Функция - биекция.");
                    }
                } else {
                    resultText.append("Не является функцией.");
                }
            } else {
                resultText.append("Ошибка ввода матрицы. Функция должна быть задана матрицей из 0 и 1.\n");
            }
        } catch (NumberFormatException ex) {
            resultText.append("Ошибка ввода: Недопустимое значение в матрице.\n");
        } catch (ArrayIndexOutOfBoundsException ex) {
            resultText.append("Ошибка ввода: Недостаточно элементов в строке матрицы.\n");
        }

        return resultText.toString();
    }

    public static boolean isFunction(int[][] relation) {
        for (int i = 0; i < relation.length; i++) {
            int count = 0;
            for (int j = 0; j < relation[i].length; j++) {
                if (relation[i][j] == 1) {
                    count++;
                }
            }
            if (count != 1) {
                return false; // В строке найдено не ровно одно соответствие
            }
        }
        return true;
    }

    public static boolean isInjective(int[][] relation) {
        if (!isFunction(relation)) {
            return false; // Если не является функцией, то не инъективна
        }

        for (int j = 0; j < relation[0].length; j++) {
            int count = 0;
            for (int i = 0; i < relation.length; i++) {
                if (relation[i][j] == 1) {
                    count++;
                }
            }
            if (count > 1) {
                return false; // В столбце найдено более одного соответствия
            }
        }
        return true;
    }

    public static boolean isSurjective(int[][] relation) {
        if (!isFunction(relation)) {
            return false; // Если не является функцией, то не сюръективна
        }

        for (int j = 0; j < relation[0].length; j++) {
            boolean found = false;
            for (int i = 0; i < relation.length; i++) {
                if (relation[i][j] == 1) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false; // Найден столбец без соответствующего значения
            }
        }
        return true;
    }

    public static boolean validate(int[][] relation) {
        for (int i = 0; i < relation.length; i++) {
            for (int j = 0; j < relation[i].length; j++) {
                if (relation[i][j] != 0 && relation[i][j] != 1) {
                    return false; // Элемент матрицы не равен 0 или 1
                }
            }
        }
        return true;
    }
}