    /*
    2026.12.22 업다운 게임 과제
     */
import java.util.Random;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class ass_updown {

    public static void practice1(){
        //랜덤 숫자 생성 (1~100)
        Random rand = new Random();
        int answer = rand.nextInt(100)+1;

        //숫자 입력받기
        Scanner sc = new Scanner(System.in);

        //시도 횟수
        int count = 0;

        //반복
        while(true) {
            try{System.out.println("1~100사이의 숫자를 입력하세요");
            //int guess = sc.nextInt();
            int guess = Integer.parseInt(sc.nextLine());
            count++;

            //힌트주기
            if(guess>100||guess<0){
                System.out.println("범위를 벗어남. 다시 입력하세요");
                continue;
            } if (guess == answer) {
                System.out.println("정답");
                break;
            } else if (guess>answer){
                System.out.println("Down");
            } else {
                System.out.println("UP");
            } } catch(NumberFormatException e){
                System.out.println("숫자를 입력하세요");

            }


        }
        System.out.printf("%d번 시도하셨습니다.",count);


    }

    static void main(String[] args) {
        practice1();
    }
}
