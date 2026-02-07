public class printpathbacktracking {
    public static void main(String[] args) {
        int row = 3;
        int colum = 3;
        boolean[][] arr = new boolean[row][colum];
        maze(0,0,row-1,colum-1,"",arr);
    }

    private static void maze(int sr,int sc,int er,int ec,String s,boolean[][] arr){
        if(sr<0 || sc<0) return;   // this condition for up and left
        if(sr>er || sc>ec) return;  
        if(arr[sr][sc]==true) return;
        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }
        arr[sr][sc] = true; 
        // go right
        maze(sr, sc+1, er, ec, s+"RIGHT ", arr);
        // go left
        maze(sr, sc-1, er, ec, s+"LEFT ", arr);
        // go up
        maze(sr-1, sc, er, ec, s+"UP ", arr);
        // go down
        maze(sr+1, sc, er, ec, s+"DOWN ", arr);
        arr[sr][sc] = false;
    }
    
}
