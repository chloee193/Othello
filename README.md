Othello ReadMe

Overview: Othello uses an 8x8 board with pieces that are made of boardsquares, which are "smart"
square. They take rows and columns which makes them easy to set up as the board and the pieces. The
game has a couple player options, human and computer. Computer player is a minimax AI, which has
three different levels that can play both humans and each other. The higher level AI's will beat the
lower level AIs. There is a referee that manages the turns, highlighting spots and kind of manages
the game. Theres also an interface called Player that the human and computer players share.

Design Choices:
- The move class encapsulates a row, column and value together which makes it easier and lets the
  computer calculate it's moves for minimax.
- Because the timeline's job is to delay the movements of the computer to make it visible to
the player, I put it in the ComputerPlayer class for it to be in charge of it's own turn timing.
- Another thing I did was delegating, like splitting toNextTurn into a couple different methods and
calling them so it could be a more readable method.
- Numbers/colors are put into the constants class to try to avoid "magic numbers/confusing code."
- Added safe methods to boardSquare to avoid unnecessarily using getPiece and getSquare.
- Interface for the human and computer to share highlights their shared functionality and what it
takes to be a player in othello.
- I put recursion in the board (checking valid moves, flipping pieces), for the board to be checking
 within itself and not exposing things unnecessarily to get to referee or another class.
- The game class is minimal, and most of the game's normal functions are delegated to the referee,
board, and players who handle their own moves. It makes the code easier to read and understand,
because more things are called in the class they relate to.

Known Bugs: n/a

Hours: 30
