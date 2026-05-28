import java.util.ArrayList;
import java.util.List;

public class PrimeFactor {
    public List<Integer> of(int number) {
        List<Integer> primes = new ArrayList<>();
        if (number > 1){
            primes.add(number);
        }
        return primes;
    }
}
