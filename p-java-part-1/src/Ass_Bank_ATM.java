import java.util.Scanner;

public class Ass_Bank_ATM {

    static final int PW = 1234;

    public static int InputPW(){
        Scanner sc = new Scanner(System.in);
        System.out.println("비밀번호를 입력하세요.");
        return sc.nextInt();
    }

    // 메뉴 보여주기
    public static void PrintMenu(int menu){
        System.out.println("============== ATM ==============");
        System.out.println("[1]입금 [2]출금 [3]잔액 조회 [4]종료");
        System.out.println("=================================");
    }

    //메뉴 입력받기
    public static int InputMenu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("원하는 업무를 선택하세요");
        return sc.nextInt();
    }

    //돈 입력받기
    public static int Money() {
        Scanner sc = new Scanner(System.in);
        System.out.println("금액을 입력하세요.");

        return sc.nextInt();
    }


    static void main(String[] args) {

        //남은 기회 세기
        int count = 3;

        while(true) {
            count--;

            //비밀번호 입력
            int pw = InputPW();

            if (PW == pw) {
                System.out.println("로그인 되엇습니다.");
                break;
            } else {
                System.out.println( "비밀번호가 틀렸습니다. (남은 기회 : " + count + ")");
                if(count==0) return;
            }

        }


        int menu = 0;
        int money = 0;

        //메뉴 출력하기
        PrintMenu(menu);

        while(true){
            switch (InputMenu()){
                case 1:
                    int InMoney = Money();
                    if(InMoney>0){
                    System.out.println(InMoney + "원이 입금되었습니다.");
                    money+=InMoney;

                    break;
                    } else {
                        System.out.println("0원보다 큰 금액을 입력하세요");
                        continue;
                    }
                case 2:
                    int OutMoney = Money();

                    if(OutMoney<0){
                    System.out.println("0원보다 큰 금액을 입력하세요");
                    continue;
                    } else if(money>=OutMoney){
                        System.out.println(OutMoney + "원이 출금되었습니다.");
                        money-=OutMoney;
                        break;
                    } else {
                        System.out.println("잔액이 부족합니다.");
                        continue;
                    }
                case 3:
                    System.out.println("현재 잔액은 " + money + "원입니다.");
                    break;
                case 4:
                    System.out.println("이용해 주셔서 감사합니다.");
                    return;
                default:
                    System.out.println("잘못된 번호를 입력하셨습니다.");
            }
        }
    }
}
