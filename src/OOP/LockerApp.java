package OOP;

class Locker {
    private int money=60000;

    public void deposit(int amount){
        if(amount>0){
            money=money+amount;
        }
    }

    public void withdraw(int amount){
        if(amount>0 && amount<=money){
            money=money-amount;
        }
        else{
            System.out.println("Invalid withdrawl");
        }
    }

    public int checkbalance(){
        return money;
    }
}

class LockerApp{
    public static void main(String[] args) {
        Locker l=new Locker();

        System.out.println("Balance before deposit "+l.checkbalance());

        l.deposit(10000);

        System.out.println("Balance after deposit "+l.checkbalance());

        l.withdraw(0);

        System.out.println("Final balance after withdrawl "+l.checkbalance());

    }
}
