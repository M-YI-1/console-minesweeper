package com.echo.minesweeper;

import com.echo.minesweeper.controller.GameController;

/**
 * 程序入口：创建控制器并启动游戏。
 */
public class App {
    public static void main(String[] args) {
        new GameController().run();
    }
}
