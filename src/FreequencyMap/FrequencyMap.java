package FreequencyMap;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.Map.Entry.comparingByValue;

public class FrequencyMap {

    public static Map<Character,Long> charFrequencyPreserveOrder(String s){
        Map<Character,Long> res = new HashMap<>();

        res = s.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        return res;
    }

    public static Map<String,Long> wordFrequencyIgnoreCase(String sentence) {
        return Arrays.stream(sentence.toLowerCase().split(" "))
                .filter(w->!w.isEmpty())
                .collect(Collectors.groupingBy(e->e,LinkedHashMap::new,Collectors.counting()));
    }

    public static Optional<Character> firstNonRepeatedChar(String s){
        return s.chars()
                .mapToObj(ch->(char)ch)
                .collect(Collectors.groupingBy(e->e,LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream().filter(e->e.getValue()==1L)
                .map(Map.Entry::getKey)
                .findFirst();
    }

    public List<Map.Entry<String,Long>> topKFrequentWords(String text,int k){
       return Arrays.stream(text.split(" "))
               .filter(w -> !w.isBlank())
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
               .sorted(
                     Map.Entry.<String,Long>comparingByValue(Comparator.reverseOrder())
                             .thenComparing(Map.Entry.comparingByKey())
               )
                .limit(k)
                .collect(Collectors.toList());
    }

    public static Map<String,Long> duplicatesWithCount(List<String> items) {
        return items.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e->e.getValue()>1)
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
    }
}
