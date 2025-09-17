import java.util.*;

public class Recommender {
    public static void main(String[] args) {
        Map<String, List<String>> userPrefs = new HashMap<>();
        userPrefs.put("Alice", Arrays.asList("Laptop", "Phone"));
        userPrefs.put("Bob", Arrays.asList("Phone", "Headphones"));
        userPrefs.put("Charlie", Arrays.asList("Laptop", "Headphones", "Tablet"));
        userPrefs.put("David", Arrays.asList("Smartwatch", "Phone"));
        userPrefs.put("Eva", Arrays.asList("Laptop", "Tablet", "Camera"));

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name (Alice/Bob/Charlie/David/Eva): ");
        String target = sc.nextLine();

        if (!userPrefs.containsKey(target)) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("\n--- User Preferences ---");
        System.out.println(target + " likes: " + userPrefs.get(target));

        Set<String> recs = new HashSet<>();
        for (Map.Entry<String, List<String>> e : userPrefs.entrySet()) {
            if (!e.getKey().equals(target) && !Collections.disjoint(userPrefs.get(target), e.getValue())) {
                recs.addAll(e.getValue());
            }
        }
        recs.removeAll(userPrefs.get(target));

        System.out.println("\n--- Recommended for " + target + " ---");
        if (recs.isEmpty()) {
            System.out.println("No new recommendations found.");
        } else {
            for (String item : recs) {
                System.out.println("👉 " + item);
            }
        }
    }
}
