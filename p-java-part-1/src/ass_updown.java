    /*
    2026.12.22 업다운 게임 과제
     */
import java.util.Random;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class ass_updown {

    public static void practice1() {
        //랜덤 숫자 만들기
        Random rand = new Random();
        int answer = rand.nextInt(100)+1;

//        //정답 공개
//        System.out.println(answer);

        //숫자 세기
        int count=0;

        //맞출 때까지 반복하기
        while(true) {

            //숫자 입력받기
            Scanner sc = new Scanner(System.in);
            System.out.println("숫자를 맞혀보세요! (1 ~ 100)");


            //숫자가 아닌 경우 다시 입력
            if(!sc.hasNextInt()){
                System.out.println("숫자만 입력하세요");

                sc.next();
                continue;
            }

            int guess = sc.nextInt();

            //범위를 넘길 경우 다시 입력
            if(guess < 1 || guess > 100){
                System.out.println("범위를 벗어났어요");
                continue;
            }

            count++;

            //힌트주기
            if (guess == answer) {
                System.out.println("정답입니다! " + count + "번 만에 맞혔어요.");
                return;
            } else if (guess > answer) {
                System.out.println("DOWN");
            } else {
                System.out.println("UP");
            }

        }


    }

    static void main(String[] args) {
        practice1();
    }
}
