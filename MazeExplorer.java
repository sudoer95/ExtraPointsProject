import java.util.Scanner;

public class MazeExplorer {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int[][] maze = {
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 0, 1, 0, 1},
            {1, 1, 1, 0, 1, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 1, 2, 0, 0, 0, 1},
            {1, 1, 1, 0, 1, 1, 1, 0, 1, 1},
            {1, 1, 1, 0, 1, 1, 1, 0, 1, 1},
            {1, 0, 0, 0, 0, 0, 1, 0, 0, 1},
            {1, 1, 1, 0, 1, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 1, 1, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        };

        char[][] display_maze = new char[maze.length][maze[0].length];
        for(int i = 0; i < maze.length; i++){
            for(int j = 0; j < maze[i].length; j++){
                if(maze[i][j] == 0) display_maze[i][j] = '.';
                else if(maze[i][j] == 1) display_maze[i][j] = '#';
                else if(maze[i][j] == 2) display_maze[i][j] = 'E';
            }
            
        }

        // remove after debug
        for(int i = 0; i < display_maze.length; i++){
            for(int j = 0; j < display_maze[i].length; j++){
                System.out.print(display_maze[i][j] + " ");
            }
            System.out.print("\n");
        }

        int player_x = 1;
        int player_y = 1;
        int player_prev_x, player_prev_y;
        int movecount = 0;

        int e = 1;
        while(e == 1){
            display_maze[player_y][player_x] = 'P';
            System.out.print("\nLegend: # wall, . path, E exit, P player\n");
            for(int i = 0; i < maze.length; i++){
                for(int j = 0; j < maze[i].length; j++){
                    System.out.print(display_maze[i][j] + " ");
                }
                System.out.print("\n");
            }

            System.out.print("\nMove: ");
            String move = scan.nextLine();
            switch(move){
                case "up":
                    if(maze[player_y-1][player_x] == 1){
                        System.out.print("Wall ahead, player doesn't move.");
                        break;
                    }
                    display_maze[player_y][player_x] = '.';
                    player_y--;
                    movecount++;
                    break;
                case "down":
                    if(maze[player_y+1][player_x] == 1){
                        System.out.print("Wall ahead, player doesn't move.");
                        break;
                    }
                    display_maze[player_y][player_x] = '.';
                    player_y++;
                    movecount++;
                    break;
                case "right":
                    if(maze[player_y][player_x+1] == 1){
                        System.out.print("Wall ahead, player doesn't move.");
                        break;
                    }
                    display_maze[player_y][player_x] = '.';
                    player_x++;
                    movecount++;
                    break;
                case "left":
                    if(maze[player_y][player_x-1] == 1){
                        System.out.print("Wall ahead, player doesn't move.");
                        break;
                    }
                    display_maze[player_y][player_x] = '.';
                    player_x--;
                    movecount++;
                    break;
                case "quit":
                    e = -1;
                    break;
                default:
                    System.out.print("Invalid command.");
                    break;
            }
            if(maze[player_y][player_x] == 2){
                e = 0;
            }
        }
        if(e == 0) System.out.print("\nSuccesfully escaped maze!\nTotal succesful moves: " + movecount);
        else System.out.print("\nQuit before completing maze.");
        scan.close();
    }
}
