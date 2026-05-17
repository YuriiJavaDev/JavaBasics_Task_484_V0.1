### You're a data analyst in a competitive gaming league, and you've just received a batch of scores from a recent match. To understand the extreme performance, you need to quickly identify the highest and lowest scores achieved by players.

#### - Start by creating a list to store these playerScores. Fill it with the following integer values: 7, 2, 10, 4, 10, 1.

#### - Now, without manually sifting through the numbers, use the powerful helper methods Collections.max and Collections.min to instantly identify the highestScore and lowestScore in your list.

#### - Once you've extracted this important data, proudly display both the highest and lowest scores on the screen, separated by a single space, demonstrating the range of performance in the match.

```java

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MatchAnalyticsApp {
    public static void main(String[] args) {
        // Create a list of playerScores and populate it in the specified order
        List<Integer> playerScores = Arrays.asList(7, 2, 10, 4, 10, 1);
        
        // Use Collections.max and Collections.min to find extremes
        
        // Print the maximum and minimum values separated by spaces
        System.out.println(highestScore + " " + lowestScore);
    }
}
```
