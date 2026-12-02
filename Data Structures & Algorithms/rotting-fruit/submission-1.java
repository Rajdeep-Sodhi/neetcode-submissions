class Solution {
    /*
    maintain counter of all fresh fruit
    loop through matrix
    if 0, contuine
    if 2, add it to the bfs queue
    
    do bfs and each time a fresh fruit is hit, decrement counter

    after bfs check if counter == 0
    
    */
    public int orangesRotting(int[][] grid) {
        int freshCount = 0;
        Queue<int[]> queue = new LinkedList<>();

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1)
                    freshCount++;
                else if(grid[i][j] == 2)
                    queue.offer(new int[]{i, j});
            }
        }
        if(freshCount == 0) 
            return 0;
        if(queue.size() == 0)
            return -1;    

        int time = 0;
        int[][] dirs = { { -1, 0 }, { 0, -1 },
                         { 1, 0 }, { 0, 1 } };
        while (!queue.isEmpty() && freshCount > 0) {
            int round = queue.size();
            for(int k = 0; k < round; k++){
                int[] node = queue.poll();
                int row = node[0];
                int col = node[1];

                for (int[] dir : dirs) {
                    int r = row + dir[0];
                    int c = col + dir[1];
                    if (r >= grid.length || c >= grid[0].length || r < 0 ||
                        c < 0 || grid[r][c] != 1) {
                        continue;
                    }
                    else{
                        grid[r][c] = 2;
                        queue.add(new int[] { r, c }); 
                        freshCount--; 
                    }
                }
            }
            time++;
        }


        if(freshCount == 0)
            return time;
        return -1;
    }
}
