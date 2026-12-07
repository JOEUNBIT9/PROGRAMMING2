
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c;
        double s, area;
        boolean valid;
        String result;

        System.out.print("첫 번째 변 a : ");
        a = sc.nextInt();
        System.out.print("두 번째 변 b : ");
        b = sc.nextInt();
        System.out.print("세 번째 변 c : ");
        c = sc.nextInt();

        valid = (a > 0 && b > 0 && c > 0 &&
                a + b > c && a + c > b && b + c > a);

        System.out.println(valid ? "삼각형이 성립합니다." : "삼각형이 성립하지 않습니다.");

        s = (a + b + c) / 2.0;

        area = valid ? Math.sqrt(s * (s-a) * (s-b) * (s-c)) : 0;

        result = (a == b && b == c) ? "정 삼각형" :
                (a * a + b * b == c * c ||
                        a * a + c * c == b * b ||
                        b * b + c * c == a * a) ? "일반 삼각형 (직각 삼각형)" :
                        (a == b || b == c || a == c) ? "이등변 삼각형" :
                                "일반 삼각형";

        System.out.println("삼각형의 종류 : " + result);

        System.out.printf("삼각형의 면적 : %.2f ㎠", area);
    }
}