## 102 The StringBuilder: Efficient Mutable Strings

```jshelllanguage


StringBuilder builder = new StringBuilder("Hello guys"); 

```

- builder is mutable while String is not

- StirngBuilder before and after the append operation, still reference to the same object, but the value is changed, 
 
```jshelllanguage

        StringBuilder emptyString = new StringBuilder();

        StringBuilder emptyString = new StringBuilder(32);

        
```
- what is the difference ? 
- 