import java.util.Scanner;
public class method1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char x[][] = new char[3][3];
        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[i].length; j++) {
                x[i][j] = '-';
            }
        }
        // game start
        while (true) {

            int r = sc.nextInt();
            int c = sc.nextInt();
            x[r][c] = (char) 'X';
            r = sc.nextInt();
            c = sc.nextInt();
            x[r][c] = (char) 'Y';
            //loop
            if (x[0][0] == x[0][1] && x[0][0] == x[0][2]) {
                System.out.println("Start the game");
            }
            else if (x[0][0] == x[0][1] && x[0][0] == x[0][2]) {
                System.out.println("you win it");
                break;
            } else if (x[1][0] == x[1][1] && x[1][0] == x[1][2]) {
                System.out.println("you win it");
                break;
            } else if (x[2][0] == x[2][1] && x[2][0] == x[2][2]) {
                System.out.println("you win it");
                break;
            }
            for (int row = 0; row < x.length; row++) {
                for (int col = 0; col < x[row].length; col++) {
                    System.out.print(x[row][col] + " ");
                }
                System.out.println(" ");
            }
        }
        }

    }







