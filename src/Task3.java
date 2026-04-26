public class Task3 {

    public static void main(String[] args) {
        Account account = new Account("Neeraj", 500, "PL123456789");

        try {
            account.transfer(1000);
        } catch (NotEnoughMoneyException e) {
            System.out.println("NotEnoughMoneyException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            System.out.println("Current balance: " + account.getBalance());
        }
    }
}