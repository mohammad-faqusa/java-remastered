## Coding Exercise 029: Efficient Paint Job Planning With Bucket Calculations

JAVA MASTERCLASS • CODING CHALLENGE

# 🎨 Efficient Paint Job Planning With Bucket Calculations

Method Overloading • Calculations • Math.ceil

## 🎯 Challenge Description

Bob is a wall painter and he needs your help. You have to write a program that helps Bob calculate how many buckets of paint he needs to buy before going to work.

Bob might also have some extra buckets at home. He also knows the area that he can cover with one bucket of paint.

## 1. First Method — Four Parameters

METHOD SIGNATURE

```
public static int getBucketCount(
    double width,
    double height,
    double areaPerBucket,
    int extraBuckets
)
```

Write a method named `getBucketCount` with 4 parameters.

### 📥 Parameters

| Parameter       | Type     | Description                                       |
| --------------- | -------- | ------------------------------------------------- |
| `width`         | `double` | Width of the wall                                 |
| `height`        | `double` | Height of the wall                                |
| `areaPerBucket` | `double` | Area that can be covered with one bucket of paint |
| `extraBuckets`  | `int`    | Bucket count that Bob has at home                 |

### 📤 Return Value

The method needs to return a value of type `int` that represents the number of buckets Bob needs to buy before going to work.

### ⚠️ Validation Rules

If one of the parameters `width`, `height` or `areaPerBucket` is less than or equal to `0`, or if `extraBuckets` is less than `0`, the method needs to return `-1` to indicate an invalid value.

If all parameters are valid, the method needs to calculate the number of buckets and return it.

### 🧪 Examples of Input/Output

Example 1

```
getBucketCount(-3.4, 2.1, 1.5, 2);
```

Expected return

## -1

Since the width parameter is invalid.

Example 2

```
getBucketCount(3.4, 2.1, 1.5, 2);
```

Expected return

## 3

Since the wall area is 7.14, a single bucket can cover an area of 1.5, and Bob has 2 extra buckets at home.

Example 3

```
getBucketCount(2.75, 3.25, 2.5, 1);
```

Expected return

## 3

Since the wall area is 8.9375, a single bucket can cover an area of 2.5, and Bob has 1 extra bucket at home.

## 2. Second Method — Three Parameters

Bob does not like to enter `0` for the `extraBuckets` parameter, so he needs another method.

OVERLOADED METHOD SIGNATURE

```
public static int getBucketCount(
    double width,
    double height,
    double areaPerBucket
)
```

Write another overloaded method named `getBucketCount` with 3 parameters, namely `width`, `height`, and `areaPerBucket` (all of type `double`).

### 📤 Return Value

This method needs to return a value of type `int` that represents the number of buckets Bob needs to buy before going to work.

### ⚠️ Validation Rules

If one of the parameters `width`, `height` or `areaPerBucket` is less than or equal to `0`, the method needs to return `-1` to indicate an invalid value.

If all parameters are valid, the method needs to calculate the number of buckets and return it.

### 🧪 Examples of Input/Output

Example 1

```
getBucketCount(-3.4, 2.1, 1.5);
```

Expected return

## -1

Since the width parameter is invalid.

Example 2

```
getBucketCount(3.4, 2.1, 1.5);
```

Expected return

## 5

Since the wall area is 7.14, and a single bucket can cover an area of 1.5.

Example 3

```
getBucketCount(7.25, 4.3, 2.35);
```

Expected return

## 14

Since the wall area is 31.175, and a single bucket can cover an area of 2.35.

## 3. Third Method — Two Parameters

In some cases, Bob does not know the width and height of the wall, but he knows the area of a wall. He needs you to write another method.

OVERLOADED METHOD SIGNATURE

```
public static int getBucketCount(
    double area,
    double areaPerBucket
)
```

Write another overloaded method named `getBucketCount` with 2 parameters, namely `area` and `areaPerBucket` (both of type `double`).

### 📤 Return Value

The method needs to return a value of type `int` that represents the number of buckets Bob needs to buy before going to work.

### ⚠️ Validation Rules

If one of the parameters `area` or `areaPerBucket` is less than or equal to `0`, the method needs to return `-1` to indicate an invalid value.

If all parameters are valid, the method needs to calculate the number of buckets and return it.

### 🧪 Examples of Input/Output

Example 1

```
getBucketCount(3.4, 1.5);
```

Expected return

## 3

Since the area is 3.4, and a single bucket can cover an area of 1.5.

Example 2

```
getBucketCount(6.26, 2.2);
```

Expected return

## 3

Since the wall area is 6.26, and a single bucket can cover an area of 2.2.

Example 3

```
getBucketCount(3.26, 0.75);
```

Expected return

## 5

Since the wall area is 3.26, and a single bucket can cover an area of 0.75.

Do your best to help Bob! 😊

## 💡 Important Notes

NOTE 1: Use the method `Math.ceil` to round the number of calculated buckets (`double`), then convert it into an `int` before returning the value from the methods.

NOTE 2: All methods should be defined as `public static` like we have been doing so far in the course.

NOTE 3: Do not add the `main` method to the solution code.



## solution 

```java

public class PaintJob {
    // write code here
    
    public static int getBucketCount(double area, double areaPerBucket) {
        
        return getBucketCount(area, 1, areaPerBucket); 
    }
    
    
    public static int getBucketCount(double width, double height, double areaPerBucket) {
        
        return getBucketCount(width, height , areaPerBucket, 0); 
    }
    
    public static int getBucketCount(double width, double height, double areaPerBucker,
        int extraBuckets) {
            
            if(width <= 0 || height <= 0 || areaPerBucker <= 0 || extraBuckets < 0) {
                return -1; 
            }
            
            double area = width * height; 
            
            double bucketsCalculated = area / areaPerBucker; 
            
            int remainedBuckets = (int) (Math.ceil(bucketsCalculated - extraBuckets));
            
            return remainedBuckets; 
        }
}


```