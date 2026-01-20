import java.util.*;

class prg {

    public static String change(String w) {
        String st = "";
        st = "" + w.charAt(0) + w.charAt(w.length() - 1);
        return (st);
    }

    public static String getMostFrequentCombinations(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "";
        }
        String words[] = input.trim().split("\\s+");
        // for (String i : words)
        // System.out.print(i + " ");
        Map<String, Integer> map = new HashMap<>();
        for (String word : words) {
            String newWord = change(word);
            // System.out.println(newWord);
            map.put(newWord, map.getOrDefault(newWord, 0) + 1);
        }
        System.out.println(map);

        String maxKey = "";
        int maxValue = Integer.MIN_VALUE;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxValue) {
                maxValue = entry.getValue();
                maxKey = entry.getKey();
            }
        }
        System.out.println("Max Value: " + maxValue);
        System.out.println("Key with Max Value: " + maxKey);

        return maxKey;
    }

    public static void main(String[] args) {
        System.out.println("hello");
        String input = "Hello   Hi  Hey Hola  Hi";
        System.out.println(getMostFrequentCombinations(input));
    }
}