package mlidm2;

import java.util.ArrayList;
import java.util.List;

public class mlidm2 {
    private List<List<String>> pairs;
    private String[] pairStrings;

    public mlidm2(String input) {
        pairs = new ArrayList<>();
        pairStrings = input.split("\\s+");
        for (String pairString : pairStrings) {
            String[] pair = pairString.split("\\|");
            List<String> pairList = new ArrayList<>();
            pairList.add(pair[0]);
            pairList.add(pair[1]);
            pairs.add(pairList);
        }
    }

    public boolean validate() {
        try {
            // Проверка валидности данных
            String regex = "^[a-z]+\\|[a-z]+( [a-z]+\\|[a-z]+)*$";
            for (String pairString : pairStrings) {
                if (!pairString.matches(regex)) {
                    return false;
                }
            }
            return true;
        } catch (ArrayIndexOutOfBoundsException e) {
            return false;
        }
    }

    public boolean isReflexive() {
        // Проверка рефлексивности
        for (List<String> pair : pairs) {
            String first = pair.get(0);
            String second = pair.get(1);
            if (!pairs.contains(List.of(first, first)) || !pairs.contains(List.of(second, second))) {
                return false;
            }
        }
        return true;
    }

    public boolean isSymmetric() {
    	if (pairs.size() < 2) {
        	return false;
        }
        // Проверка симметричности для всех пар
        for (List<String> pair : pairs) {
            String first = pair.get(0);
            String second = pair.get(1);
            
            if (!first.equals(second)) { //если элементы пары не равны
                if (!pairs.contains(List.of(second, first))) { //если не обратной пары
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isAntisymmetric() {
        if (pairs.size() < 2) {
        	return false;
        }
        // Проверка кососимметричности
        for (List<String> pair1 : pairs) {
            String first = pair1.get(0);
            String second = pair1.get(1);
            if (!first.equals(second) && pairs.contains(List.of(second, first))) { //если элементы пары не равны и найдена обратная пара
                return false;
            }
        }
        return true;
    }

    public boolean isTransitive() {
        if (pairs.size() < 3) {
            return false;
        }
        
        for (List<String> pair1 : pairs) {
            String a = pair1.get(0);
            String b = pair1.get(1);
            
            if (a.equals(b)) continue; // Пропускаем рефлексивные пары
            
            for (List<String> pair2 : pairs) {
                String c = pair2.get(0);
                String d = pair2.get(1);
                
                if (b.equals(c)) {
                    boolean foundTransitivePair = false;
                    
                    for (List<String> pair3 : pairs) {
                        if (pair3.get(0).equals(a) && pair3.get(1).equals(d)) {
                            foundTransitivePair = true;
                            break;
                        }
                    }
                    
                    if (!foundTransitivePair) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}