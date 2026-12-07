import java.util.Scanner;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age;
        int fee;

        System.out.print("나이를 입력하세요 : ");
        age = sc.nextInt();

        fee = (age >= 18) ? 4000 :
                (age >= 13) ? 3000 :
                        (age >= 7) ? 1000 : 0;

        System.out.println("입장료는 " + fee + "원입니다.");
    }
}