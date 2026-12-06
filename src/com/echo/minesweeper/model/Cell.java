package com.echo.minesweeper.model;

import java.util.Objects;

/**
 * 棋盘上的一个格子：记录坐标、是否地雷、周围雷数和当前状态。
 * 修改格子的方法都是包内可见，只有棋盘和游戏逻辑能改动它。
 */
public class Cell {

    private final int row;
    private final int col;
    private boolean mine;
    private int adjacentMines;
    private CellState state;

    public Cell(int row, int col) {
        if (row < 0 || col < 0) {
            throw new IllegalArgumentException("格子坐标不能为负！");
        }

        this.row = row;
        this.col = col;
        this.mine = false;
        this.adjacentMines = 0;
        this.state = CellState.COVERED;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isMine() {
        return mine;
    }

    public int getAdjacentMines() {
        return adjacentMines;
    }

    /** 尚未翻开，还可以被翻开或插旗。 */
    public boolean isCovered() {
        return state == CellState.COVERED;
    }

    /** 已经翻开，不能再翻开或插旗。 */
    public boolean isRevealed() {
        return state == CellState.REVEALED;
    }

    /** 已经插旗，翻开前需要先取消旗帜。 */
    public boolean isFlagged() {
        return state == CellState.FLAGGED;
    }

    void setMine(boolean mine) {
        this.mine = mine;
    }

    void setAdjacentMines(int adjacentMines) {
        if (adjacentMines < 0 || adjacentMines > 8) {
            throw new IllegalArgumentException("相邻地雷数不能小于0或大于8！");
        }
        this.adjacentMines = adjacentMines;
    }

    public void setState(CellState state) {
        this.state = Objects.requireNonNull(state, "状态不能为空！");
    }
}
