# Financial Price Formatter (JavaBasics_Task_128_V0.1)

## 📖 Description
An educational project focused on the precision of financial data display. It demonstrates how to use Java's formatting tools to round and display floating-point numbers with exactly two decimal places.

## 📋 Requirements Compliance
- **Task**: Display a product price rounded to two decimal places.
- **Mechanism**: Use `String.format()` with the `%.2f` specifier.
- **Data**: `productPrice` (double) set to `123.456`.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
The format specifier `%.2f` performs two actions:
1. It identifies the variable as a floating-point number.
2. The `.2` instruction limits the output to two digits after the decimal separator, applying standard rounding (123.456 becomes 123.46).

## 📋 Expected result
```text
Price: 123.46 EUR.
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {

        double productPrice = 123.456;
        
        String formattedPrice = String.format("Price: %.2f EUR.", productPrice);

        System.out.println(formattedPrice);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
