package mlidm1;

public class mlidm1 {

    String[] array1, array2;
    boolean validArrays = false;
    String errors = "";

    public mlidm1(String inputArray1, String inputArray2) {
        array1 = inputArray1.split(" ");
        array2 = inputArray2.split(" ");
    }

    public boolean validateArrays() {
        errors = "";
        for (String item : array1) {
            if (item.length() != 4 || !isLetter(item.charAt(0)) || !isEvenDigit(item.charAt(1))
                    || !isDigit(item.charAt(2)) || !isLetter(item.charAt(3))) {
                errors += "Ошибка в первом массиве в элементе " + item;
            }
        }

        for (String item : array2) {
            if (item.length() != 4 || !isLetter(item.charAt(0)) || !isEvenDigit(item.charAt(1))
                    || !isDigit(item.charAt(2)) || !isLetter(item.charAt(3))) {
                errors += "Ошибка во втором массиве в элементе " + item;
            }
        }

        if (errors.equals(""))
            validArrays = true;

        return validArrays;
    }

    private boolean isLetter(char ch) {
        return (ch >= 'a' && ch <= 'z');
    }

    private boolean isDigit(char ch) {
        return ch >= '0' && ch <= '9';
    }

    private boolean isEvenDigit(char ch) {
        int value = ch - '0';
        return value % 2 == 0;
    }

    public String unificationArrays() {
        String result = "";
        if (validArrays) {
            for (String item : array1) {
                if (result.indexOf(item) == -1) {
                    result += item + " ";
                }
            }
            for (String item : array2) {
                if (result.indexOf(item) == -1) {
                    result += item + " ";
                }
            }
        }

        return result;
    }

    public String peresechenie() {
        String inter = "";
        for (String item1 : array1) {
            for (String item2 : array2) {
                if (item1.equals(item2)) {
                    inter += item1 + " ";
                }
            }
        }
        return inter;
    }
    public String sym() {
        String sym = "";

        for (String item1 : array1) {
            boolean foundInArray2 = false;

            for (String item2 : array2) {
                if (item1.equals(item2)) {
                    foundInArray2 = true;
                    break;
                }
            }

            if (!foundInArray2 && !sym.contains(item1)) {
                sym = sym + item1 + " ";
            }
        }

        for (String item2 : array2) {
            boolean foundInArray1 = false;

            for (String item1 : array1) {
                if (item2.equals(item1)) {
                    foundInArray1 = true;
                    break;
                }
            }
            if (!foundInArray1 && !sym.contains(item2)) {
                sym = sym + item2 + " ";
            }
        }

        return sym;
    }
    public String complementAB() {
        String complement = "";

        for (String item1 : array1) {
            boolean foundInArray2 = false;

            for (String item2 : array2) {
                if (item1.equals(item2)) {
                    foundInArray2 = true;
                    break;
                }
            }

            if (!foundInArray2) {
                complement += item1 + " ";
            }
        }

        return complement;
    }
    public String complementBA() {
        String complement = "";

        for (String item2 : array2) {
            boolean foundInArray1 = false;

            for (String item1 : array1) {
                if (item2.equals(item1)) {
                    foundInArray1 = true;
                    break;
                }
            }

            if (!foundInArray1) {
                complement += item2 + " ";
            }
        }

        return complement;
    }
}