package com.echo.minesweeper.service;

/**
 * 一次操作的结果：成功、格子已翻开、格子已插旗。
 */
public enum ActionResult {
    SUCCESS,
    ALREADY_REVEALED,
    FLAGGED
}
