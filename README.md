# Tic-Tac-Toe
🎮 Tic Tac Toe (Java)

Welcome to Tic Tac Toe!

This is a fun game made using Java. You can play against the computer or challenge a friend on the same computer.

⭐ Game Features

Play against the computer or a friend.

Choose between Easy and Heavy computer levels.

Player 1 uses a green O.

Player 2 or the computer uses a grey X.

Keep track of your wins and draws.

Use the Help button if you need to know how to play.

Press the New button to start another game.

Enjoy a simple and colourful game design.

🎯 How to Play

Player 1 always starts with the green O.

Click on any empty square to place your O.

The computer or your friend takes a turn with the grey X.

Take turns placing your marks.

The first player to get 3 marks in a line wins!

You can make a line across, down or diagonally.

If all the squares are full and nobody wins, it is a draw.

🔘 What Do the Buttons Do?

Button

What it does

Two Player Button

Switch between playing against the computer and playing with a friend.

?

Shows you how to play the game.

new

Clears the board and starts a new round. Your scores stay the same.

Heavy / Easy

Lets you choose how difficult the computer is.

🤖 Computer Levels

Easy Mode

The computer chooses an empty square randomly.

It is easier to beat.

Heavy Mode

The computer tries to win.

It tries to stop you from winning.

It takes the middle square if it is available.

It chooses another empty square if needed.

💻 How to Start the Game

Before playing, make sure Java (JDK 8 or newer) is installed on your computer.

Using VS Code

Open the Tic Tac Toe project folder in VS Code.

Open the src/tictactoe/Main.java file.

Find the Run button above the main method.

Click Run.

Enjoy the game!

Using the Terminal

Open the terminal inside your project folder and type:

javac -d out src/tictactoe/*.java
java -cp out tictactoe.Main

📁 Project Files

Here is what the different files do:

Tic-Tac-Toe/
│
├── src/
│   └── tictactoe/
│       ├── Main.java    - Starts the game
│       ├── Game.java    - Creates the game window
│       ├── Board.java   - Controls the game board
│       └── Player.java  - Keeps player names and scores
│
└── README.md            - This guide

There are also two extra parts inside Game.java:

BoardPanel: Draws the game board, X and O marks.

RoundButton: Creates the round buttons used in the game.

📝 Some Things to Know

Your scores are not saved when you close the game.

Every time you open the game, the scores start from zero.

The buttons are made specially using Java so they look the same on different computers.

🧠 What I Learned

While making this game, I learned how to:

Split a big program into smaller parts.

Use loops and simple rules to check who wins.

Create a game window using Java.

Draw shapes like X and O.

Make buttons work when someone clicks them.

Find and fix problems in my code.

🚀 Ideas for the Future

Here are some things I could add to the game later:

Make the computer even smarter.

Let players choose their own names.

Add sounds when someone wins.

Add fun animations.

Make bigger game boards.

Save scores so they are not lost when the game closes.

