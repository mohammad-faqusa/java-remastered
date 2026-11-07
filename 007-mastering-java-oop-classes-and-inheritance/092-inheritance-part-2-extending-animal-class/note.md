## 092 Inheritance - Part 2: Extending Animal Class

- we defined two dog objects of two parameters constructor

### code reuse

- all subclasses can execute emthods even thoguh the code is declared in the parent class
- we don't need to dublicate the code again


- for example , the toString methdo with super.toString ()

```jshelllanguage

    @Override
    public String toString() {
        return "Dog{" +
                "earShape='" + earShape + '\'' +
                ", tailShape='" + tailShape + '\'' +
                "} " + super.toString();
    }

```

### overriding

- is creawting a method in a subclass that has the same signature on the super class

### dog class overriding

- we wnat to override makeNoise and move

```jshelllanguage

    @Override
    public void move(String speed) {
        super.move(speed);
    }

    @Override
    public void makeNoise() {
        super.makeNoise();
        System.out.println("Dogs walk, run and wag their tail");
    }
```
