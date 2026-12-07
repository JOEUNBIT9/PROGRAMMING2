//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        final int LINE = 5;
        final int STAR = 25;


        for (int i = 0; i <= LINE; i++)
            System.out.println("*****");
        System.out.println();

        System.out.println("*****");
        System.out.println("*****");
        System.out.println("*****");
        System.out.println("*****");
        System.out.println("*****");


        for (int i = 0; i <= LINE; i++) {
            for (int j = 1; j <= STAR; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}