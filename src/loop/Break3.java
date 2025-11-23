package loop;

        public class Break3 {

            public static void main(String[] args) {
                int sum =0;


                for (int i = 1; ; i++ ) {
                    sum += i; //sum= sum+i;
                    if (sum > 10) {
                        System.out.println("합이 10보다 크면 종료: i=" + i + " sum=" +sum);
                        break;
                    }

                }
            }
    }
//while(true) = for(; ; )
//i = 안에서만 쓸 수 있는데(for에서), z변수는 밖에서도 쓸 수 있다??
//while에서는 밖에서도 쓸 수있는데 범위 넓다고 좋은게 아니다 스코프에서 말해주겠다
