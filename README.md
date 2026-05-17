# Gaming League Analytics: Extreme Scores (JavaBasics_Task_484_V0.1)

## 📖 Description
Analyzing performance data requires rapid identification of statistical extremes. This project demonstrates how to find the minimum and maximum values in a Java collection using standard library tools. Instead of manually iterating through the player scores using loops and conditional statements, we utilize the high-performance utility methods `Collections.max()` and `Collections.min()`. This approach ensures optimal code density and eliminates potential off-by-one errors common in manual search algorithms.

## 📋 Requirements Compliance
- **Data Initialization**: Populated a fixed-size list with the exact specified match scores.
- **Maximum Extraction**: Used `Collections.max()` to identify the highest score in the dataset.
- **Minimum Extraction**: Used `Collections.min()` to determine the lowest performance benchmark.
- **Context-Aware Logging**: Formatted the output clearly to represent a metrics dashboard for the league.

## 🚀 Architectural Stack
- Java 17+ (Collections Framework, Arrays Utility)

## 🏗️ Implementation Details
- **MatchAnalyticsApp**: The core analytics engine processing the raw match scoreboard.

## 📋 Expected result
```text
Match Performance Metrics:
Highest Score: 10
Lowest Score: 1
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_484/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── MatchAnalyticsApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MatchAnalyticsApp {

    public static void main(String[] args) {

        List<Integer> playerScores = Arrays.asList(7, 2, 10, 4, 10, 1);

        int highestScore = Collections.max(playerScores);
        int lowestScore = Collections.min(playerScores);

        System.out.println("Match Performance Metrics:");
        System.out.println("Highest Score: " + highestScore);
        System.out.println("Lowest Score: " + lowestScore);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
