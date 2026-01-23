/** 백준 1932.S1.정수 삼각형 **/

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;
import java.util.Queue;
import java.util.ArrayDeque;

public class Main {
    private static int N;
    private static int[][] triangle;
    private static int[] dx = {1, 1}; // 왼쪽 선택 -> 행 +1 이동, 오른쪽 선택 -> 행 + 1, 열 +1
    private static int[] dy = {0, 1};
    private static int[] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());

        triangle = new int[N][N];
        dp = new int[N];

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for(int j = 0; j <= i; j++) {
                triangle[i][j] = Integer.parseInt(st.nextToken());
            }
        }

    }

    private static void bfs() {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {triangle[0][0], 0});

        while(!q.isEmpty()) {
            int[] curNum, curDepth = q.poll();




        }
    }
}