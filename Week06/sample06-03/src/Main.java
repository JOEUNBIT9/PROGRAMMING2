//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        final long r = 6400; //km
        final float pi =3.141592f;
        int KOREA = 100505; //㎢

        double surface     = 4 * pi * r* r;//지구의 표면적 ㎢

        double ratio = KOREA /surface;

        System.out.printf("지구의 반지름은  %,dkm, 표면적은 %,.2f㎢\n",r,surface);
        System.out.printf("대한민국 면적은 %,d㎢은 %f%%입니다 \n",KOREA,ratio );


    }
}