//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        int[] score = {90,85,70,75,100};
        int total = 0;
        float avg;

       /* score [0]=100;
        score[1]=120;
        score[2]=300;
        score[3] = 400;
        score[4] = 700;
        score[5] = 400; */



        for(int i=0; i<score.length;i++)
            total+=score[i];
        avg =(float) total/score.length;
        for(int i =0; i<score.length; i++)
            System.out.printf("%d\n",score[i]);

        System.out.printf("합계:%d\n",total);
        System.out.printf("평균:%.2f\n",avg);

    }
}