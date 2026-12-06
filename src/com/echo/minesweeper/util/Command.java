package com.echo.minesweeper.util;

/**
 * 解析后的一条命令：类型、行列索引（从 0 开始）以及非法输入时的提示语。
 * 由静态工厂创建，避免调用方拼出无意义的字段组合。
 */
public class Command {

    public enum Type {
        OPEN,
        FLAG,
        QUIT,
        INVALID
    }

    private final Type type;
    private final int row;
    private final int col;
    private final String message;

    private Command(Type type, int row, int col, String message) {
        this.type = type;
        this.row = row;
        this.col = col;
        this.message = message;
    }

    public static Command open(int row, int col) {
        return new Command(Type.OPEN, row, col, null);
    }

    public static Command flag(int row, int col) {
        return new Command(Type.FLAG, row, col, null);
    }

    public static Command quit() {
        return new Command(Type.QUIT, -1, -1, null);
    }

    public static Command invalid(String message) {
        return new Command(Type.INVALID, -1, -1, message);
    }

    public Type getType() {
        return type;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getMessage() {
        return message;
    }
}
