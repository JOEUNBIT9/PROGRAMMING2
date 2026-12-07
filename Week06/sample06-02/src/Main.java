import java.util.Scanner;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
    Scanner keyboard = new Scanner(System.in);

     final float DON=3.75f; //1돈의 무게
     final int gold =775000; //금 한돈의 가격
     float weight;

     System.out.print("당신의 몸무게는 ?:");
     weight = keyboard.nextFloat(); //45.6

     /*int weight1 = (int)weight;//45
     float remainder = weight - weight1;//.6

     int gram =(int) (weight1*1000 +remainder*1000); */

     int gram= (int) (weight*1000);
     float donofweight = gram /DON;
     long money = (long)(donofweight * gold);
     long money1 =(long)(money/1000);  //1000원 단위 아래는 버림
     money1 *=1000;  //이하 동일

     System.out.printf("%.1f Kg = %,d gram\n",weight,gram);
     System.out.printf("%.1f Kg = %,.2f 돈\n ",weight,donofweight);
     System.out.printf("%.1f Kg = %,d원(금 1돈 가격%,d원)\n",weight,money1,gold);

    }
}