package com.echo.minesweeper.util;

import java.util.concurrent.TimeUnit;

/**
 * 计时器：从第一次有效翻开开始计时，胜利或失败时停止，对外只给出整秒数。
 */
public class GameTimer {

    private long startNanos;
    private long stopNanos;
    private boolean started;
    private boolean running;

    public void start() {
        if (!running) {
            startNanos = System.nanoTime();
            stopNanos = 0;
            started = true;
            running = true;
        }
    }

    public void stop() {
        if (running) {
            stopNanos = System.nanoTime();
            running = false;
        }
    }

    /** 已用秒数：计时前返回 0，计时中实时计算，停止后固定在停止时刻。 */
    public long elapsedSeconds() {
        if (!started) {
            return 0;
        }

        long endNanos = running ? System.nanoTime() : stopNanos;
        long elapsedNanos = Math.max(0, endNanos - startNanos);

        return TimeUnit.NANOSECONDS.toSeconds(elapsedNanos);
    }
}
