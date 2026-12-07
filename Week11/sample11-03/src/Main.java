import java.io.IOException;
import java.util.Scanner;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {


    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);
        final int id = 0;
        final int name =1;
        final int base =0;
        final int sudang=1;
        final int SALARY =2;
        final int tax = 3;
        final int net = 4;


        String[][] employees= new String[][] {{"1111","홍길동"},{"1111","홍길동"},{"1111","홍길동"},
                {"1111","홍길동"},{"1111","홍길동"},{"1111","홍길동"},
                {"1111","홍길동"},{"1111","홍길동"},{"1111","홍길동"},{"1111","홍길동"}};
        char[] grade = new char[] {'1','2','3','4','5','1','2','3','4','5'};
        //int[][] salary =new int[employees.length][5]; //시본급,수당,급여액,세금,지급액
int[][] salary ={{0,8000000,0,0,0},{0,8000000,0,0,0},{0,8000000,0,0,0},
        {0,8000000,0,0,0},{0,8000000,0,0,0},{0,8000000,0,0,0},
        {0,8000000,0,0,0},{0,8000000,0,0,0},{0,8000000,0,0,0},{0,8000000,0,0,0}};

        int[] unit = {0,1650000,1680000,1700000,1720000,1750000}; //급여 테이블

        for(int i=0; i<employees.length; i++){
            salary[i][base] = unit[grade[i]-'0'];

            int count= 0;
            while ((count< employees.length{
                System.out.printf("%s 사원의 수당입력: ",employees[count][name]);
                salary[count][sudang] =keyboard.nextInt();
                if(salary[count][sudang]>=0 && salary[count][sudang]<= 1000000)
                    count++;
                else {
                    System.err.print("ERROR");
                    System.in.read();
                }


            for (int i =0; i< employees.length; i++){
                System.out.printf("%3s %4s %c %,9d\n",employees[i][name],
                        employees[i][id],grade[i],salary[i][base]);
            }
        }
    }
}
}