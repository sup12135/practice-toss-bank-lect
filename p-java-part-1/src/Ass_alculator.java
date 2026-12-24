import java.util.Scanner;

public class Ass_alculator {

    //메뉴 출력하기
    public static void printMenu(){
        System.out.println("========= 계산기 ========");
        System.out.println("[1]더하기 [2]빼기 [3]곱하기 [4]나누기 [5]나머지 [6]종료");
        System.out.println("=========================");
    }

    //메뉴 선택하기
    public static int choiceMenu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("원하는 연산을 선택하세요.");

        return sc.nextInt();
    }

    // 연산할 수 받기1
    public static int firstNum(){
        Scanner sc1 = new Scanner(System.in);
        System.out.println("첫 번째 수를 입력하세요.");

        return sc1.nextInt();

    }
    // 연산할 수 받기2
    public static int secNum(){
        Scanner sc2 = new Scanner(System.in);
        System.out.println("두 번째 수를 입력하세요.");

        return sc2.nextInt();

    }

    // [1] 더하기
    public static int add(int a, int b){
        return a+b;
    }

    // [2]
    public static int minus(int a, int b){
        return a-b;
    }

    // [3]
    public static int multiply(int a, int b){
        return a*b;
    }

    // [4]
    public static float divide(float a, float b){
        return (float)a/b;
    }

    // [5]
    public static int remainder(int a, int b){
        return a%b;
    }

    static void main(String[] args) {
        //계속 반복하기
        while(true){

            //메뉴 출력하기
            printMenu();

            //메뉴 선택하기
            switch (choiceMenu()) {
                case 1:
                    int firstNum = firstNum();
                    int secNum = secNum();
                    System.out.println(firstNum + " + " + secNum + " = " + add(firstNum, secNum));
                    break;
                case 2:
                    firstNum = firstNum();
                    secNum = secNum();
                    System.out.println(firstNum + " - " + secNum + " = " + minus(firstNum, secNum));
                    break;
                case 3:
                    firstNum = firstNum();
                    secNum = secNum();
                    System.out.println(firstNum + " * " + secNum + " = " + multiply(firstNum, secNum));
                    break;
                case 4:
                    firstNum = firstNum();
                    secNum = secNum();
                    if(secNum == 0){
                        System.out.println("0으로 나눌 수 없습니다.");
                    } else System.out.println(firstNum + " / " + secNum + " = " + (double)divide(firstNum, secNum));
                    break;
                case 5:
                    firstNum = firstNum();
                    secNum = secNum();
                    if(secNum == 0){
                    System.out.println("0으로 나눌 수 없습니다.");
                    } else System.out.println(firstNum + " % " + secNum + " = " + remainder(firstNum, secNum));
                    break;
                case 6:
                    System.out.println("계산기를 종료합니다.");
                    return;
                default:
                    System.out.println("번호를 잘못 입력했습니다.");
            }
        }
    }
}
