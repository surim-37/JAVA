package array;

public class Array1Ref3 {

    public static void main(String[] args) {

        int[] students = {90, 80, 70, 60, 50}; //그냥 간단하게, 줄바꾸면 안된다 간편하게 추론해준거라서.
        /*->int[] students; //배열 변수 선언
        students = new int[8];*/
        //int[] students = new int[8] 와 같다
        //-->> 오류: int[] students;
        //-->>       students ={90, 80, 70, 60, 50}; 이렇게 줄 바꾸면 안된다


       /* System.out.println(students.length); //배열을 보여주기만 하는 것

        students[0] = 90;
        students[1] = 80;
        students[2] = 70;
        students[3] = 60;
        students[4] = 50;*/
        //->int[] students = new[] {90, 80, 70, 60, 50}과 같다 위에꺼 다 지워도 된다

        //변수 값 대입
        for (int i = 0; i < students.length; i++){
            System.out.println("학생" + (i + 1) + "점수: " + students[i]);
        }

       /*for (int i = 0; i <5; i++)이거는 4까지 나오는 것은 같지만 더 높은 수를 기입했을 때
       학생6 점수: 0, 학생7점수: 0 이렇게는 안나온다 바로 없애려거든 해당하는 숫자*/

        /*int student1 = 90;
        int student2 = 80;
        int student3 = 70;
        int student4 = 60;
        int student5 = 50;*/


    }
}

