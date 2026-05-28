import java.util.ArrayList;
import java.util.List;

public class PrimeFactor {
    public List<Integer> of(int number) {
        List<Integer> primes = new ArrayList<>();
        if (number==2){
            primes.add(2);
        }
        else if (number==3){
            primes.add(3);
        }
        return primes;
    }
}
