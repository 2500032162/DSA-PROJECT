package candycrush;

import java.util.*;

class MoveStack
{
    Stack<String> stack = new Stack<>();

    void pushMove(String move)
    {
        stack.push(move);   
    }

    void undoMove()
    {
        if(!stack.isEmpty())
        {
            stack.pop();   
            System.out.println("Last move undo");
        }
    }

    boolean isEmpty()
    {
        return stack.isEmpty();
    }
}
