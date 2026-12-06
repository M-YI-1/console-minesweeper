package com.echo.minesweeper.controller;

import java.util.Random;
import java.util.Scanner;

import com.echo.minesweeper.model.Board;
import com.echo.minesweeper.model.Difficulty;
import com.echo.minesweeper.service.ActionResult;
import com.echo.minesweeper.service.GameStatus;
import com.echo.minesweeper.service.MinesweeperGame;
import com.echo.minesweeper.util.Command;
import com.echo.minesweeper.util.CommandParser;
import com.echo.minesweeper.util.GameTimer;
import com.echo.minesweeper.view.ConsoleView;

/**
 * 控制台交互的调度者：读输入、调游戏、把结果交给视图显示，并在合适时机启动或停止计时。
 */
public class GameController {

    private final Scanner scanner;
    private final ConsoleView view;
    private final CommandParser parser;
    private final GameTimer timer;

    public GameController() {
        this.scanner = new Scanner(System.in);
        this.parser = new CommandParser();
        this.view = new ConsoleView();
        this.timer = new GameTimer();
    }

    /** 主循环：选难度、开局，然后反复“显示棋盘 → 读命令 → 执行”直到游戏结束。 */
    public void run() {
        view.showWelcome();

        Difficulty difficulty = chooseDifficulty();
        if (difficulty == null) {
            return;
        }

        Board board = new Board(
                difficulty.getRows(),
                difficulty.getCols(),
                difficulty.getMineCount()
        );
        MinesweeperGame game = new MinesweeperGame(board, new Random());

        while (!game.isGameOver()) {
            view.showGameInfo(difficulty, timer.elapsedSeconds());
            view.showBoard(board);
            view.showPrompt();

            if (!scanner.hasNextLine()) {
                System.out.println();
                return;
            }

            Command command = parser.parse(
                    scanner.nextLine(),
                    board.getRows(),
                    board.getCols()
            );

            switch (command.getType()) {
                case OPEN:
                    handleOpen(game, command);
                    break;

                case FLAG:
                    handleFlag(game, command);
                    break;

                case QUIT:
                    timer.stop();
                    System.out.println("游戏已退出。");
                    return;

                case INVALID:
                    view.showError(
                            command.getMessage() == null ? "输入格式错误" : command.getMessage()
                    );
                    break;
            }
        }

        view.showBoard(board);
        view.showGameResult(
                game.getStatus(),
                difficulty,
                timer.elapsedSeconds()
        );
    }

    private Difficulty chooseDifficulty() {
        view.showDifficultyMenu();

        while (true) {
            view.showDifficultyPrompt();

            if (!scanner.hasNextLine()) {
                System.out.println();
                return null;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    return Difficulty.BEGINNER;

                case "2":
                    return Difficulty.INTERMEDIATE;

                case "3":
                    return Difficulty.EXPERT;

                case "q":
                case "quit":
                    System.out.println("已取消游戏。");
                    return null;

                default:
                    view.showError("难度只能输入1、2、3或quit");
                    break;
            }
        }
    }

    private void handleOpen(MinesweeperGame game, Command command) {
        GameStatus previousStatus = game.getStatus();

        ActionResult result = game.openCell(command.getRow(), command.getCol());

        if (result == ActionResult.SUCCESS && previousStatus == GameStatus.READY) {
            timer.start();
        }

        if (game.isGameOver()) {
            timer.stop();
        }

        showFailure(result);
    }

    private void handleFlag(MinesweeperGame game, Command command) {
        showFailure(game.flagCell(command.getRow(), command.getCol()));
    }

    /** 把操作结果翻译成面向玩家的一句话提示，成功时不打扰玩家。 */
    private void showFailure(ActionResult result) {
        switch (result) {
            case SUCCESS:
                break;

            case GAME_OVER:
                view.showError("游戏已经结束");
                break;

            case OUT_OF_BOUNDS:
                view.showError("坐标越界，请输入当前棋盘范围内的坐标");
                break;

            case ALREADY_REVEALED:
                view.showError("该格子已经翻开，不能再操作");
                break;

            case FLAGGED:
                view.showError("该格子已经插旗，请先取消旗帜");
                break;
        }
    }
}
