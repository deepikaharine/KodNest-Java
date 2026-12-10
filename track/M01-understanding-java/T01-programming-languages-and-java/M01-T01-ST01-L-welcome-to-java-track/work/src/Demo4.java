public class Demo4 {
    public static void main(String[] args) {
        int num = 24;
        String res = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println(res);

        int marks = 32;
        String res1 = (marks >= 35) ? "Pass" : "Fail";
        System.out.println(res1);

        int age = 19;
        String res2 = (age >= 18) ? "Eligible" : "Not Eligible";
        System.out.println(res2);

        int a = 45;
        int b = 67;
        String res3 = (a > b) ? "a is greater" : "b is greater";
        System.out.println(res3);

        int c = 89;
        int d = 56;
        String res4 = (c < d) ? "c is smaller" : "d is smaller";
        System.out.println(res4);

        int num1 = -15;
        String res5 = (num1 > 0) ? "Positive" : "Negative";
        System.out.println(res5);

        int num2 = 0;
        String res6 = (num2 == 0) ? "Zero" : "Non-Zero";
        System.out.println(res6);

        int marks1 = 85;
        String res7 = (marks1 >= 90) ? "A Grade" : (marks1 >= 75) ? "B Grade" : "C Grade";
        System.out.println(res7);

        double price = 2500.0;
        double res8 = (price > 2000) ? price - (price * 10 / 100) : price;
        System.out.println(res8);

        boolean isLoggedIn = true;
        String res9 = (isLoggedIn) ? "Welcome" : "Please Login";
        System.out.println(res9);

        int e = 46;
        int f = 78;
        int g = 32;
        String res10 = (e > f && e > g) ? "e is largest" : (f > e && f > g) ? "f is largest" : "g is largest";
        System.out.println(res10);

    }
}
