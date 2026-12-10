class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        rows, cols, boxes = {}, {}, {}

        for r in range(len(board)):
            for c in range(len(board[0])):
                if board[r][c] != ".":
                    if r not in rows:
                        rows[r] = set()

                    if board[r][c] in rows[r]:
                        return False

                    rows[r].add(board[r][c])

                    if c not in cols:
                        cols[c] = set()
                    
                    if board[r][c] in cols[c]:
                        return False
                    
                    cols[c].add(board[r][c])

                    box = 3 * (r // 3) + c // 3

                    if box not in boxes:
                        boxes[box] = set()
                    
                    if board[r][c] in boxes[box]:
                        return False
                    
                    boxes[box].add(board[r][c])
        
        return True