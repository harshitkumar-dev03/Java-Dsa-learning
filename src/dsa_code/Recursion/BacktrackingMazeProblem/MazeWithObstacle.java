package Recursion.BacktrackingMazeProblem;

import java.util.ArrayList;
import java.util.Arrays;

public class MazeWithObstacle {
    static void main(String[] args) {
        boolean [][] maze = {{true,true,true},
                {true,true,true},
                {true,true,true}};
        int[][] path = new int[maze.length][maze[0].length];
        MazeProblemWithPathAll(maze,0,0,"",path,1);
    }
    static void MazeProblemWithPathAll(boolean[][] maze, int row ,int col, String ans,int[][] path,int mark){
           if(row == maze.length-1 && col == maze[0].length-1){
               path[row][col] = mark;
               System.out.println(ans);
               for(int[] item : path){
                   System.out.println(Arrays.toString(item));
               }
               return;
           }
           if(!maze[row][col]){
               return;
           }
           maze[row][col] = false;
           path[row][col] = mark;
           if(row < maze.length-1){
               MazeProblemWithPathAll(maze,row+1,col,ans+"D",path,mark+1);
           }
           if(col < maze[0].length-1){
               MazeProblemWithPathAll(maze,row,col+1,ans+"R",path,mark+1);
           }
           if(row > 0){
               MazeProblemWithPathAll(maze,row-1,col,ans+ "U",path,mark+1);
           }
           if(col > 0){
            MazeProblemWithPathAll(maze,row,col-1,ans+ "L",path,mark+1);
           }
           maze[row][col] = true;
           path[row][col] = 0;
    }
}
