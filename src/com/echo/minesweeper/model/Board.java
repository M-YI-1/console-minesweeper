package com.echo.minesweeper.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * 棋盘：保存行列数、地雷数和全部格子，负责布雷、统计邻居雷数、公开所有地雷。
 * 它只描述“盘面是什么样”，不判断胜负，也不关心玩家输入。
 */
public class Board {

    private final int rows;
    private final int cols;
    private final int mineCount;
    private final Cell[][] cells;
    private boolean minesPlaced;

    public Board(int rows, int cols, int mineCount) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("棋盘行数和列数必须大于0！");
        }
        if (mineCount < 0 || mineCount >= rows * cols) {
            throw new IllegalArgumentException("地雷数量不合法，必须至少保留一个安全格！");
        }

        this.rows = rows;
        this.cols = cols;
        this.mineCount = mineCount;
        this.cells = new Cell[rows][cols];

        createCells();
    }

    private void createCells() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                cells[row][col] = new Cell(row, col);
            }
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public int getMineCount() {
        return mineCount;
    }

    public boolean isInside(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    public Cell getCell(int row, int col) {
        if (!isInside(row, col)) {
            throw new IllegalArgumentException("坐标超出了棋盘范围！");
        }
        return cells[row][col];
    }

    /** 返回一个格子周围 8 个位于棋盘内的邻居。 */
    public List<Cell> neighborsOf(int row, int col) {
        List<Cell> neighbors = new ArrayList<>(8);

        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
            for (int colOffset = -1; colOffset <= 1; colOffset++) {
                if (rowOffset == 0 && colOffset == 0) {
                    continue;
                }

                int neighborRow = row + rowOffset;
                int neighborCol = col + colOffset;

                if (isInside(neighborRow, neighborCol)) {
                    neighbors.add(cells[neighborRow][neighborCol]);
                }
            }
        }

        return neighbors;
    }

    /** 统计一个格子周围的地雷数，也就是翻开后显示的数字。 */
    public int countAdjacentMines(int row, int col) {
        if (!isInside(row, col)) {
            throw new IllegalArgumentException("坐标超出了棋盘范围！");
        }

        int count = 0;
        for (Cell neighbor : neighborsOf(row, col)) {
            if (neighbor.isMine()) {
                count++;
            }
        }
        return count;
    }

    private void recalculateAdjacentMines() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                cells[row][col].setAdjacentMines(countAdjacentMines(row, col));
            }
        }
    }

    /** 首次翻开之后才布雷，并排除这一格，保证第一击不会踩雷。 */
    public void placeMines(int firstRow, int firstCol, Random random) {
        if (!isInside(firstRow, firstCol)) {
            throw new IllegalArgumentException("坐标超出了棋盘范围！");
        }
        if (minesPlaced) {
            throw new IllegalStateException("本局布雷已完成。");
        }

        List<Cell> candidates = new ArrayList<>();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (row == firstRow && col == firstCol) {
                    continue;
                }
                candidates.add(cells[row][col]);
            }
        }

        Collections.shuffle(candidates, random);

        for (int i = 0; i < mineCount; i++) {
            candidates.get(i).setMine(true);
        }

        recalculateAdjacentMines();
        minesPlaced = true;
    }

    public boolean isMinesPlaced() {
        return minesPlaced;
    }

    /** 输掉时把所有地雷设为已翻开，供玩家核对。 */
    public void revealAllMines() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Cell cell = cells[row][col];
                if (cell.isMine()) {
                    cell.setState(CellState.REVEALED);
                }
            }
        }
    }
}
