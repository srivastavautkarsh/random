class Solution:
    def hammingDistance(self, x: int, y: int) -> int:
        return self.count_bits(x^y)
    def count_bits(self, n: int) -> int:
        if (n==0) : return 0
        if (n==1) : return 1
        return (n & 1) + self.count_bits(n//2)