class Solution:
    def simplifiedFractions(self, n: int) -> list[str]:
        ans = list()
        if n <= 1:
            return ans
        for dr in range(2, n + 1):
            for nr in range(1, dr):
                if nr & 1 == 0 and dr & 1 == 0:
                    continue
                gcd = self.getGCD(nr, dr)
                if gcd == 1:
                    ans.append(f"{nr}/{dr}")
        return list(ans)

    def getGCD(self, nr: int, dr: int):
        if dr == 0 or nr == 0:
            return nr if nr != 0 else dr
        return self.getGCD(dr % nr, nr)
