package com.echo.minesweeper.service;

import java.util.LinkedList;
import java.util.Objects;
import java.util.Random;

import com.echo.minesweeper.model.Board;
import com.echo.minesweeper.model.Cell;
import com.echo.minesweeper.model.CellState;

/**
 * 游戏规则：何时布雷、翻开与插旗是否合法、空白区域如何级联展开、胜负如何判定。
 * 这里不读写控制台，只把每次操作的结果返回给调用方。
 */
public class MinesweeperGame {

    private final Board board;
    private final Random random;
    private final int safeCellCount;
    private int revealedSafeCells;
    private GameStatus status;

    public MinesweeperGame(Board board, Random random) {
        this.board = Objects.requireNonNull(board, "棋盘不能为空");
        this.random = Objects.requireNonNull(random, "随机对象不能为空");

        this.safeCellCount = board.getRows() * board.getCols() - board.getMineCount();
        this.revealedSafeCells = 0;
        this.status = GameStatus.READY;
    }

    public GameStatus getStatus() {
        return status;
    }

    /** 胜利或失败都表示这一局已经结束。 */
    public boolean isGameOver() {
        return status == GameStatus.WON || status == GameStatus.LOST;
    }

    /** 翻开一格：先校验合法性，再按需布雷、展开，最后判断胜负。 */
    public ActionResult openCell(int row, int col) {
        if (isGameOver()) {
            return ActionResult.GAME_OVER;
        }

        if (!board.isInside(row, col)) {
            return ActionResult.OUT_OF_BOUNDS;
        }

        Cell cell = board.getCell(row, col);

        if (cell.isFlagged()) {
            return ActionResult.FLAGGED;
        }

        if (cell.isRevealed()) {
            return ActionResult.ALREADY_REVEALED;
        }

        if (!board.isMinesPlaced()) {
            board.placeMines(row, col, random);
        }
        status = GameStatus.RUNNING;

        if (cell.isMine()) {
            status = GameStatus.LOST;
            board.revealAllMines();
            return ActionResult.SUCCESS;
        }

        revealFrom(cell);
        checkWin();
        return ActionResult.SUCCESS;
    }

    /** 插旗与取消插旗，只对尚未翻开的格子有效。 */
    public ActionResult flagCell(int row, int col) {
        if (isGameOver()) {
            return ActionResult.GAME_OVER;
        }

        if (!board.isInside(row, col)) {
            return ActionResult.OUT_OF_BOUNDS;
        }

        Cell cell = board.getCell(row, col);

        if (cell.isRevealed()) {
            return ActionResult.ALREADY_REVEALED;
        }

        cell.setState(cell.isFlagged() ? CellState.COVERED : CellState.FLAGGED);
        return ActionResult.SUCCESS;
    }

    /** 从起点开始广度优先展开：数字格是边界，空白格继续把邻居加入队列。 */
    private void revealFrom(Cell startCell) {
        LinkedList<Cell> queue = new LinkedList<>();
        queue.addLast(startCell);

        while (!queue.isEmpty()) {
            Cell current = queue.removeFirst();

            if (!current.isCovered()) {
                continue;
            }

            current.setState(CellState.REVEALED);
            revealedSafeCells++;

            if (current.getAdjacentMines() != 0) {
                continue;
            }

            for (Cell neighbor : board.neighborsOf(current.getRow(), current.getCol())) {
                if (neighbor.isCovered()) {
                    queue.addLast(neighbor);
                }
            }
        }
    }

    /** 所有非地雷格都翻开即判胜。 */
    private void checkWin() {
        if (revealedSafeCells == safeCellCount) {
            status = GameStatus.WON;
        }
    }
}
