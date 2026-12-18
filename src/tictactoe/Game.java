package tictactoe;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D;
import java.util.Random;
import javax.swing.*;

public class Game extends JFrame {

    // colors (the 3 numbers are red, green, blue)
    private Color background = new Color(61, 62, 60);
    private Color green = new Color(120, 250, 170);     // O
    private Color grey = new Color(195, 195, 195);      // X
    private Color teal = new Color(56, 130, 132);       // buttons
    private Color lineColor = new Color(120, 120, 120); // grid lines

    // the board and two players
    private Board board = new Board();
    private Player player1 = new Player("Player 1", 'O');
    private Player player2 = new Player("Computer", 'X');

    // the middle part where the grid, X and O are drawn
    private BoardPanel boardPanel = new BoardPanel();

    // text on the screen
    private JLabel player1Name = new JLabel("Player 1");
    private JLabel player1Score = new JLabel("0");
    private JLabel player2Name = new JLabel("Computer");
    private JLabel player2Score = new JLabel("0");
    private JLabel difficultyLabel = new JLabel("Heavy \u25BE"); // Heavy difficulty with a small arrow

    // the teal button that shows the draws
    private RoundButton drawsButton = new RoundButton("Draws: 0", false);

    // the teal button that shows the wins in this session, like 1 : 0
    // (player 1 wins : player 2 or computer wins)
    private RoundButton winsButton = new RoundButton("0 : 0", false);
    private int player1Wins = 0;
    private int player2Wins = 0;

    // game settings
    private boolean twoPlayerMode = false; // false means we play the computer
    private boolean gameOver = false;      // true when the round is finished
    private boolean heavyMode = true;      // true = smart computer, false = random computer
    private char currentMark = 'O';        // who plays now
    private int draws = 0;

    // the square the computer wants to play
    private int moveRow;
    private int moveCol;

    // makes the computer wait a bit before it plays so it doesnt feel like it premoved or something
    private Timer computerTimer;

    // make the window
    public Game() {

        setTitle("Tic Tac Toe");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // window in the middle of the screen
        setResizable(false);

        setLayout(new BorderLayout());
        getContentPane().setBackground(background);

        createLeftPanel();
        add(boardPanel, BorderLayout.CENTER);
        createRightPanel();

        updateScores();
    }

    // left side: Player 1 name, score and draws
    private void createLeftPanel() {

        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(220, 600));
        leftPanel.setBackground(background);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS)); // things go top to bottom

        styleLabel(player1Name, 28);
        styleLabel(player1Score, 55);

        drawsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        drawsButton.setMaximumSize(new Dimension(170, 45));

        winsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        winsButton.setMaximumSize(new Dimension(170, 45));

        // strut = empty space
        leftPanel.add(Box.createVerticalStrut(50));
        leftPanel.add(player1Name);
        leftPanel.add(Box.createVerticalStrut(60));
        leftPanel.add(player1Score);
        leftPanel.add(Box.createVerticalGlue()); // pushes the 2 buttons down
        leftPanel.add(winsButton);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(drawsButton);
        leftPanel.add(Box.createVerticalStrut(50));

        add(leftPanel, BorderLayout.WEST);
    }

    // right side: Computer name, difficulty, score and the 3 buttons
    private void createRightPanel() {

        JPanel rightPanel = new JPanel();
        rightPanel.setPreferredSize(new Dimension(220, 600));
        rightPanel.setBackground(background);
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        styleLabel(player2Name, 28);
        styleLabel(player2Score, 55);

        // click on "Heavy" to open the Easy / Heavy menu
        styleLabel(difficultyLabel, 20);
        difficultyLabel.setForeground(new Color(150, 150, 150));
        difficultyLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        difficultyLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                showDifficultyMenu();
            }
        });

        // the 3 buttons (true means show the two people picture)
        RoundButton modeButton = new RoundButton("", true);
        RoundButton helpButton = new RoundButton("?", false);
        RoundButton newButton = new RoundButton("new", false);

        // when the button is clicked, run the method
        modeButton.addActionListener(e -> changeMode());
        helpButton.addActionListener(e -> showHelp());
        newButton.addActionListener(e -> newGame());

        rightPanel.add(Box.createVerticalStrut(50));
        rightPanel.add(player2Name);
        rightPanel.add(difficultyLabel);
        rightPanel.add(Box.createVerticalStrut(25));
        rightPanel.add(player2Score);
        rightPanel.add(Box.createVerticalGlue()); // pushes the buttons down
        rightPanel.add(modeButton);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(helpButton);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(newButton);
        rightPanel.add(Box.createVerticalStrut(50));

        add(rightPanel, BorderLayout.EAST);
    }

    // white text, font size and centered
    private void styleLabel(JLabel label, int size) {
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, size));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    // small menu to pick Easy or Heavy
    private void showDifficultyMenu() {

        JPopupMenu menu = new JPopupMenu();
        JMenuItem easy = new JMenuItem("Easy");
        JMenuItem heavy = new JMenuItem("Heavy");

        easy.addActionListener(e -> {
            heavyMode = false;
            difficultyLabel.setText("Easy \u25BE");
        });

        heavy.addActionListener(e -> {
            heavyMode = true;
            difficultyLabel.setText("Heavy \u25BE");
        });

        menu.add(easy);
        menu.add(heavy);
        menu.show(difficultyLabel, 0, difficultyLabel.getHeight());
    }

    // switch between computer and 2 players
    private void changeMode() {

        twoPlayerMode = !twoPlayerMode; // true becomes false, false becomes true

        if (twoPlayerMode) {
            player2 = new Player("Player 2", 'X');
            player2Name.setText("Player 2");
            difficultyLabel.setVisible(false); // no difficulty for a person
        } else {
            player2 = new Player("Computer", 'X');
            player2Name.setText("Computer");
            difficultyLabel.setVisible(true);
        }

        // new opponent, so everything starts again from 0
        player1.setScore(0);
        player1Wins = 0;
        player2Wins = 0;
        draws = 0;

        newGame();
        updateScores();
    }

    // the help message
    private void showHelp() {

        JOptionPane.showMessageDialog(
                this,
                "How to play:\n\n"
                + "1. Player 1 uses O (green).\n"
                + "2. The computer uses X (grey).\n"
                + "3. Get three marks in a row to win.\n"
                + "4. The two people button changes to 2 player mode.\n"
                + "5. Click \"Heavy\" to change the computer level.\n"
                + "6. \"new\" starts a new round.",
                "How to Play",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // runs when the player clicks a square
    private void playerMove(int row, int col) {

        // round is finished, do nothing
        if (gameOver) {
            return;
        }

        // computer is still waiting to play, do nothing
        if (computerTimer != null && computerTimer.isRunning()) {
            return;
        }

        // put the mark in the square (it fails if the square is already used)
        if (board.placeMark(row, col, currentMark)) {

            boardPanel.repaint(); // draw the board again

            // if someone won or it's a draw, stop
            if (checkGame()) {
                return;
            }

            if (twoPlayerMode) {

                // change the turn
                if (currentMark == 'O') {
                    currentMark = 'X';
                } else {
                    currentMark = 'O';
                }

            } else {

                // wait 0.6 seconds, then the computer plays
                computerTimer = new Timer(600, e -> computerMove());
                computerTimer.setRepeats(false); // run only one time
                computerTimer.start();
            }
        }
    }

    // the computer picks a square and plays it
    private void computerMove() {

        if (gameOver) {
            return;
        }

        boolean foundSpot = false;

        // heavy mode: try a smart move first
        if (heavyMode) {
            foundSpot = findSmartSpot();
        }

        // easy mode, or no smart move found: pick a random square
        if (!foundSpot) {
            findRandomSpot();
        }

        board.placeMark(moveRow, moveCol, 'X');
        boardPanel.repaint();

        if (!checkGame()) {
            currentMark = 'O'; // player's turn again
        }
    }

    // smart move. It checks these in order:
    // 1. can I win now? play there
    // 2. is the player about to win? block them
    // 3. is the middle empty? take it
    // returns true if it found a square
    private boolean findSmartSpot() {

        if (findWinningSpot('X')) {
            return true;
        }

        if (findWinningSpot('O')) {
            return true;
        }

        if (board.getMark(1, 1) == ' ') {
            moveRow = 1;
            moveCol = 1;
            return true;
        }

        return false;
    }

    // checks every empty square. Would this mark win if it played there?
    // if yes, save the square in moveRow and moveCol and return true
    private boolean findWinningSpot(char mark) {

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                if (board.getMark(row, col) == ' ') {

                    // try the move
                    board.placeMark(row, col, mark);
                    boolean wouldWin = (board.checkWinner() == mark);

                    // take the move back
                    board.board[row][col] = ' ';

                    if (wouldWin) {
                        moveRow = row;
                        moveCol = col;
                        return true;
                    }
                }
            }
        }

        return false; // no winning square
    }

    // pick any empty square
    private void findRandomSpot() {

        Random random = new Random();

        // keep picking until the square is empty
        do {
            moveRow = random.nextInt(3); // 0, 1 or 2
            moveCol = random.nextInt(3);
        } while (board.getMark(moveRow, moveCol) != ' ');
    }

    // checks if someone won or if it's a draw
    // returns true if the round is finished
    private boolean checkGame() {

        char winner = board.checkWinner();

        if (winner == 'O') {

            player1.addScore();
            player1Wins++;
            gameOver = true;
            JOptionPane.showMessageDialog(this, "Player 1 wins!");

        } else if (winner == 'X') {

            player2.addScore();
            player2Wins++;
            gameOver = true;

            if (twoPlayerMode) {
                JOptionPane.showMessageDialog(this, "Player 2 wins!");
            } else {
                JOptionPane.showMessageDialog(this, "Computer wins!");
            }

        } else if (board.isFull()) {

            draws++;
            gameOver = true;
            JOptionPane.showMessageDialog(this, "It's a draw!");
        }

        if (gameOver) {
            updateScores();
            return true;
        }

        return false;
    }

    // show the scores on the screen
    private void updateScores() {

        player1Score.setText(String.valueOf(player1.getScore()));
        player2Score.setText(String.valueOf(player2.getScore()));
        drawsButton.setText("Draws: " + draws);
        drawsButton.repaint();

        winsButton.setText(player1Wins + " : " + player2Wins);
        winsButton.repaint();
    }

    // new round (scores stay the same)
    private void newGame() {

        // stop the computer if it was waiting to play
        if (computerTimer != null) {
            computerTimer.stop();
        }

        board.resetBoard();
        currentMark = 'O';
        gameOver = false;

        boardPanel.repaint();
    }

    // the middle part of the window.
    // we draw the grid lines, X and O here ourselves
    private class BoardPanel extends JPanel {

        private int cell;   // size of one square
        private int startX; // where the grid starts (left)
        private int startY; // where the grid starts (top)

        public BoardPanel() {

            setBackground(background);

            // when the mouse is clicked on the board
            addMouseListener(new MouseAdapter() {
                public void mousePressed(MouseEvent e) {

                    // click position, counted from the top left of the grid
                    int x = e.getX() - startX;
                    int y = e.getY() - startY;

                    // clicked outside the grid, do nothing
                    if (x < 0 || y < 0 || x >= cell * 3 || y >= cell * 3) {
                        return;
                    }

                    // divide by the square size to get row and column
                    int row = y / cell;
                    int col = x / cell;

                    playerMove(row, col);
                }
            });
        }

        // Java runs this every time the board needs to be drawn
        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g); // clear the old drawing

            Graphics2D g2 = (Graphics2D) g;

            // makes the shapes look smooth
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // find the size of the grid and put it in the middle
            int size = Math.min(getWidth(), getHeight()) - 80;
            cell = size / 3;
            startX = (getWidth() - cell * 3) / 2;
            startY = (getHeight() - cell * 3) / 2;

            drawGrid(g2);
            drawMarks(g2);
        }

        // the 4 thin lines (# shape)
        private void drawGrid(Graphics2D g2) {

            g2.setColor(lineColor);
            g2.setStroke(new BasicStroke(2)); // line thickness

            for (int i = 1; i < 3; i++) {

                // up and down line
                g2.drawLine(startX + cell * i, startY,
                        startX + cell * i, startY + cell * 3);

                // left to right line
                g2.drawLine(startX, startY + cell * i,
                        startX + cell * 3, startY + cell * i);
            }
        }

        // go through the 9 squares and draw X or O if there is one
        private void drawMarks(Graphics2D g2) {

            // thick lines with round ends
            g2.setStroke(new BasicStroke(cell * 0.11f,
                    BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {

                    char mark = board.getMark(row, col);

                    // middle of this square
                    int centerX = startX + col * cell + cell / 2;
                    int centerY = startY + row * cell + cell / 2;

                    if (mark == 'O') {
                        drawO(g2, centerX, centerY);
                    } else if (mark == 'X') {
                        drawX(g2, centerX, centerY);
                    }
                }
            }
        }

        // green circle for O
        private void drawO(Graphics2D g2, int centerX, int centerY) {

            int radius = (int) (cell * 0.27);

            g2.setColor(green);
            g2.draw(new Ellipse2D.Double(centerX - radius, centerY - radius,
                    radius * 2, radius * 2));
        }

        // grey X made from 2 lines
        private void drawX(Graphics2D g2, int centerX, int centerY) {

            int size = (int) (cell * 0.27);

            g2.setColor(grey);

            // top left to bottom right
            g2.drawLine(centerX - size, centerY - size, centerX + size, centerY + size);

            // bottom left to top right
            g2.drawLine(centerX - size, centerY + size, centerX + size, centerY - size);
        }
    }

    // teal button with round ends.
    // we draw it ourselves because normal buttons on Mac ignore our colors
    private class RoundButton extends JButton {

        private boolean showPeopleIcon; // true = draw 2 people instead of text

        public RoundButton(String text, boolean showPeopleIcon) {

            super(text);
            this.showPeopleIcon = showPeopleIcon;

            // turn off the normal button look
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);

            setAlignmentX(Component.CENTER_ALIGNMENT);
            setMaximumSize(new Dimension(170, 45));
            setPreferredSize(new Dimension(170, 45));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        // Java runs this every time the button needs to be drawn
        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // draw the teal shape (darker when you press it)
            if (getModel().isPressed()) {
                g2.setColor(teal.darker());
            } else {
                g2.setColor(teal);
            }
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());

            // draw the white text or picture on top
            g2.setColor(Color.WHITE);

            if (showPeopleIcon) {

                // one person on the left, one on the right
                drawPerson(g2, getWidth() / 2 - 15, getHeight() / 2);
                drawPerson(g2, getWidth() / 2 + 15, getHeight() / 2);

            } else {

                g2.setFont(new Font("Arial", Font.PLAIN, 22));

                // find the spot so the text is in the middle
                FontMetrics fm = g2.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                int textY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();

                g2.drawString(getText(), textX, textY);
            }
        }

        // draws one person at the point x, y
        private void drawPerson(Graphics2D g2, int x, int y) {

            // head: a small circle
            g2.fillOval(x - 7, y - 13, 14, 14);

            // body: half a circle under the head
            g2.fillArc(x - 12, y + 3, 24, 22, 0, 180);
        }
    }
}