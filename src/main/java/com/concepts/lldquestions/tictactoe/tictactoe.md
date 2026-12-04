```mermaid

classDiagram

    class Game {
        -Board board
        -List~Player~ players
        -Player currentPlayer
        -GameStatus status
        -WinningStrategy winningStrategy
        -List~Move~ moveHistory
        +start()
        +makeMove(Move move)
        +switchTurn()
        +getWinner() Player
        +getStatus() GameStatus
        +undoMove()
    }

    class Player {
        -String playerId
        -String name
        -PlayerSign sign
        +getName() String
        +getSign() PlayerSign
    }

    class PlayerSign {
        <<enumeration>>
        X
        O
        Y
        Z
    }

    class Board {
        -int size
        -BoardPiece[][] cells
        +placePiece(Player player, int row, int col)
        +isCellEmpty(int row, int col) boolean
        +isFull() boolean
        +getPiece(int row, int col) BoardPiece
        +reset()
    }

    class BoardPiece {
        -Player player
        -int row
        -int col
        +getPlayer() Player
    }

    class Move {
        -Player player
        -int row
        -int col
        +getPlayer() Player
        +getRow() int
        +getCol() int
    }

    class GameStatus {
        <<enumeration>>
        NEW
        IN_PROGRESS
        WON
        DRAW
    }

    class WinningStrategy {
        <<interface>>
        +checkWinner(Board board, Player player) boolean
    }

    class StandardWinningStrategy {
        +checkWinner(Board board, Player player) boolean
        -checkRows() boolean
        -checkColumns() boolean
        -checkDiagonals() boolean
    }

    class GameController {
        -Game game
        -GameView view
        +play()
        +processMove()
    }

    class GameView {
        +displayBoard(Board board)
        +displayMessage(String message)
        +getMove(Player player) Move
    }

    Game "1" *-- "1" Board : owns
    Game "1" o-- "2..*" Player : manages
    Game "1" --> "1" Player : current player
    Player "1" --> "1" PlayerSign : has sign
    Game "1" *-- "0..*" Move : records
    Move "0..*" --> "1" Player : made by
    Board "1" *-- "0..*" BoardPiece : contains
    BoardPiece "0..*" --> "1" Player : belongs to
    Game "1" --> "1" WinningStrategy : uses
    WinningStrategy <|.. StandardWinningStrategy
    GameController "1" --> "1" Game : controls
    GameController "1" --> "1" GameView : uses
    GameView ..> Board : displays
    GameView ..> Move : collects
    Game --> GameStatus : has status

