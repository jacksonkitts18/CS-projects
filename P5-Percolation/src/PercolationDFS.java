import java.util.*;
 
public class PercolationDFS extends PercolationDefault {

    public PercolationDFS(int size) {
        super(size);
    }
  
    @Override 
    protected void search (int row, int col) {
		  if (!inBounds(row, col)) return;
            if (isFull(row, col) || !isOpen(row, col)) return;

		int[] rd = {-1,0,0,1};
		int[] cd = {0,-1,1,0};
		
        Stack<int[]> stack = new Stack<>();
        myGrid[row][col] = FULL;               
        stack.push(new int[]{row,col});
         while (stack.size() != 0){
            int[] coords = stack.pop();
            for(int k=0; k < rd.length; k++){
               int nr = coords[0] + rd[k];
                int nc = coords[1] + cd[k];
                if (inBounds(nr,nc) && isOpen(nr, nc) && !isFull(nr,nc)){
                    myGrid[nr][nc] = FULL;
                    stack.push(new int[]{nr,nc});
                    
                }
            }
        }
    }
}
		
			