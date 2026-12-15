import transaction.Account;
import reports.TransactionReport;

public class MainApplication
{
    public static void main(String args[])
    {
        Account a = new Account(101, 5000);

        a.deposit(2000);
        a.withdraw(500);

        TransactionReport r = new TransactionReport();
        r.generateReport(a);
    }
}