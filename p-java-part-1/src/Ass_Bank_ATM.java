import java.util.Scanner;

public class Ass_Bank_ATM {

    static final int PW = 1234;

    // 메뉴 보여주기
    public static void PrintMenu(int menu){
        System.out.println("============== ATM ==============");
        System.out.println("[1]입금 [2]출금 [3]잔액 조회 [4]종료");
        System.out.println("=================================");
        System.out.println("원하는 업무를 선택하세요.");
    }

    //메뉴 입력받기
    public static int InputMenu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("원하는 업무를 선택하세요");
        return sc.nextInt();
    }

    public static int Deposit(int money, int balance){
        return money + balance;
    }

    static void main(String[] args) {

        int menu = 0;

        int money = 0;
        int balance = 0;

        //메뉴 출력하기
        PrintMenu(menu);

        while(true){
            switch (InputMenu()){
                case 1:
                    int result = Deposit(money, balance);
                    break;
                case 2:
                    break;
                case 3:
                    System.out.println("현재 잔액은 " + balance + "원입니다.");
                    break;
                case 4:
                    System.out.println("이용해 주셔서 감사합니다.");
                    return;
            }
        }
    }
}
