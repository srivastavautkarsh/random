# The isBadVersion API is already defined for you.
# def isBadVersion(version: int) -> bool:


class Solution:
    def firstBadVersion(self, n: int) -> int:
        if n == 1:
            return 1
        if n == 2:
            return 1 if isBadVersion(1) else 2
        return self.binarySearchVersion(1, n)

    def binarySearchVersion(self, l: int, r: int) -> int:
        if l == r:
            return l
        if l + 1 == r:
            return l if isBadVersion(l) else r
        mid = l + (r - l) // 2
        return (
            self.binarySearchVersion(l, mid)
            if isBadVersion(mid)
            else self.binarySearchVersion(mid + 1, r)
        )
