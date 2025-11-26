import java.util.*;

class Account {
    String accNo;
    String name;
    double balance;
    Account(String accNo, String name) { this.accNo = accNo; this.name = name; this.balance = 0; }
}

public class BankManagement{
    private static Map<String, Account> db = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Create 2.Deposit 3.Withdraw 4.Balance 5.List 6.Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1: create(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: balance(); break;
                case 5: list(); break;
                default: System.out.println("Thank u! visit Again"); return;
            }
        }
    }

    private static void create() {
        System.out.print("Account no: "); String no = sc.nextLine();
        if (db.containsKey(no)) { System.out.println("Exists"); return; }
        System.out.print("Name: "); String name = sc.nextLine();
        db.put(no, new Account(no, name));
        System.out.println("Created.");
    }

    private static Account getAcc() {
        System.out.print("Account no: "); String no = sc.nextLine();
        Account a = db.get(no);
        if (a==null) System.out.println("Not found.");
        return a;
    }

    private static void deposit() {
        Account a = getAcc(); if (a==null) return;
        System.out.print("Amount: "); double amt = sc.nextDouble(); sc.nextLine();
        if (amt<=0) { System.out.println("Invalid"); return; }
        a.balance += amt; System.out.println("Deposited. Balance: " + a.balance);
    }

    private static void withdraw() {
        Account a = getAcc(); if (a==null) return;
        System.out.print("Amount: "); double amt = sc.nextDouble(); sc.nextLine();
        if (amt<=0 || amt > a.balance) { System.out.println("Invalid/Insufficient"); return; }
        a.balance -= amt; System.out.println("Withdrawn. Balance: " + a.balance);
    }

    private static void balance() {
        Account a = getAcc(); if (a==null) return;
        System.out.println("Balance: " + a.balance);
    }

    private static void list() {
        System.out.println("Accounts:");
        db.values().forEach(acc -> System.out.println(acc.accNo + " | " + acc.name + " | " + acc.balance));
    }
}
