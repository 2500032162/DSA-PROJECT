package candycrush;

import java.util.*;

class CandyCrushGame
{
    Player player;

    MoveStack moves = new MoveStack();

    LifeQueue lives = new LifeQueue();

    Leaderboard board = new Leaderboard();

    HashMap<Integer,Boolean> levelStatus =
            new HashMap<>();

    void startGame(String name)
    {
        player = new Player(name);

        lives.addLife(1);
        lives.addLife(2);
        lives.addLife(3);

        System.out.println("Game started for " + name);
    }

    void completeLevel(int level,int score)
    {
        moves.pushMove("Level "+level);

        player.addScore(score);

        board.addScore(score);

        levelStatus.put(level,true);

        System.out.println("Level "+level+
                " completed with score "+score);
    }

    void failLevel(int level)
    {
        levelStatus.put(level,false);

        lives.useLife();

        System.out.println("Level "+level+" failed");
    }

    void undo()
    {
        if(!moves.isEmpty())
        {
            moves.undoMove();

            if(!player.scores.isEmpty())
            {
                int last =
                player.scores.get(
                player.scores.size()-1);

                player.removeLastScore();

                board.removeScore(last);
            }
        }
    }

    void showLeaderboard()
    {
        System.out.println("Leaderboard:");

        System.out.println(player.name+
                " - "+board.getTopScore());
    }

    void showSortedScores()
    {
        Collections.sort(player.scores);

        System.out.println("Sorted Scores:");

        for(int s : player.scores)
        {
            System.out.println(s);
        }
    }

    public static void main(String args[])
    {
        CandyCrushGame g = new CandyCrushGame();

        g.startGame("Player1");

        g.completeLevel(1,450);

        g.failLevel(2);

        g.completeLevel(2,600);

        g.undo();

        g.showLeaderboard();

        g.showSortedScores();
    }
}