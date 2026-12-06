package com.echo.minesweeper.view;

import com.echo.minesweeper.model.Board;
import com.echo.minesweeper.model.Cell;
import com.echo.minesweeper.model.Difficulty;
import com.echo.minesweeper.service.GameStatus;
import com.echo.minesweeper.util.AnsiColor;

/**
 * 控制台视图：只负责把说明、棋盘和结果打印出来，不参与任何游戏规则判断。
 */
public class ConsoleView {

    private static final int CELL_WIDTH = 4;
    private final boolean ansiEnabled;

    public ConsoleView() {
        this.ansiEnabled = System.getenv("NO_COLOR") == null;
    }

    /** 开局先打印操作说明。 */
    public void showWelcome() {
        System.out.println("========== 控制台扫雷 ==========");
        System.out.println("翻开格子：open 行 列，或 o 行 列");
        System.out.println("切换插旗：flag 行 列，或 f 行 列");
        System.out.println("退出游戏：quit，或 q");
    }

    /** 打印整张棋盘：表头、行号与每个格子宽度一致，保证行列对齐。 */
    public void showBoard(Board board) {
        StringBuilder output = new StringBuilder();

        output.append(System.lineSeparator());
        output.append(" ".repeat(CELL_WIDTH));

        for (int col = 1; col <= board.getCols(); col++) {
            output.append(columnHeader(col));
        }

        output.append(System.lineSeparator());

        for (int row = 0; row < board.getRows(); row++) {
            output.append(String.format("%2d  ", row + 1));

            for (int col = 0; col < board.getCols(); col++) {
                output.append(cellText(board.getCell(row, col)));
            }
            output.append(System.lineSeparator());
        }

        System.out.println(output);
    }

    private String columnHeader(int col) {
        String number = String.valueOf(col);
        int totalPadding = CELL_WIDTH - number.length();
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;

        return " ".repeat(leftPadding) + number + " ".repeat(rightPadding);
    }

    private String cellText(Cell cell) {
        if (cell.isFlagged()) {
            return "[F] ";
        }
        if (!cell.isRevealed()) {
            return "[?] ";
        }
        if (cell.isMine()) {
            return "[*] ";
        }

        int count = cell.getAdjacentMines();

        if (count == 0) {
            return "[ ] ";
        }

        String numberText = "[" + count + "] ";
        if (!ansiEnabled) {
            return numberText;
        }

        return AnsiColor.forNumber(count).colorize(numberText);
    }

    public void showDifficultyMenu() {
        System.out.println();
        System.out.println("请选择难度：");

        Difficulty[] difficulties = Difficulty.values();

        for (int i = 0; i < difficulties.length; i++) {
            Difficulty difficulty = difficulties[i];

            System.out.println(
                    (i + 1) + ". "
                            + difficulty.getDisplayName()
                            + "："
                            + difficulty.getDescription()
            );
        }
    }

    public void showDifficultyPrompt() {
        System.out.println("请输入难度编号：");
        System.out.flush();
    }

    public void showGameInfo(Difficulty difficulty, long elapsedSeconds) {
        System.out.println();
        System.out.println("当前难度:" + difficulty.getDisplayName()
                + " | 当前用时：" + elapsedSeconds + "秒");
    }

    public void showPrompt() {
        System.out.print("请输入命令：");
        System.out.flush();
    }

    public void showError(String message) {
        System.out.println("错误：" + message);
    }

    /** 打印最终结果：胜负说明与总用时。 */
    public void showGameResult(GameStatus status, Difficulty difficulty, long elapsedSeconds) {
        System.out.println();
        System.out.println("========== 游戏结果 ==========");
        System.out.println("难度：" + difficulty.getDisplayName());

        if (status == GameStatus.WON) {
            System.out.println("结果：胜利");
            System.out.println("所有非地雷格均已翻开。");
        } else if (status == GameStatus.LOST) {
            System.out.println("结果：失败");
            System.out.println("所有地雷位置已经用[*]标出。");
        }

        System.out.println("本局用时：" + elapsedSeconds + "秒");
    }
}
