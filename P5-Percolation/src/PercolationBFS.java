import java.util.LinkedList;
import java.util.Queue;

public class PercolationBFS extends PercolationDefault {

    public PercolationBFS(int size) {
        super(size);
    }
    @Override
    protected void search(int row, int col) {
		
		if (!inBounds(row,col)) return;
		if (isFull(row, col) || !isOpen(row, col))return;

    
        int[] rd = {-1,1,0,0};
        int[] cd = {0,0,-1,1};

        Queue<int[]> qp = new LinkedList<>();
        myGrid[row][col] = FULL;  // mark pixel
    
        qp.add(new int[]{row,col});
        while (qp.size() != 0){
            int[] p = qp.remove();
            for(int k=0; k < rd.length; k++){
                int nr = p[0] + rd[k];
                int nc = p[1] + cd[k];
                if (inBounds(nr,nc) && isOpen(nr, nc) && !isFull(nr, nc)){
                    qp.add(new int[]{nr,nc});
                    myGrid[nr][nc] = FULL;
                   
                    
                }
            }
        }
    }
}
