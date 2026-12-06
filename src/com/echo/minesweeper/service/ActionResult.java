package com.echo.minesweeper.service;

/**
 * 一次操作的结果：成功、游戏已结束、坐标越界、格子已翻开、格子已插旗。
 */
public enum ActionResult {
    SUCCESS,
    GAME_OVER,
    OUT_OF_BOUNDS,
    ALREADY_REVEALED,
    FLAGGED
}
