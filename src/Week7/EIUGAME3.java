package Week7;
import java.io.IOException;
import java.io.InputStream;

import java.util.Arrays;
import java.util.InputMismatchException;


public class EIUGAME3 {
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) {
        int row = ni();
        int column = ni();
        long[][] matrix = new long[row + 1][column + 1];
        for (int i = 0; i <= row; i++) {
            if (i == 0 ) {
                for (int j = 0; j <= column; j++) {
                    matrix[i][j] = Long.MIN_VALUE;
                }
            } else {
                for (int j = 0; j <= column; j++) {
                    if (j == 0) {
                        matrix[i][j] = Long.MIN_VALUE;
                    } else {
                        matrix[i][j] = nl();
                    } 
                }
            }
        }

        matrix[0][1] = 0;
        long[][] ways = new long[row + 1][column + 1]; 
        ways[0][1] = 1;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= column; j++) {
                matrix[i][j] += Math.max(matrix[i-1][j], matrix[i][j-1]);
                if (matrix[i-1][j] < matrix[i][j-1]) {
                    ways[i][j] = ways[i][j-1];
                } else if (matrix[i-1][j] > matrix[i][j-1]) {
                    ways[i][j] = ways[i-1][j];
                } else {
                    ways[i][j] = (ways[i][j-1] + ways[i-1][j]) % 10000000;
                }
                if (i == 1 && j == 1) {
                    continue;
                } 
            }
        }

        int i = row;
        int j = column;
        while (i > 1 || j > 1) {
            if (i-1 < 1) {
                sb.append("R").append(" ");
                j--;
                continue;
            }
            if (j-1 < 1) {
                sb.append("D").append(" ");
                i--;
                continue;
            }
            if (matrix[i-1][j] < matrix[i][j-1]) {
                sb.append("R").append(" ");
                j--;
            } else{
                sb.append("D").append(" ");    
                i--;
            }
        }

        System.out.println(matrix[row][column]);
        System.out.println(ways[row][column]);

		if (row != 1 || column != 1) {
			sb.deleteCharAt(sb.length() -1);
			System.out.println(sb.reverse());
		}
    }

    static InputStream is = System.in;
	static byte[] inbuf = new byte[1 << 24];
	static int lenbuf = 0, ptrbuf = 0;

	static int readByte() {
		if (lenbuf == -1)
			throw new InputMismatchException();
		if (ptrbuf >= lenbuf) {
			ptrbuf = 0;
			try {
				lenbuf = is.read(inbuf);
			} catch (IOException e) {
				throw new InputMismatchException();
			}
			if (lenbuf <= 0)
				return -1;
		}
		return inbuf[ptrbuf++];
	}

	static boolean isSpaceChar(int c) {
		return !(c >= 33 && c <= 126);
	}

	static int skip() {
		int b;
		while ((b = readByte()) != -1 && isSpaceChar(b))
			;
		return b;
	}

	static double nd() {
		return Double.parseDouble(ns());
	}

	static char nc() {
		return (char) skip();
	}

	static String ns() {
		int b = skip();
		StringBuilder sb = new StringBuilder();
		while (!(isSpaceChar(b))) {
			sb.appendCodePoint(b);
			b = readByte();
		}
		return sb.toString();
	}

	static char[] ns(int n) {
		char[] buf = new char[n];
		int b = skip(), p = 0;
		while (p < n && !(isSpaceChar(b))) {
			buf[p++] = (char) b;
			b = readByte();
		}
		return n == p ? buf : Arrays.copyOf(buf, p);
	}

	static int ni() {
		int num = 0, b;
		boolean minus = false;
		while ((b = readByte()) != -1 && !((b >= '0' && b <= '9') || b == '-'))
			;
		if (b == '-') {
			minus = true;
			b = readByte();
		}
		while (true) {
			if (b >= '0' && b <= '9') {
				num = num * 10 + (b - '0');
			} else {
				return minus ? -num : num;
			}
			b = readByte();
		}
	}

	static long nl() {
		long num = 0;
		int b;
		boolean minus = false;
		while ((b = readByte()) != -1 && !((b >= '0' && b <= '9') || b == '-'))
			;
		if (b == '-') {
			minus = true;
			b = readByte();
		}
		while (true) {
			if (b >= '0' && b <= '9') {
				num = num * 10 + (b - '0');
			} else {
				return minus ? -num : num;
			}
			b = readByte();
		}
	}
}
