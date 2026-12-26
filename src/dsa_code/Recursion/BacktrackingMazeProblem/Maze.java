package Recursion.BacktrackingMazeProblem;

import java.util.ArrayList;

public class Maze {
    static void main(String[] args) {
        //System.out.println(MazeProblem(3,3));
        MazeProblemWithPath(3,3,"");
        ArrayList<String> list = new ArrayList<>();
     //   System.out.println(MazeProblemArraylist(3,3,"",list));
       // System.out.println(MazeProblemArraylistNotArg(3,3,""));
    }
    static void MazeProblemWithPath(int row,int col,String ans){
        if(row == 1 && col == 1){
            System.out.println(ans);
            return;
        }
        if(col > 1){
            MazeProblemWithPath(row,col-1,ans+"R");
        }
        if(row >1){
           MazeProblemWithPath(row-1,col,ans+"D");
        }
        if(row > 1 && col > 1){
            MazeProblemWithPath(row-1,col-1,ans+"L");
        }
    }
    static int MazeProblem(int row,int col){
        if(row == 1 || col == 1){
            return 1;
        }
        int left = MazeProblem(row,col-1);
        int right = MazeProblem(row-1,col);
        return left+right;
    }
    static ArrayList<String> MazeProblemArraylist(int row, int col,String ans, ArrayList<String> list){
        if(row == 1 && col == 1){
            list.add(ans);
            return list;
        }
        if(col > 1){
            ArrayList<String> left = MazeProblemArraylist(row,col-1,ans+"R",list);
        }
        if(row >1){
           ArrayList<String> right=  MazeProblemArraylist(row-1,col,ans+"D",list);
        }
        return list;
    }
    static ArrayList<String> MazeProblemArraylistNotArg(int row, int col,String ans){
        if(row == 1 && col == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(ans);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        if(col > 1){
            list.addAll(MazeProblemArraylistNotArg(row,col-1,ans+"R"));
        }
        if(row >1){
            list.addAll(MazeProblemArraylistNotArg(row-1,col,ans+"D"));
        }
       return list;
    }
}
