import java.util.*;

public class OnlineVotingSystem {

    static Scanner sc = new Scanner(System.in);

    static HashMap<String, Boolean> voters = new HashMap<>();
    static HashMap<String, Integer> candidates = new HashMap<>();

    public static void main(String[] args) {

        // voters list
        String[] voterArray = {
            "VOTER101", "VOTER102", "VOTER103"
        };

        for (String v : voterArray) {
            voters.put(v, false);
        }

        // candidates
        candidates.put("Alice", 0);
        candidates.put("Bob", 0);

        while (true) {

            System.out.println("\n===== ONLINE VOTING SYSTEM =====");
            System.out.println("1. Vote");
            System.out.println("2. View Results");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                vote();
            } else if (choice == 2) {
                showResults();
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    static void vote() {

        System.out.print("Enter Voter ID: ");
        String id = sc.nextLine().toUpperCase();

        if (!voters.containsKey(id)) {
            System.out.println("❌ Invalid Voter ID!");
            return;
        }

        if (voters.get(id)) {
            System.out.println("⚠️ Already voted!");
            return;
        }

        System.out.println("\nCandidates:");
        int i = 1;

        for (String name : candidates.keySet()) {
            System.out.println(i + ". " + name);
            i++;
        }

        System.out.print("Choose candidate number: ");
        int c = sc.nextInt();
        sc.nextLine();

        String selected = (String) candidates.keySet().toArray()[c - 1];

        candidates.put(selected, candidates.get(selected) + 1);
        voters.put(id, true);

        System.out.println("✅ Vote submitted for " + selected);
    }

    static void showResults() {

        System.out.println("\n===== RESULTS =====");

        for (Map.Entry<String, Integer> e : candidates.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}