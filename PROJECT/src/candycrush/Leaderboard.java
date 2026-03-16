package candycrush;

import java.util.*;

class Leaderboard
{
    PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

    void addScore(int score)
    {
        pq.add(score);  
    }

    void removeScore(int score)
    {
        pq.remove(score);   
    }

    int getTopScore()
    {
        return pq.peek();  
    }
}