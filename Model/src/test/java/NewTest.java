import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

public class NewTest {
    
    @Test 
    void TestisValidPlacement() {
        int[][] initialBoard = new int[][] {
                    { 3, 2, 7, 6, 5, 1, 4, 8, 9 },
                    { 5, 6, 9, 8, 7, 4, 3, 1, 2 },
                    { 1, 4, 8, 2, 3, 9, 6, 7, 5 },
                    { 7, 3, 6, 5, 4, 2, 8, 9, 1 },
                    { 2, 5, 4, 1, 9, 8, 7, 6, 3 },
                    { 9, 8, 1, 3, 6, 7, 2, 5, 4 },
                    { 8, 9, 2, 4, 1, 6, 5, 3, 7 },
                    { 6, 7, 3, 9, 2, 5, 1, 4, 8 },
                    { 4, 1, 5, 7, 8, 3, 9, 2, 6 }
            };
            
        BacktrackingSudokuSolver backtrackingSudokuSolver = new BacktrackingSudokuSolver();

        SudokuBoard sudokuBoard = new SudokuBoard(backtrackingSudokuSolver);
        for (int y = 0; y < initialBoard.length; y++) {
            for (int x = 0; x < initialBoard[y].length; x++) {
                if(y != 0 || x != 0) { // makes sure the 1st spot is empty for checking valid placement
                    sudokuBoard.setField(x, y, initialBoard[y][x]);
                }
            }
        }

        boolean valid = backtrackingSudokuSolver.isValidPlacement(0, 0, 3, sudokuBoard);
        assertTrue(valid);
    }
}
