package com.echo.minesweeper.util;

/**
 * 终端 ANSI 颜色：给 1~8 的数字上色，每个枚举值都自带复位后缀。
 */
public enum AnsiColor {
    RESET("\u001B[0m"),
    BLUE("\u001B[34m"),
    GREEN("\u001B[32m"),
    RED("\u001B[31m"),
    PURPLE("\u001B[35m"),
    YELLOW("\u001B[33m"),
    CYAN("\u001B[36m"),
    WHITE("\u001B[37m"),
    GRAY("\u001B[90m");

    private final String code;

    AnsiColor(String code) {
        this.code = code;
    }

    /** 把文本包上当前颜色，结束后立即复位。 */
    public String colorize(String text) {
        return code + text + RESET.code;
    }

    /** 数字 1~8 对应的经典扫雷配色，其余情况不着色。 */
    public static AnsiColor forNumber(int number) {
        switch (number) {
            case 1:
                return BLUE;
            case 2:
                return GREEN;
            case 3:
                return RED;
            case 4:
                return PURPLE;
            case 5:
                return YELLOW;
            case 6:
                return CYAN;
            case 7:
                return WHITE;
            case 8:
                return GRAY;
            default:
                return RESET;
        }
    }
}
