import java.util.function.Function;
import java.util.*;
public class App {
    public static void main(String[] args) throws Exception {
       Function<List<Integer>, Integer> add=new Function<List<Integer>, Integer>() {
        @Override
        public Integer apply(List<Integer> numbers) {
            return numbers.stream().mapToInt(n->n).sum();
        }
    };

    int result = add.apply(Arrays.asList(1,2));
    System.out.println("Result: " + result);
    }




     
}
