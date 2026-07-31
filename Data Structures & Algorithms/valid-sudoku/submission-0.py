class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        rows = [set() for _ in range(9)]
        cols = [set() for _ in range(9)]
        boxes = [set() for _ in range(9)]
        row_len = len(board)
        col_len = len(board[0])
        for cl in range(col_len):
            for rw in range(row_len):
                if board[rw][cl] == '.':
                    continue
                if board[rw][cl] in cols[rw]:
                    return False
                cols[rw].add(board[rw][cl])

        for rw in range(row_len):
            for cl in range(col_len):
                if board[rw][cl] == '.':
                    continue
                if board[rw][cl] in rows[cl]:
                    return False
                rows[cl].add(board[rw][cl])
        for rw in range(row_len):
            for cl in range(col_len):
                if board[rw][cl] == '.':
                    continue
                box_idx = (rw // 3) * 3 + (cl // 3)
                if board[rw][cl] in boxes[box_idx]:
                    return False
                boxes[box_idx].add(board[rw][cl])
        return True