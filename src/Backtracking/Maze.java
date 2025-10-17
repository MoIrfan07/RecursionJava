package Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Maze {
    public static void main(String[] args) {
        boolean[][] board = {
                {true, true, true},
                {true, false, true},
                {true, true, true},
        };
        boolean[][] board1 = {
                {true, true, true},
                {true, true, true},
                {true, true, true},
        };
        int [][] path = new int[board1.length][board1[0].length];
        AllPathPrint("", board1, 0, 0, path, 1);
        System.out.println("------------------------------------------");
        AllPath("", board1, 0, 0);
        System.out.println("------------------------------------------");
        PathRestrictions("", board, 0, 0);
        System.out.println("------------------------------------------");
        System.out.println(PathCount(3, 3));
        System.out.println("------------------------------------------");
        MazeSteps("", 3, 3);
        System.out.println("------------------------------------------");
        System.out.println(MazeStepsList("", 3, 3));
        System.out.println("------------------------------------------");
        MazeStepsDiagonal("", 3, 3);
        System.out.println("------------------------------------------");
        System.out.println(MazeStepsListDiagonal("", 3, 3));
        System.out.println("------------------------------------------");
        System.out.println(PathCountDiagonal(3, 3));
        System.out.println("------------------------------------------");
    }
    static int PathCount(int r, int c){
        if (r == 1 || c == 1){
            return 1;
        }
        int left = PathCount(r - 1, c);
        int right = PathCount(r, c -1);
        return left + right;
    }
    static void MazeSteps(String p, int r, int c){
        if (r == 1 && c == 1){
            System.out.println(p);
            return;
        }
        if (r > 1){
            MazeSteps(p + 'D', r - 1, c);
        }
        if (c > 1){
            MazeSteps(p + 'R', r, c - 1);
        }
    }
    static ArrayList<String> MazeStepsList(String p, int r, int c){
        if (r == 1 && c == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        if (r > 1){
            list.addAll(MazeStepsList(p + 'D', r - 1, c));
        }
        if (c > 1){
            list.addAll(MazeStepsList(p + 'R', r, c - 1));
        }
        return list;
    }
    static void MazeStepsDiagonal(String p, int r, int c){
        if (r == 1 && c == 1){
            System.out.println(p);
            return;
        }
        if (r > 1 && c > 1){ // go diagonal
            MazeStepsDiagonal(p + 'D', r - 1, c - 1);
        }
        if (r > 1){ // go down
            MazeStepsDiagonal(p + 'V', r - 1, c);
        }
        if (c > 1){ // go right
            MazeStepsDiagonal(p + 'H', r, c - 1);
        }
    }
    static ArrayList<String> MazeStepsListDiagonal(String p, int r, int c){
        if (r == 1 && c == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        if (r > 1 && c > 1){
            list.addAll(MazeStepsListDiagonal(p + 'D', r - 1, c - 1));
        }
        if (r > 1){
            list.addAll(MazeStepsListDiagonal(p + 'V', r - 1, c));
        }
        if (c > 1){
            list.addAll(MazeStepsListDiagonal(p + 'H', r, c - 1));
        }
        return list;
    }
    static int PathCountDiagonal(int r, int c){
        if (r == 1 || c == 1){
            return 1;
        }
        int dia = PathCountDiagonal(r - 1, c - 1);
        int left = PathCountDiagonal(r - 1, c);
        int right = PathCountDiagonal(r, c -1);
        return left + right + dia;
    }
    static void PathRestrictions(String p, boolean[][] maze, int r, int c){
        if (r == maze.length - 1 && c == maze[0].length - 1){
            System.out.println(p);
            return;
        }
        if (!maze[r][c]){
            return;
        }

        if (r < maze.length - 1){
            PathRestrictions(p + 'D', maze, r + 1, c);
        }
        if (c < maze[0].length - 1){
            PathRestrictions(p + 'R', maze, r, c + 1);
        }

    }
    static void AllPath(String p, boolean[][] maze, int r, int c){
        if (r == maze.length - 1 && c == maze[0].length - 1){
            System.out.println(p);
            return;
        }
        if (!maze[r][c]){
            return;
        }
        maze[r][c] = false;
        if (r < maze.length - 1){
            AllPath(p + 'D', maze, r + 1, c);
        }
        if (c < maze[0].length - 1){
            AllPath(p + 'R', maze, r, c + 1);
        }
        if (r > 0){
            AllPath(p + 'U', maze, r - 1, c);
        }
        if (c > 0){
            AllPath(p + 'L', maze, r, c - 1);
        }
        maze[r][c] = true;
    }
    static void AllPathPrint(String p, boolean[][] maze, int r, int c, int[][] path, int step){
        if (r == maze.length - 1 && c == maze[0].length - 1){
            path[r][c] = step;
            for (int[] arr : path){
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            return;
        }
        if (!maze[r][c]){
            return;
        }
        maze[r][c] = false;
        path[r][c] = step;
        if (r < maze.length - 1){
            AllPathPrint(p + 'D', maze, r + 1, c, path, step + 1);
        }
        if (c < maze[0].length - 1){
            AllPathPrint(p + 'R', maze, r, c + 1, path, step + 1);
        }
        if (r > 0){
            AllPathPrint(p + 'U', maze, r - 1, c, path, step + 1);
        }
        if (c > 0){
            AllPathPrint(p + 'L', maze, r, c - 1, path, step + 1);
        }
        maze[r][c] = true;
        path[r][c] = 0;
    }
}
