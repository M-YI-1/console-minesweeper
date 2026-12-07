package com.echo.minesweeper.util;

import java.util.concurrent.TimeUnit;

/**
 * 计时器：从第一次有效翻开开始计时，胜利或失败时停止，对外只给出整秒数。
 */
public class GameTimer {

    private long startNanos;   // 0 表示还未开始
    private long stopNanos;    // 0 表示仍在计时

    public void start() {
        if (startNanos != 0 && stopNanos == 0) {
            return;
        }

        startNanos = System.nanoTime();
        stopNanos = 0;
    }

    public void stop() {
        if (startNanos != 0 && stopNanos == 0) {
            stopNanos = System.nanoTime();
        }
    }

    /** 已用秒数：计时前返回 0，计时中实时计算，停止后固定在停止时刻。 */
    public long elapsedSeconds() {
        if (startNanos == 0) {
            return 0;
        }

        long endNanos = stopNanos == 0 ? System.nanoTime() : stopNanos;
        long elapsedNanos = Math.max(0, endNanos - startNanos);

        return TimeUnit.NANOSECONDS.toSeconds(elapsedNanos);
    }
}
