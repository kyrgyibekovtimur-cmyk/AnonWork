public class Main {
    public static void main(String[] args) {

        Test<Double> test =
                (x) -> System.out.println(x + " san"+" -> test1");

        test.accept(10.23);

        Test2<Integer, String> test2 =
                (x, y) -> System.out.println(x + " " + y+" -> test2");
        test2.accept1(200, "RUB");

        Test3<Long> test3 =
                () -> 43040393L;

        System.out.println(test3.get()+" -> test3");

        Test4<Integer> test4 =
                (x) -> x > 10;

        System.out.println(test4.test(100)+"-> test4");

        Test5<String, Integer> test5 =
                (x, y) -> x.length() == y;

        System.out.println(test5.test("neck",4)+"-> test5");


        Test6<Integer,String>test6=
                (x) -> x.toString();

        System.out.println(test6.apply(834384834)+" -> test6");


        Test7<Integer,Integer,Double>test7=
                (x,y) -> (x + y)/2.0;

        System.out.println(test7.apply(2,20)+" -> test7");

    }
}