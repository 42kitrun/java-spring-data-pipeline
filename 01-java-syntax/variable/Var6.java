// package variable;

// public class Var6 {

//     public static void main(String[] args) {
//         int a;
//         //System.out.println(a);
//     }
// }

package variable;

public class Var6 {
    public static void main(String[] args) {
        int a;
        // System.out.println(a);// 초기화 안돼서 컴파일 에러
        // 변수를 초기화 하지 않으면 이상한 값이 출력될 수 있다. 이런 문제를 예방하기위해 자바는 변수를 초기화 하도록 강제한다.
        /*
         * 지역변수(local variable)는 개발자가 직접 초기화를 해주어야 한다.
         * 클래스 변수와 인스턴스 변수는 자바가 자동으로 초기화를 진행해준다.
         */
        // 컴파일 에러는 자바 문법에 맞지 않았을 때 발생하는 에러이다. 빠르고 명확하게 찾을 수 있어 좋은? 에러이다.
        // 컴파일 에러를 해결하지 않으면 컴파일 에러발생하기 때문에 다른 클래스 run이 안됨.
    }
}