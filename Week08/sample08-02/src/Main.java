import java.util.Scanner;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double money;
        double save;
        double food;
        double engel;
        String result;

        System.out.print("총 지출액을 입력하세요 : ");
        money = sc.nextDouble();

        System.out.print("저축액을 입력하세요 : ");
        save = sc.nextDouble();

        food = money - save;
        engel = food / money * 100;

        result = (engel <= 30) ? "상류층" :
                (engel <= 50) ? "중산층" : "하류층";

        System.out.println("식생활비 : " + food + "원");
        System.out.println("엥겔 지수 : " + engel + "%");
        System.out.println("계층 판정 : " + result);
    }
}

