## Coding Exercise 026: Identifying The Largest Prime Factor Of A Number

# Identifying the Largest Prime Factor of a Number

Write a method named **`getLargestPrime`** with one parameter of type **`int`** named **`number`**.

If the **number** is negative or does not have any prime numbers, the method should **return -1 to indicate an invalid value**.

The method should **calculate the largest prime factor of a given number** and return it.

## Example Input/Output

- **`getLargestPrime(21);`** → should **return 7** since 7 is the largest prime (3 * 7 = 21).
- **`getLargestPrime(217);`** → should **return 31** since 31 is the largest prime (7 * 31 = 217).
- **`getLargestPrime(0);`** → should **return -1** since 0 does not have any prime numbers.
- **`getLargestPrime(45);`** → should **return 5** since 5 is the largest prime (3 * 3 * 5 = 45).
- **`getLargestPrime(-1);`** → should **return -1** since the parameter is negative.

## Hint

Since the numbers **0 and 1** are not considered prime numbers, they cannot contain prime numbers.

## Notes

- The method **`getLargestPrime`** should be defined as **`public static`**, like we have been doing so far in the course.
- Do **not** add a **`main`** method to the solution code.


## solution 

```java

public class LargestPrime {
    // write code here
    public static int getLargestPrime(int number) {
        
        if(number <= 1) return -1; 
        
        int factor = 0; 
        int maxPrime = 0; 
        
        
        while(factor < number) {
            factor++; 
            boolean isPrime = true; 
            
            if(number % factor != 0) continue; 
            
            for(int i = 2 ; i < factor ; i++ ) {
                
                if(factor % i == 0) {
                    isPrime = false; 
                    break;
                }
                
            }
            
            maxPrime = isPrime ? factor : maxPrime; 
        }
        
        return maxPrime; 
    }
}

```