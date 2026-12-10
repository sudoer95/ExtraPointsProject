import java.util.Scanner;
import java.lang.Math;

public class Battleship {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        char[][] board_p = new char[10][10];
        char[][] board_c = new char[10][10];
        char[][] board_c_hidden = new char[10][10];
        int shot_count = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                board_p[i][j] = '~';
                board_c[i][j] = '~';
                board_c_hidden[i][j] = '~';
            }
        }
        for (int i = 0; i < 3; i++) {
            System.out.print("\nEnter the coordinates of your ship (row and column): ");
            int row = scan.nextInt();
            int col = scan.nextInt();
            if (!(row >= 0 && row < 10 && col >= 0 && col < 10)) {
                System.out.print("\nEnter valid coordinates (0-9 for index)\n");
                i--;
                continue;
            }
            if (board_p[row][col] == 'S') {
                System.out.print("\nDublicate ship placement is forbidden.\n");
                i--;
                continue;
            }
            board_p[row][col] = 'S';
        }
        for (int i = 0; i < 3; i++) {
            int row = (int) (Math.random() * 10);
            int col = (int) (Math.random() * 10);
            row = row > 9 ? row - 1 : row;
            col = col > 9 ? col - 1 : col;
            board_c[row][col] = 'S';
            // System.out.print("\n " + row + " " + col + " \n"); // This line shows computer's ships location.
        }


        int p_ship = 3, c_ship = 3;
        while (p_ship != 0 && c_ship != 0) {
            System.out.print("  0 1 2 3 4 5 6 7 8 9                  0 1 2 3 4 5 6 7 8 9\n");
            for (int i = 0; i < board_p.length; i++) {
                System.out.print(i + " ");
                for (int j = 0; j < board_p[i].length; j++) {
                    System.out.print(board_p[i][j] + " ");
                }
                System.out.print("               " + i + " ");
                for (int j = 0; j < board_c[i].length; j++) {
                    System.out.print(board_c_hidden[i][j] + " ");
                }
                System.out.print("\n");
            }
            System.out.print("\nYour shot: ");
            int a = scan.nextInt();
            int b = scan.nextInt();
            if (!(a >= 0 && a < 10 && b >= 0 && b < 10)) {
                System.out.print("\nEnter valid coordinates (0-9 for index)\n");
                continue;
            }
            if (board_c[a][b] != '~' && board_c[a][b] != 'S') {
                System.out.print("\nRepeated shots are not allowed\n");
                continue;
            }
            int c = (int) (Math.random() * 10);
            int d = (int) (Math.random() * 10);
            c = c > 9 ? c - 1 : c;
            d = d > 9 ? d - 1 : d;

            System.out.print("\nYour shot: row " + a + " column " + b);
            while (board_p[c][d] == 'X' || board_p[c][d] == 'o') {
                c = (int) (Math.random() * 10);
                d = (int) (Math.random() * 10);
                c = c > 9 ? c - 1 : c;
                d = d > 9 ? d - 1 : d;
            }

            if (board_c[a][b] == 'S') {
                c_ship--;
                board_c[a][b] = 'X';
                board_c_hidden[a][b] = 'X';
                System.out.print("\nHit!");
            } else {
                board_c[a][b] = 'o';
                board_c_hidden[a][b] = 'o';
                System.out.print("\nMiss!");
            }
            
            System.out.print("\nComputer shot: row " + c + " column " + d);
            if (board_p[c][d] == 'S') {
                p_ship--;
                board_p[c][d] = 'X';
                System.out.print("\nHit!\n");
            } else {
                board_p[c][d] = 'o';
                System.out.print("\nMiss!\n");
            }
            System.out.print("\n");
            shot_count++;
        }
        if (p_ship == 0)
            System.out.print("\n\nComputer won!");
        else if (c_ship == 0)
            System.out.print("\n\nPlayer won!");
        System.out.print("\nValid shots count: " + shot_count);
        scan.close();
    }
}
