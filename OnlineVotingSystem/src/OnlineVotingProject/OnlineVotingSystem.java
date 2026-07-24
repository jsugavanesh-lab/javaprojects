package OnlineVotingProject;


	import java.util.*;

	public class OnlineVotingSystem {

	    static HashMap<String, User> users = new HashMap<>();
	    static HashMap<String, Boolean> votedStatus = new HashMap<>();
	    static HashMap<String, Integer> votes = new HashMap<>();

	    static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {

	        votes.put("John", 0);
	        votes.put("Alice", 0);
	        votes.put("David", 0);

	        while (true) {

	            System.out.println("\n1.Register");
	            System.out.println("2.Login & Vote");
	            System.out.println("3.Results");
	            System.out.println("4.Exit");

	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    register();
	                    break;

	                case 2:
	                    login();
	                    break;

	                case 3:
	                    displayResults();
	                    break;

	                case 4:
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid Choice");
	            }
	        }
	    }

	    static void register() {

	        System.out.print("Username: ");
	        String username = sc.next();

	        System.out.print("Password: ");
	        String password = sc.next();

	        users.put(username, new User(username, password));
	        votedStatus.put(username, false);

	        System.out.println("Registration Successful");
	    }

	    static void login() {

	        System.out.print("Username: ");
	        String username = sc.next();

	        System.out.print("Password: ");
	        String password = sc.next();

	        if (!users.containsKey(username)) {
	            System.out.println("User not found");
	            return;
	        }

	        User user = users.get(username);

	        if (!user.getPassword().equals(password)) {
	            System.out.println("Wrong Password");
	            return;
	        }

	        try {
	            castVote(username);
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }

	    static void castVote(String username) throws Exception {

	        if (votedStatus.get(username)) {
	            throw new Exception("You have already voted!");
	        }

	        System.out.println("\nCandidates");

	        int i = 1;
	        ArrayList<String> names = new ArrayList<>();

	        for (String candidate : votes.keySet()) {
	            System.out.println(i + ". " + candidate);
	            names.add(candidate);
	            i++;
	        }

	        System.out.print("Choose Candidate: ");
	        int choice = sc.nextInt();

	        if (choice < 1 || choice > names.size()) {
	            System.out.println("Invalid Candidate");
	            return;
	        }

	        String selected = names.get(choice - 1);

	        votes.put(selected, votes.get(selected) + 1);

	        votedStatus.put(username, true);

	        System.out.println("Vote Cast Successfully");
	    }

	    static void displayResults() {

	        System.out.println("\nElection Results");

	        String winner = "";
	        int maxVotes = -1;

	        for (String candidate : votes.keySet()) {

	            System.out.println(candidate + " : " + votes.get(candidate));

	            if (votes.get(candidate) > maxVotes) {
	                maxVotes = votes.get(candidate);
	                winner = candidate;
	            }
	        }

	        System.out.println("\nFinalist/Winner: " + winner);
	    }
	}


