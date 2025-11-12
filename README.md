Tetris Project - Minimal Java implementation (academic demo)
Structure:
src/tetris/domain - core domain classes (Posicao, Tetromino, Tabuleiro, etc.)
src/tetris/engine - game loop and input/network handling
src/tetris/io - save/replay manager
src/tetris/ui - Swing UI (GamePanel, ScorePanel, TelaPrincipal, Main)

How to compile (from project root):
javac -d out -sourcepath src $(find src -name "*.java")
java -cp out tetris.ui.Main

Notes:
- This is a simplified demo to let you open/run the project in VS Code.
- Some game mechanics are intentionally simplified for clarity.
