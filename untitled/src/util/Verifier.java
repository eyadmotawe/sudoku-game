package util;

import java.util.ArrayList;
import java.util.List;

public class Verifier {

    private static Verifier instance;
    private Verifier() {

    }
    public static Verifier getInstance() {
        if (instance == null) {
            instance = new Verifier();
        }
        return instance;
    }
    public boolean verify(int[][] board) {
        List<String> errors = new ArrayList<>();

        for (int row = 0; row < 9; row++) {
            analyzeSegment(board[row], "ROW", row, errors);
        }
        if (!errors.isEmpty()) errors.add("------------------------------------------");

        for (int col = 0; col < 9; col++) {
            int[] columnData = new int[9];
            for (int row = 0; row < 9; row++) {
                columnData[row] = board[row][col];
            }
            analyzeSegment(columnData, "COL", col, errors);
        }
        if (!errors.isEmpty()) errors.add("------------------------------------------");

        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {
                int[] boxData = new int[9];
                int index = 0;
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        int currentRow = boxRow * 3 + i;
                        int currentCol = boxCol * 3 + j;
                        boxData[index++] = board[currentRow][currentCol];
                    }
                }
                int boxNumber = (boxRow * 3) + boxCol;
                analyzeSegment(boxData, "BOX", boxNumber, errors);
            }
        }

        return errors.isEmpty();
//        printResult(errors);
    }

    private void printResult(List<String> errors) {
        boolean hasRealErrors = false;
        for (String err : errors) {
            if (!err.startsWith("-")) hasRealErrors = true;
        }

        if (!hasRealErrors) {
            System.out.println("VALID");
        } else {
            System.out.println("INVALID");
            for (String error : errors) {
                System.out.println(error);
            }
        }
    }
    public static void analyzeSegment(int[] unit, String type, int index, List<String> errors) {
        List<Integer>[] positions = new ArrayList[10];

        for (int i = 0; i <= 9; i++) {
            positions[i] = new ArrayList<>();
        }

        for (int i = 0; i < 9; i++) {
            int num = unit[i];
            if (num >= 1 && num <= 9) {
                positions[num].add(i + 1);
            }
        }

        for (int num = 1; num <= 9; num++) {
            if (positions[num].size() > 1) {
                String errorMsg = String.format("%s %d, #%d, %s",
                        type, (index + 1), num, positions[num].toString());
                errors.add(errorMsg);
            }
        }
    }
}
