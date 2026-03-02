package comp.minesweeper.Model.Field;

import comp.minesweeper.Model.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CoverImpl implements Cover{
    private final Tile[][] cover;
    private final Board board;
    private final int width;
    private final int height;
    private final List<Tile> checkedTiles = new ArrayList<>();
    private final List<Tile> flaggedTiles = new ArrayList<>();

    public CoverImpl(Board b) {
        this.board = b;
        this.width = board.getWidth();
        this.height = board.getHeight();
        this.cover = new Tile[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                cover[i][j] = new TileImpl();
                cover[i][j].setPosn(new Posn(i, j));
            }
        }
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public Tile getTile(Posn p) {
        return cover[p.getRow()][p.getCol()];
    }

    @Override
    public Piece getPiece(Posn p) {
        return board.getPiece(p);
    }

    @Override
    public Model.STATUS click(Posn p) {
        Tile tile = getTile(p);
        Piece piece = getPiece(p);
        if (tile.isRevealed() || tile.isFlagged()) {
            return Model.STATUS.IN_PROGRESS;
        }
        tile.setRevealed(true);
        if (piece instanceof Bomb) {
            for (Bomb b : board.getBombs()) {
                getTile(b.getPosn()).setRevealed(true);
            }
            return Model.STATUS.END_GAME;
        } else if (piece instanceof Blank) {
            return Model.STATUS.IN_PROGRESS;
        } else {
            assert piece == null;
            chainReveal(p);
            checkedTiles.clear();
            return Model.STATUS.IN_PROGRESS;
        }
    }

    @Override
    public void flag(Posn p) {
        Tile tile = getTile(p);
        if (!tile.isRevealed() && !tile.isFlagged()) {
            tile.setFlagged(true);
            flaggedTiles.add(tile);
        } else if (tile.isFlagged()){
            tile.setFlagged(false);
            flaggedTiles.remove(tile);
        }
    }

    @Override
    public int getTotalFlags() {
        return board.getTotalBombs() - flaggedTiles.size();
    }

    @Override
    public void winFlags() {
        for (Tile f : flaggedTiles) {
            f.setResourcePath("flag_win.png");
        }
    }

    @Override
    public void chainReveal(Posn p) {
        Piece piece = getPiece(p);
        Tile tile = getTile(p);

        if (piece instanceof Blank || piece instanceof Bomb) {
            return;
        }

        for (int a = -1; a < 2; a++) {
            for (int b = -1; b < 2; b++) {
                Posn newPos = new Posn(p.getRow() + a, p.getCol() + b);
                if (newPos.getRow() < 0
                        || newPos.getRow() >= cover.length
                        || newPos.getCol() < 0
                        || newPos.getCol() >= cover[0].length) {
                    continue;
                }
                Piece newPiece = getPiece(newPos);
                Tile newTile = getTile(newPos);
                if (newTile.isRevealed()) flaggedTiles.remove(newTile);
                newTile.setRevealed(true);
                if (newPiece instanceof Blank || newPiece instanceof Bomb || checkedTiles.contains(newTile)) {
                    continue;
                }
                assert newPiece == null;
                checkedTiles.add(tile);
                chainReveal(newPos);
            }
        }
    }

    public void draw(Cover c) {
        for (int i = 0; i < c.getHeight(); i++) {
            for (int j = 0; j < c.getWidth(); j++) {
                if (cover[i][j].isRevealed()) {
                    System.out.print("[ ]");
                } else if (!cover[i][j].isRevealed()) {
                    System.out.print("[C]");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        BoardImpl board = new BoardImpl(5, 4, 3);
        CoverImpl cover = new CoverImpl(board);
        board.draw(board);
        cover.draw(cover);

        Scanner scanner = new Scanner(System.in);
        String input = "";
        while (!input.equals("exit")) {
            switch (input) {
                case "upL" -> cover.click(new Posn(0, 0));
                case "upR" -> cover.click(new Posn(0, 4));
                case "downL" -> cover.click(new Posn(3, 0));
                case "downR" -> cover.click(new Posn(3, 4));
                default -> System.out.println("Try again!");
            }
            board.draw(board);
            System.out.println();
            cover.draw(cover);
            input = scanner.nextLine();
        }
    }
}
