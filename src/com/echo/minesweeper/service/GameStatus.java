package com.echo.minesweeper.service;

/**
 * 一局游戏的状态：尚未开始、进行中、胜利、失败。
 */
public enum GameStatus {
    READY,
    RUNNING,
    WON,
    LOST
}
