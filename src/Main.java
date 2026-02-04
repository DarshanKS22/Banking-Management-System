import java.util.Scanner;
import service.BankingService;

public class Main {

    public static void main(String[] args) {

        BankingService service = new BankingService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== BANKING SYSTEM ======");
            System.out.println("1. Add Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money");
            System.out.println("6. View Transactions");
            System.out.println("7. View Transfer History (Date Range)");
            System.out.println("8. View All Customers");
            System.out.println("9. View All Accounts");
            System.out.println("10. View Customer Accounts");
            System.out.println("11. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                // 1️⃣ ADD CUSTOMER
                case 1: {
                    System.out.print("Enter Customer ID: ");
                    int custId = sc.nextInt();
                    sc.nextLine();

                    if (custId <= 0) {
                        System.out.println("Customer ID must be positive.");
                        break;
                    }

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine().trim();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine().trim();

                    if (name.isEmpty() || phone.isEmpty()) {
                        System.out.println("Name and phone number cannot be empty.");
                        break;
                    }

                    service.addCustomer(custId, name, phone);
                    break;
                }

                // 2️⃣ CREATE ACCOUNT
                case 2: {
                    System.out.print("Enter Account ID: ");
                    int accId = sc.nextInt();

                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();
                    sc.nextLine();

                    if (accId <= 0 || customerId <= 0) {
                        System.out.println("IDs must be positive.");
                        break;
                    }

                    System.out.print("Enter Account Type (SAVINGS/CURRENT): ");
                    String type = sc.nextLine().trim().toUpperCase();

                    if (!type.equals("SAVINGS") && !type.equals("CURRENT")) {
                        System.out.println("Invalid account type.");
                        break;
                    }

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    if (balance < 0) {
                        System.out.println("Initial balance cannot be negative.");
                        break;
                    }

                    service.createAccount(accId, customerId, type, balance);
                    break;
                }

                // 3️⃣ DEPOSIT
                case 3: {
                    System.out.print("Enter Account ID: ");
                    int depAcc = sc.nextInt();

                    System.out.print("Enter Amount to Deposit: ");
                    double depAmt = sc.nextDouble();

                    if (depAcc <= 0 || depAmt <= 0) {
                        System.out.println("Account ID and amount must be positive.");
                        break;
                    }

                    service.deposit(depAcc, depAmt);
                    break;
                }

                // 4️⃣ WITHDRAW
                case 4: {
                    System.out.print("Enter Account ID: ");
                    int wAcc = sc.nextInt();

                    System.out.print("Enter Amount to Withdraw: ");
                    double wAmt = sc.nextDouble();

                    if (wAcc <= 0 || wAmt <= 0) {
                        System.out.println("Account ID and amount must be positive.");
                        break;
                    }

                    service.withdraw(wAcc, wAmt);
                    break;
                }

                // 5️⃣ TRANSFER
                case 5: {
                    System.out.print("Enter From Account ID: ");
                    int fromAcc = sc.nextInt();

                    System.out.print("Enter To Account ID: ");
                    int toAcc = sc.nextInt();

                    System.out.print("Enter Transfer Amount: ");
                    double tAmt = sc.nextDouble();

                    if (fromAcc <= 0 || toAcc <= 0 || tAmt <= 0) {
                        System.out.println("IDs and amount must be positive.");
                        break;
                    }

                    service.transfer(fromAcc, toAcc, tAmt);
                    break;
                }

                // 6️⃣ VIEW TRANSACTIONS
                case 6: {
                    System.out.print("Enter Account ID: ");
                    int viewAcc = sc.nextInt();

                    if (viewAcc <= 0) {
                        System.out.println("Account ID must be positive.");
                        break;
                    }

                    service.viewTransactions(viewAcc);
                    break;
                }

                // 7️⃣ TRANSFER RANGE QUERY
                case 7: {
                    System.out.print("Enter Account ID: ");
                    int accId1 = sc.nextInt();
                    sc.nextLine();

                    if (accId1 <= 0) {
                        System.out.println("Account ID must be positive.");
                        break;
                    }

                    System.out.print("Enter Start Date (YYYY-MM-DD): ");
                    String startDate = sc.nextLine().trim();

                    System.out.print("Enter End Date (YYYY-MM-DD): ");
                    String endDate = sc.nextLine().trim();

                    if (startDate.isEmpty() || endDate.isEmpty()) {
                        System.out.println("Dates cannot be empty.");
                        break;
                    }

                    service.viewTransferHistoryByDate(accId1, startDate, endDate);
                    break;
                }

                // 8️⃣ VIEW ALL CUSTOMERS
                case 8:
                    service.viewAllCustomers();
                    break;

                // 9️⃣ VIEW ALL ACCOUNTS
                case 9:
                    service.viewAllAccounts();
                    break;

                // 🔟 VIEW CUSTOMER ACCOUNTS
                case 10: {
                    System.out.print("Enter Customer ID: ");
                    int custId2 = sc.nextInt();

                    if (custId2 <= 0) {
                        System.out.println("Customer ID must be positive.");
                        break;
                    }

                    service.viewAccountsByCustomerId(custId2);
                    break;
                }

                // EXIT
                case 11:
                    System.out.println("Thank you for using Banking System.");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
