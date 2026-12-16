class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int rows = grid.length, cols = grid[0].length;
        int size = rows * cols;
        int source = (size - k % size) % size;
        List<List<Integer>> result = new ArrayList<>(rows);

        for (int r = 0; r < rows; r++) {
            List<Integer> row = new ArrayList<>(cols);
            for (int c = 0; c < cols; c++) {
                row.add(grid[source / cols][source % cols]);
                if (++source == size) source = 0;
            }
            result.add(row);
        }
        return result;
    }
}