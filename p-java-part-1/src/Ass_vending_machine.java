import java.util.Scanner;

/*
        2026.12.23
        자판기 프로그램 만들기
     */
public class Ass_vending_machine {

    // 요구사항
    // 메뉴 출력 ㅇ
    // 메뉴 선택 ㅇ
    // 돈 넣기
    // 음료 구매
    // 잔액 부족
    // 종료
    // 잘못된 번호
    static final int COKE = 500, CIDER = 500, FANTA = 300, WATER = 200;

    //메뉴 선택
    public static int choiceMenu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("원하는 메뉴를 선택해주세요");

        return sc.nextInt();
    }

    //잔액에서 음료 값 차감하기
    public static int calcTotalMoney(int money, int menu){
        return money-menu;
    }

    //돈 넣기
    public static int getMoney(){
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }

    public static void calcMoneyException(){
        System.out.println("잔돈이 부족합니다.");
    }

    public static void printMenu(int totalMoney){
        // 메뉴 출력
        System.out.println("========== 자판기 ==========");
        System.out.println("[1]콜라 : " + COKE +  ", [2]사이다 : " + CIDER + ", [3]환타 : " + FANTA + ", [4]물 : " + WATER);
        System.out.println("[5] 돈 넣기, [6] 종료");
        System.out.println("현재 금액: " + totalMoney + "원");
        System.out.println("===========================");
    }

    static void main(String[] args) {

        //초기 현재 금액 초기화
        int totalMoney = 0;

        while(true){
            printMenu(totalMoney);
            int result = -1;

            switch (choiceMenu()) {
                case 1:
                    result = calcTotalMoney(totalMoney, COKE);
                    if (result < 0){
                        calcMoneyException();
                    } else {
                        totalMoney = result;
                        System.out.println("콜라가 나왔습니다.");
                    }
                    break;
                case 2:
                    result = calcTotalMoney(totalMoney, CIDER);
                    if (result < 0){
                        calcMoneyException();
                    } else {
                        totalMoney = result;
                        System.out.println("사이다가 나왔습니다.");
                    }
                    break;
                case 3:
                    result = calcTotalMoney(totalMoney, FANTA);
                    if (result < 0){
                        calcMoneyException();
                    } else {
                        totalMoney = result;
                        System.out.println("환타가 나왔습니다.");
                    }
                    break;
                case 4:
                    result = calcTotalMoney(totalMoney, WATER);
                    if (result < 0){
                        calcMoneyException();
                    } else {
                        totalMoney = result;
                        System.out.println("물이 나왔습니다.");
                    }
                    break;
                case 5:
                    System.out.println("돈을 넣으시오");
                    totalMoney+=getMoney();
                    break;
                case 6:
                    System.out.println("잔돈 " + totalMoney + "원이 반환되었습니다.");
                    return;
                default:
                    System.out.println("잘 못 입력하셨습니다. 다시 입력해주세요.");
            }
            }
        }

    }


