package DSA3.maths;

import java.util.ArrayList;

public class primeNumberSieve {

    public static void main(String[] args) {
        System.out.println(getPrimeNumbers(10));
    }



    public static ArrayList<Integer> getPrimeNumbers(int n){
        ArrayList<Boolean> defaultPrimes = new ArrayList<>();
        for(int i = 0; i <=n; i++){
            defaultPrimes.set(i, true);
        }

        defaultPrimes.set(0,false);
        defaultPrimes.set(1, false);

        for(int i = 2; i < n; i++){
            if(defaultPrimes.get(i)){
                for(int j = i * i; j <=n; j *= i){
                    defaultPrimes.set(j, false);
                }
            }
        }

        ArrayList<Integer> primes = new ArrayList<>();
        for(int i = 2; i < n; i++){
            if(defaultPrimes.get(i)){
                primes.add(i);
            }
        }

        return primes;
    }
}
