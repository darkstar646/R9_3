
/*public class MyNumberMultiply extends MyFrame2 {
	
	int[][] a = {{3, 7, 0}, {2, 5, 4}, {4, 7, 0}};
	int[][] b = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
	int[][] m = new int[3][3];
	
	
	
	public void run() {
		setSize(400,600);
		int y=100;
		for(int i=0; i<m.length; i++) {
			int x=100;
			for(int j=0; j<m[i].length; j++) {
				
				x+=70;
			}
			y+=70;
		}
		
	}
		
	public static void main(String[] args) {
		MyFrame2 f=new  MyNumberMultiply();
	}
}
*/

public class MyNumberMultiply extends MyFrame2 {
	
	int[][] a = {{3, 7, 0}, {2, 5, 4}, {4, 7, 0}};
	int[][] b = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
	int[][] m = new int[3][3];
	
	
	
	public void run() {
		setSize(400,400);
		
		for (int i = 0; i < a.length; i++) {          // Aの行
            for (int j = 0; j < b[i].length; j++) {      // Bの列
                for (int k = 0; k < b[i].length; k++) {  // Aの列 = Bの行
                    m[i][j] += a[i][k] * b[k][j];
                }
            }
        }

		
		int y=100;
		for(int i=0; i<m.length; i++) {
			int x=100;
			for(int j=0; j<m[i].length; j++) {
				drawString(""+m[i][j], x, y, 50);
				
				x+=70;
			}
			y+=70;
		}
		
	}
		
	public static void main(String[] args) {
		MyFrame2 f=new  MyNumberMultiply();
	}
}
