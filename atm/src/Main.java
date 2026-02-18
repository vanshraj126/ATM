import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class ATM {
        float balance;
        int PIN;

        ATM(int PIN){
            this.PIN = PIN;
        }

    public void checkpin(){
        System.out.println("Enter PIN");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if (PIN == x) {
            menu();
        } else {
            System.out.println("Invalid");
        }


    }

    public void menu() {
        System.out.println("1.ADD money");
        System.out.println("2.Withdraw");
        System.out.println("3. Check fund");
        System.out.println("4.exit");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n == 1) {
            addmoney();
        } else if (n == 2) {
            withdraw();
        } else if (n == 3) {
            checkfund();
        } else if (n==4) {
            return;
        } else {
            System.out.println("enter vaild opt ");
        }
    }

    public void addmoney() {
        System.out.println("Enter amt to add");
        Scanner sc = new Scanner(System.in);
        float s = sc.nextInt();
        balance = balance + s;
        menu();
    }
    public void withdraw(){
        System.out.println("Enter amt to withdraw");
        Scanner sc = new Scanner(System.in);
        float s = sc.nextInt();
        if (s<=balance){
            balance = balance - s;
            System.out.println("Successful" + "now, balance:" + balance);

        }else {
            System.out.println("invalid fund");

        }
        menu();
    }
    public void checkfund(){
        System.out.println(balance);
        menu();
    }




public class main{}

    public static void main(String[] args) {
        ATM obj = new ATM(0000);
        obj.checkpin();

    }
}