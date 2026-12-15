
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int count = 0;
        boolean[] visited = new boolean[n];//initially false
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                q.add(i);
                visited[i] = true;
                while (!q.isEmpty()) {
                    int front = q.remove();
                    for (int j = 0; j < n; j++) {
                        if (isConnected[front][j] == 1 && !visited[j]) {
                            q.add(j);
                            visited[j] = true;
                        }
                    }
                }
            }
        }
        return count;
    }
}
