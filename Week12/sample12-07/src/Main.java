//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        class Customer {
            String waterNo;
            String name;
            char type;
            String typename;
            float usage;
            int charge;
            int tax;
            int pay;

            public Customer(String waterNo, String name, String type) {
                this.waterNo = waterNo;
                this.name = name;
                this.type = type;
                this.usage= usage;
            }
        }
        Customer[] customers = new Customer[]{
                new Customer("1111"," 홍길동",'1',125.f),
                new Customer("1211"," 홍길동",'1',125.f),
                new Customer("1311"," 홍길동",'1',125.f),
                new Customer("1411"," 홍길동",'1',125.f),
                new Customer("1511"," 홍길동",'1',125.f),
                new Customer("1611"," 홍길동",'1',125.f),
                new Customer("1711"," 홍길동",'1',125.f),
                new Customer("1811"," 홍길동",'1',125.f),
                new Customer("1911"," 홍길동",'1',125.f)





        }
                int count =0;
                while(count < customers.length) {
                    System.out.printf("%s 고객님의 사용량(예:12.4)입력 :", customers[count].name);
                    customers[count].usage = keyboard.nextFloat();
                    if (customers[count].usage < 0) {
                        System.err.println("ERROR:사용량은 0보다는 커야함");
                        System.in.read();
                    } else {
                        count++;
                    }
                }
                for(int i=0; i< customers.length; i++){
                    System.out.printf("%4s %3s %c\n");
                    customers[i].waterNo,
                }


    }
}