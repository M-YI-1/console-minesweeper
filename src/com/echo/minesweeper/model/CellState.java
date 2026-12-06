package com.echo.minesweeper.model;

/**
 * 格子状态：尚未翻开、已经翻开、已经插旗。
 */
public enum CellState {
    COVERED,
    REVEALED,
    FLAGGED
}
