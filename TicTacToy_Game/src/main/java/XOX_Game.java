import java.util.*;
/**
 * TicTacToy
 * */
class TicTacToy{

    static char[][] bord;

    public TicTacToy(){
        bord = new char[3][3];
        initBord();
    }
    void initBord(){

        for (int i = 0; i < bord.length; i++) {
            for (int j = 0; j < bord[i].length; j++) {
                bord[i][j] = ' ';
            }
        }
    }

    static void dispBord(){

        System.out.println("-------------");
        for (int i = 0; i < bord.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < bord[i].length; j++) {
                System.out.print(bord[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    static void placeMark(int row, int col, char mark){

        if(row >= 0 && row <= 2 && col >= 0 && col <= 2){
            bord[row][col] = mark;
        }else{
            System.out.println("Invaid Possion");
        }
    }

    static boolean checkColWin(){
        for (int j = 0; j <= 2; j++) {
            if(bord[0][j] != ' '  &&  bord[0][j] == bord[1][j]  &&  bord[1][j] == bord[2][j]){
                return true;
            }
        }
        return false;
    }

    static boolean checkRowWin(){
        for (int i = 0; i < bord.length; i++) {
            if(bord[i][0] != ' '  &&  bord[i][0] == bord[i][1]  &&  bord[i][1] == bord[i][2]){
                return true;
            }
        }
        return false;
    }

    static boolean checkDiagwin(){
        if(bord[0][0] != ' '  &&  bord[0][0] == bord[1][1]  &&  bord[1][1] == bord[2][2]
                || bord[0][2] != ' '  &&   bord[0][2] == bord[1][1]  &&  bord[1][1] == bord[2][0]){
            return true;
        }
        return false;
    }

    static boolean checkDraw(){

        for (int i = 0; i < bord.length; i++) {
            for (int j = 0; j < bord.length; j++) {

                if(bord[i][j] == ' '){

                    return false;
                }
            }
        }
        return true;
    }

}

/**
 * Player
 */
abstract class Player {
    String name;
    char mark;

    abstract void makeMove();

    boolean isValidMove(int row,int col){
        if(row <= 2 && row >= 0
                && col <=2 && col >=0 ){

            if(TicTacToy.bord[row][col] == ' '){

                return true;
            }
        }
        return false;
    }
}

/**
 * HumanPlayer
 */
class HumanPlayer extends Player{

    HumanPlayer(String name, char mark){
        this.name = name;
        this.mark = mark;
    }

    void makeMove(){

        Scanner scan = new Scanner(System.in);
        int row;
        int col;

        do{
            System.out.print("Enter the Row :");
            row = scan.nextInt();
            System.out.print("Enter the Column :");
            col = scan.nextInt();

        }while(!isValidMove(row, col));

        TicTacToy.placeMark(row, col, mark);
    }
}

class AIPlayer extends Player{

    AIPlayer (String name, char mark){
        this.name = name;
        this.mark = mark;
    }

    void makeMove(){

        Scanner scan = new Scanner(System.in);
        int row;
        int col;

        do{
            Random r = new Random();

            row = r.nextInt(3);
            col = r.nextInt(3);

        }while(!isValidMove(row, col));

        TicTacToy.placeMark(row, col, mark);
    }
}

public class XOX_Game {

    public static void main(String[] args) {
        TicTacToy t = new TicTacToy();

        HumanPlayer p1 = new HumanPlayer("Tharu",'X' );
        AIPlayer p2 = new AIPlayer("TAT", 'O');

        Player cp;
        cp = p1;

        while (true) {
            System.out.println(cp.name + " turn ");
            cp.makeMove();
            TicTacToy.dispBord();

            if(TicTacToy.checkColWin() || TicTacToy.checkRowWin()
                    || TicTacToy.checkDiagwin()){

                System.out.println(cp.name + " has Won ");
                break;

            }else if(TicTacToy.checkDraw()){

                System.out.println("Game is a Draw");
                break;

            }else{
                if(cp == p1){

                    cp = p2;
                }else{

                    cp = p1;
                }
            }
        }
    }
}
