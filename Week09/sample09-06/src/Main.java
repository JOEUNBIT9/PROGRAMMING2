//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        int day =1;
        final int start =1 ;//1원
        final int target=100000000;
        int total =0;


        for (int i = start; true; i *=2){
            total +=i;
            System.out.printf("오늘 저축 금액=%,11d원,%3d일 = %,11d원\n",i,day,total);
            if (total>=target)
            break;

            day++;
        }
        System.out.printf("%d일에 %,d원이 됩니다\n",day,total);
    }
}
