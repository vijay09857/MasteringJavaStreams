package TopKBottomKInterviewQuestions;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TopKBottomKInterviewQuestions {

    // 1 Top K most frequent words

    public static List<Map.Entry<String, Long>> topKFrequentWords(String text, int k) {
        return Arrays.stream(text.split(" "))
                .filter(word->!word.isEmpty())
                .collect(Collectors.groupingBy(e->e,Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(k)
                .collect(Collectors.toList());
    }

    // 2 Bottom K cheapest product by price
    public record Product(String sku, double price) {
    }

    public static List<Product> bottomKCheapestProducts(List<Product> products, int k) {

        return products.stream()
                .sorted(Comparator.comparingDouble(Product::price) // sorts asc , cheapest on top
                        .thenComparing(Product::sku))
                .limit(k)
                .collect(Collectors.toList());
    }
   //3  Top K highest salaries (unique salaries)

    public record Employee(int id, String name, double salary) {
    }

    public static List<Double> topKUniqueSalaries(List<Employee> employees, int k) {

       return employees.stream()
               .map(Employee::salary)
               .distinct()
               .sorted(Comparator.reverseOrder())
               .limit(k).
               collect(Collectors.toList());
    }

    // 4 Top K longest strings; tie-breaker alphabetical
    public static List<String> topKLongestStrings(List<String> list, int k) {
        return list.stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparingInt(String::length).reversed()
                        .thenComparing(Function.identity()))
                .limit(k)
                .collect(Collectors.toList());
    }

    // 5 Bottom K smallest unique integers (handle duplicates)

    public static List<Integer> bottomKSmallestUnique(List<Integer> nums, int k) {
        return nums.stream()
                .filter(Objects::nonNull)
                .distinct()
                .sorted()
                .limit(k)
                .collect(Collectors.toList());
    }

    // Analyse this later
   /* public static List<Product> bottomKCheapestProducts(List<Product> products, int k) {

        if (k <= 0 || products == null || products.isEmpty()) {
            return List.of();
        }

        // Max heap: most expensive product at the top
        PriorityQueue<Product> maxHeap =
                new PriorityQueue<>(
                        Comparator.comparingDouble(Product::price)
                                .reversed()
                                .thenComparing(Product::sku)
                );

        for (Product product : products) {
            maxHeap.offer(product);

            if (maxHeap.size() > k) {
                maxHeap.poll(); // remove the most expensive among K
            }
        }

        // Convert heap to list (not sorted yet)
        List<Product> result = new ArrayList<>(maxHeap);

        // Optional: sort final result for presentation
        result.sort(
                Comparator.comparingDouble(Product::price)
                        .thenComparing(Product::sku)
        );

        return result;
    } */

}
