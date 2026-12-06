package com.echo.minesweeper.model;

/**
 * 三档预设难度：中文名称、棋盘行列数和地雷数量。
 */
public enum Difficulty {

    BEGINNER("初级", 9, 9, 10),
    INTERMEDIATE("中级", 16, 16, 40),
    EXPERT("高级", 16, 30, 99);

    private final String displayName;
    private final int rows;
    private final int cols;
    private final int mineCount;

    Difficulty(String displayName, int rows, int cols, int mineCount) {
        this.displayName = displayName;
        this.rows = rows;
        this.cols = cols;
        this.mineCount = mineCount;
    }

    public String getDisplayName() {
        return displayName;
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

    /** 菜单里显示的规格说明，例如“16×30，99颗雷”。 */
    public String getDescription() {
        return rows + "×" + cols + "，" + mineCount + "颗雷";
    }
}
