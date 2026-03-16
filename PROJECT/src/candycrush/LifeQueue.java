package candycrush;

import java.util.*;

class LifeQueue
{
    Queue<Integer> queue = new LinkedList<>();

    void addLife(int life)
    {
        queue.add(life);   
    }

    void useLife()
    {
        if(!queue.isEmpty())
        {
            queue.poll();   
            
        }
    }
}