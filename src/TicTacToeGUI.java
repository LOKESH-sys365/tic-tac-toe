import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

    public class TicTacToeGUI {

        static char[][] board = new char[3][3];
        static JButton[][] buttons = new JButton[3][3];
        static boolean playerX = true;

        public static void main(String[] args) {

            JFrame frame = new JFrame("Tic Tac Toe");
            frame.setSize(400, 400);
            frame.setLayout(new GridLayout(3, 3));
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // initialize board
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    board[i][j] = '-';

                    JButton btn = new JButton("");
                    buttons[i][j] = btn;

                    int r = i;
                    int c = j;

                    btn.setFont(new Font("Arial", Font.BOLD, 40));

                    btn.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {

                            if (board[r][c] != '-') {
                                return; // already filled
                            }

                            if (playerX) {
                                btn.setText("X");
                                board[r][c] = 'X';
                            } else {
                                btn.setText("O");
                                board[r][c] = 'O';
                            }

                            playerX = !playerX;

                            if (checkWin()) {
                                JOptionPane.showMessageDialog(frame, "Player Wins!");
                                resetGame();
                            }
                        }
                    });

                    frame.add(btn);
                }
            }

            frame.setVisible(true);
        }

        static boolean checkWin() {

            // rows
            for (int i = 0; i < 3; i++) {
                if (board[i][0] != '-' &&
                        board[i][0] == board[i][1] &&
                        board[i][1] == board[i][2]) {
                    return true;
                }
            }

            // columns
            for (int j = 0; j < 3; j++) {
                if (board[0][j] != '-' &&
                        board[0][j] == board[1][j] &&
                        board[1][j] == board[2][j]) {
                    return true;
                }
            }

            // diagonals
            if (board[0][0] != '-' &&
                    board[0][0] == board[1][1] &&
                    board[1][1] == board[2][2]) {
                return true;
            }

            if (board[0][2] != '-' &&
                    board[0][2] == board[1][1] &&
                    board[1][1] == board[2][0]) {
                return true;
            }

            return false;
        }

        static void resetGame() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    board[i][j] = '-';
                    buttons[i][j].setText("");
                }
            }
            playerX = true;
        }
    }

