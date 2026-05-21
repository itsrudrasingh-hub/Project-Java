import java.util.Scanner;

class Candidate {
    String name;
    int votes;

    Candidate(String name) {
        this.name = name;
        votes = 0;
    }

    void addVote() {
        votes++;
    }
}

class VotingSystem {
    Candidate c1;
    Candidate c2;

    String votedIds[] = new String[100];
    int count = 0;

    VotingSystem() {
        c1 = new Candidate("Alice");
        c2 = new Candidate("Bob");
    }

    boolean alreadyVoted(String id) {
        for (int i = 0; i < count; i++) {
            if (votedIds[i].equals(id)) {
                return true;
            }
        }
        return false;
    }

    void vote(String id, int choice) {

        if (alreadyVoted(id)) {
            System.out.println("Already Voted");
            return;
        }

        votedIds[count] = id;
        count++;

        if (choice == 1) {
            c1.addVote();
        } else if (choice == 2) {
            c2.addVote();
        } else {
            System.out.println("Invalid Choice");
        }

        System.out.println("Vote Cast Successfully");
    }

    void showResults() {

        System.out.println("\nResults:");
        System.out.println(c1.name + " : " + c1.votes);
        System.out.println(c2.name + " : " + c2.votes);

        if (c1.votes > c2.votes) {
            System.out.println("Winner is " + c1.name);
        } else if (c2.votes > c1.votes) {
            System.out.println("Winner is " + c2.name);
        } else {
            System.out.println("Match Draw");
        }
    }
}

public class Solution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VotingSystem vs = new VotingSystem();

        while (true) {

            System.out.println("\n1. Vote");
            System.out.println("2. Results");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {

                System.out.print("Enter Voter ID: ");
                String id = sc.next();

                System.out.println("1. Alice");
                System.out.println("2. Bob");

                System.out.print("Enter candidate choice: ");
                int choice = sc.nextInt();

                vs.vote(id, choice);

            } else if (ch == 2) {

                vs.showResults();

            } else if (ch == 3) {

                System.out.println("Exiting...");
                break;

            } else {

                System.out.println("Invalid Option");
            }
        }
    }
}