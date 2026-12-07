//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        int[] students1 = new int[]{41, 43, 45, 42, 44, 39};
        int[] students2 = new int[]{41, 43, 45, 42, 44, 39};
        int[] students3 = new int[]{41, 43, 45, 42, 44, 39};
        int[][] students = new int[][]{students1, students2, students3};


        int[][] highschoolstudent = {/*{1반,2반,3반,4반,5반,6반,합계}
               */ {41, 43, 45, 44, 29, 8,0},
                {41, 43, 45, 44, 29, 8,0},
                {41, 43, 45, 44, 29, 8,0}
        };
        int[] total = new int[highschoolstudent.length];
        int sum = 0;

        for (int i = 0; i < highschoolstudent.length; i++) {
            for (int j = 0; j < highschoolstudent[i].length - 1; j++) {
                highschoolstudent[i][6] += highschoolstudent[i][j];
                total[i] += highschoolstudent[i][j];
            }
        }
        for (int i = 0; i < highschoolstudent.length; i++)
            sum += highschoolstudent[i][6];
        for (int i = 0; i < total.length; i++)
            sum += total[i];

        System.out.println("*****************************************");
        System.out.println("      1반   2반  3반   4반   5반   6반  합계");
        System.out.println("*****************************************");

        for (int i = 0; i < highschoolstudent.length; i++) {
            System.out.printf("%d학년 %3d %4d %4d %4d %4d %4d %4d\n",
                    i + 1,
                    highschoolstudent[i][0],
                    highschoolstudent[i][1],
                    highschoolstudent[i][2],
                    highschoolstudent[i][3],
                    highschoolstudent[i][4],
                    highschoolstudent[i][5],
                    highschoolstudent[i][6]);
        }
        System.out.println("*****************************************");
        System.out.printf("\t\t\t 학교 정원 : %,d 명\n", sum);
    }
}