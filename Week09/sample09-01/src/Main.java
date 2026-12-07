import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);
        final int SIZE=30;
        char answer;
        String result;

        for(int i = 1; i<=SIZE; i++){
        while (true){
            System.out.printf("%d번 학생 출석했나요?(Y/N)",i);
            answer = keyboard.nextLine().charAt(0);
            if(answer == 'Y' || answer=='y'|| answer =='N' ||answer =='n')
                break ;
            else {
                System.err.println("ERROR :입력오류");
                System.in.read();
            }
        }

        if (answer =='Y' || answer =='y') {
            result = "출석";
        }else{
                        result = "결석";
            }
                    System.out.printf("%d번학생은 %s입니다",i,result);
        }





    }
}