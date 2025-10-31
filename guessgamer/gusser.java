import java.util.*;
class Guesser
{
    int guessNum;
    public int guessingNumber()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("guesser! kindly guess the number");
        guessNum = scan.nextInt();
        scan.close();
        return guessNum;
    }
}
class player{
    int guessNum;
    public int guessingNumber()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("hey players , kindly guess the number");
        guessNum=scan.nextInt();
        scan.close();
        return guessNum;
    }
}
class umpire
{
    int numFromGuesser;
    int numFromplayer1;
    int numFromplayer2;
    int numFromplayer3;

    void collectNumFromGuesser()
    {
        Guesser g =new Guesser();
        numFromGuesser=g.guessingNumber();
    }
    void collectNumFromPlayer()
    {
        player p1=new player();
        player p2 =new player();
        player p3 = new player ();
        numFromplayer1=p1.guessingNumber();
        numFromplayer2=p2.guessingNumber();
        numFromplayer3=p3.guessingNumber();
    }
    void compare()
    {
        if(numFromGuesser==numFromplayer1)
        {
            if(numFromGuesser==numFromplayer2 && numFromGuesser==numFromplayer3)
            {
                System.out.println("sab jeet gyee");
            }
            else if (numFromGuesser==numFromplayer2)
            {
                System.out.println("player 1 aur 2 dono jeet gye");
            }
            else if (numFromGuesser==numFromplayer3)
            {
                System.out.println("player 1 aur 3 dono jeet gye");
            }
            else
            {
                System.out.println("player 1 won the game");
            }
        }
        else if (numFromGuesser==numFromplayer2)
        {
            if (numFromGuesser==numFromplayer3)
            {
                System.out.println("player 2 and 3 jeet gye");
            }
            else
            {
                System.out.println("player 2 jeeta");
            }
        }
        else if (numFromGuesser==numFromplayer3)
        {
            System.out.println("player 3 won");
        }
        else
        {
            System.out.println("sab galat he ");
        }
    }
}
public class gusser {
    public static void main(String[] args) 
    {
        System.out.println("Game started");
        umpire u=new umpire();
        u.collectNumFromGuesser();
        u.collectNumFromPlayer();
        u.compare();

    }
}