public class backtracking {
    public static void main(String[] args) {
        int row = 15;
        int colum = 15;
        int count = maze(1,1,row,colum);
        System.out.println(count);
    }

    private static int maze(int sr,int sc,int er,int ec){
        if(sr>er || sc>ec) return 0;
        if(sr==er && sc==ec) return 1;
        int downways = maze(sr+1, sc, er, ec);
        int rightways =  maze(sr, sc+1, er, ec);
        int totalways = rightways + downways;
        return totalways;
    }
    
}
