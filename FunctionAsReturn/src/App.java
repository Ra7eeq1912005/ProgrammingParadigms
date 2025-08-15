import java.util.function.Function;

public class App {
    public static void main(String[] args) throws Exception {
        Function<Integer, Integer> timesTwo = multiplyBy(2);
        System.out.println(timesTwo.apply(5));  
    }

    static Function<Integer, Integer> multiplyBy(int x) {
        // Return function
        return new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer y) {
                return x * y;
            }
        };
    }
}