package sudokuSolver;
// tests: 
// (no box needed): 4 2 1 2 3 2 3 1 3 2 4 4 1
// (1 time run box test): 3 1 1 1 4 2 1 2 2 2 
// (unsolvable): 4 1 1 1 2 2 2 3 2 3 4 3 3 

/* todo:
 * find condition for unsolvable puzzles
 * fix the checkBox method to be dynamic
 * 
 * 
 * make it 9x9
 */


import java.util.Arrays;
import java.util.Scanner;


public class SodokuSolver4x4 {

	public static int n=4; //4x4 sudoku
	
	public static void main(String[] args) {
		boolean[][][] possible=new boolean[n][n][n];
		fillTrue(possible);
		int[][] puzzle=new int[n][n];
		Scanner in=new Scanner(System.in);
		System.out.print("insert number of known numbers: ");
		int known=in.nextInt();
		for(int i=0;i<known;i++) {
			int m=in.nextInt();
			puzzle[in.nextInt()-1][in.nextInt()-1]=m;
		}
		print2dI(puzzle);
		falseFound(possible, puzzle);
		System.out.print("press anything to solve: ");
		in.next();
		in.close();
		search(possible, puzzle);
	}
	
	
	
	
	
	public static void search(boolean[][][] ddd, int[][] dd) {
		if(foundAll(dd)) {
			System.out.println("Puzzle Solved.");
			print2dI(dd);
			System.exit(0);
		}
//		if(!foundAll(dd) && !lastPossibleCheck(ddd,dd)) {
//			System.out.println("solving puzzle is impossible.");
//			print2dI(dd);
//			System.exit(0);
//		}
		outerLoop:
		for(int i=0;i<dd.length;i++) {
			for(int j=0;j<dd[i].length;j++) {
				if(!isEmpty(dd,i,j)) {
					checkRow(ddd, dd, i, i, j);
					checkColumn(ddd, dd, j, i, j);
					checkBox(ddd,dd,i,j,i,j);
					if(lastPossibleCheck(ddd,dd)) break outerLoop;
				}
			}
		}
		int[] append=lastPossibleArr(ddd,dd);
		dd[append[0]][append[1]]=append[2]+1;
		print2dI(dd);
		search(ddd,dd);
	}


	
	public static boolean foundAll(int[][] dd) {
		for(int i=0;i<dd.length;i++) {
			for(int j=0;j<dd[i].length;j++) {
				if(dd[i][j]==0) return false;
			}
		}
		return true;
	}
	
	
	
	public static void checkRow(boolean[][][] ddd, int[][] dd, int i, int I, int J) {
		for(int j=0;j<dd[i].length;j++) {
			ddd[i][j][dd[I][J]-1]=false; //-1 since the 2d int array has elements, not indeces
		}
	}
	public static void checkColumn(boolean[][][] ddd, int[][] dd, int j, int I, int J) {
		for(int i=0;i<n;i++) {
			ddd[i][j][dd[I][J]-1]=false; //-1 since the 2d int array has elements, not indeces
		}
	}
	public static void checkBox(boolean[][][] ddd, int[][] dd, int i, int j, int I, int J) {
		if((i==0||i==1) && (j==0||j==1)) {
			for(int m=1; m<=2;m++) {
				ddd[m-1][0][dd[I][J]-1]=false;
				ddd[m-1][1][dd[I][J]-1]=false;
			}
		}
		else if((i==0||i==1) && (j==2||j==3)) {
			for(int m=1; m<=2;m++) {
				ddd[m-1][2][dd[I][J]-1]=false;
				ddd[m-1][3][dd[I][J]-1]=false;
			}
		}
		else if((i==2||i==3) && (j==0||j==1)){
			for(int m=3; m<=4;m++) {
				ddd[m-1][0][dd[I][J]-1]=false;
				ddd[m-1][1][dd[I][J]-1]=false;
			}
		}
		else if((i==2||i==3) && (j==2||j==3)){
			for(int m=3; m<=4;m++) {
				ddd[m-1][2][dd[I][J]-1]=false;
				ddd[m-1][3][dd[I][J]-1]=false;
			}
		}
		else {
			System.out.println("checkBox error");
			System.exit(0);
		}
	}
	
	
	
	public static void falseFound(boolean[][][] ddd, int[][] dd) {
		for(int i=0;i<dd.length;i++) {
			for(int j=0;j<dd[i].length;j++) {
				if(dd[i][j]!=0) {
					for(int k=0;k<n;k++) {
						ddd[i][j][k]=false;
					}
				}
			}
		}
	}
	
	
	public static int[] lastPossibleArr(boolean[][][] ddd, int[][] dd) {
		int[] a=new int[3];
		for(int i=0;i<dd.length;i++) {
			for(int j=0;j<dd[i].length;j++) {
				if(dd[i][j]==0) {
					if(lastPossible(ddd[i][j])) {
						a[0]=i;
						a[1]=j;
						a[2]=lastPossibleInt(ddd[i][j]);
						return a;
					}
				}
			}
		}
		return a;
	}
	

	
	
	public static boolean lastPossibleCheck(boolean[][][] ddd, int[][] dd) {
		for(int i=0;i<dd.length;i++) {
			for(int j=0;j<dd[i].length;j++) {
				if(dd[i][j]==0) {
					if(lastPossible(ddd[i][j])) {
						return true;
					}
				}
			}
		}
		return false;
	}
	
	
	public static boolean lastPossible(boolean[] b) {
		int n=Integer.MAX_VALUE;
		for(int i=0;i<b.length;i++) {
			if(b[i]) {
				n=i;
				break;
			}
		}
		if(n<Integer.MAX_VALUE) {
			if(checkTrue(b, n)) return false;
			else return true;
		}
		else return false;
	}
	
	public static int lastPossibleInt(boolean[] b) {
		int n=Integer.MAX_VALUE;
		for(int i=0;i<b.length;i++) {
			if(b[i]) {
				n=i;
				break;
			}
		}
		if(n<Integer.MAX_VALUE) {
			if(checkTrue(b, n)) return -1;
			else return n;
		}
		else return -1;
	}
	
	
	public static boolean checkTrue(boolean[] b, int n) {
		if (n+2>b.length) return false;
		else {
			for(int i=n+1;i<b.length;i++) {
				if(b[i]) return true;
			}
			return false;
		}
	}
	
	
	
	public static boolean checkPossible(boolean[][][] ddd, int i, int j, int n) {
		return ddd[i][j][n];
	}
	public static boolean isEmpty(int[][] dd, int i, int j) {
		return dd[i][j]==0;
	}
	public static void fillTrue(boolean[][][] ddd) {
		for(int i=0;i<ddd.length;i++) {
			for(int j=0;j<ddd[i].length;j++) {
				for(int k=0;k<ddd[i][j].length;k++) {
					ddd[i][j][k]=true;
				}
			}
		}
	}
	public static void print3dB(boolean[][][] ddd) {
		for(int i=0;i<ddd.length;i++) {
			for(int j=0;j<ddd[i].length;j++) {
				System.out.println(Arrays.toString(ddd[i][j]));
			}
		}
	}
	public static void print2dI(int[][] dd) {
		for(int i=0;i<dd.length;i++) {
			System.out.println(Arrays.toString(dd[i]));
		}
	}
	
}

