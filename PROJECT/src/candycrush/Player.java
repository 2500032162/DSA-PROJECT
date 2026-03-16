package candycrush;

import java.util.*;

class Player
{
    String name;
    ArrayList<Integer> scores;  

    Player(String name)
    {
        this.name = name;
        scores = new ArrayList<>();
    }

    void addScore(int score)
    {
        scores.add(score);   
    }

    void removeLastScore()
    {
        if(!scores.isEmpty())
        {
            scores.remove(scores.size()-1);   // remove() method
        }
    }

    int getMaxScore()
    {
        int max = 0;

        for(int s : scores)
        {
            if(s > max)
            {
                max = s;
            }
        }

        return max;
    }
}