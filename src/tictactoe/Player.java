
package tictactoe;
public class Player{
    String name;
    char mark;
    int score;

    // this is the constructor for the player class, basically it sets the name, mark and score of the player
    public Player(String name, char mark){

        this.name = name;
        this.mark = mark;
        this.score = 0;
}

    public String getName(){
        return name;
    }

    public char getMark(){
        return mark;
    }

    public int getScore(){
        return score;
    }

    // this increases the score of the player by 1, the one that gets call when a player wins
    public void addScore(){
        score++;
    }

    // Set saved score
    public void setScore(int score){
        this.score = score;
    }
}
