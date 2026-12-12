
class Bank {
    void bankName() {
        System.out.println("SBI Bank");
    }
}

class Account extends Bank {
    void accountType() {
        System.out.println("Savings Account");
    }
}

class Customer extends Account {
    void customerName() {
        System.out.println("Customer: Sindhu");
    }
}

public class Main {
    public static void main(String[] args) {
        Customer c = new Customer();

        c.bankName();
        c.accountType();
        c.customerName();
    }
}
