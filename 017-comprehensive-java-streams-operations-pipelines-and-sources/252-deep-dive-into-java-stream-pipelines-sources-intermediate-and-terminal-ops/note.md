## 252 Deep Dive into Java Stream Pipelines: Sources, Intermediate, and Terminal Ops


```jshelllanguage

        bingPool.stream()
                .limit(15)
                .filter(s -> s.indexOf('G') == 0 || s.indexOf('O') == 0)
                .map(s -> s.charAt(0) + "-" + s.substring(1))
                .sorted()
                .forEach(s -> System.out.print(s + " "));


```

### intermediate operations 

```jshelllanguage

     .limit(15)
                .filter(s -> s.indexOf('G') == 0 || s.indexOf('O') == 0)
                .map(s -> s.charAt(0) + "-" + s.substring(1))
                .sorted()

```

### streams can't run more than once 


