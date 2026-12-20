class Solution:
    def restoreIpAddresses(self, s: str) -> list[str]:
        ans = []
        l = len(s)
        if ( l<4 or l>12 or not(s.isdigit()) ) : return ans
        for i in range(1,l-2):
            first=s[0:i]
            for j in range(i+1,l-1):
                second=s[i:j]
                for k in range(j+1,l):
                    third=s[j:k]
                    fourth=s[k:l]
                   # print(f"{first}.{second}.{third}.{fourth}")
                    if(len(first)+len(second)+len(third)+len(fourth)!=len(s)):continue
                    if(len(first)==0 or len(first)>3 or len(second)==0 or len(second)>3 or len(third)==0 or len(third)>3 or len(fourth)==0 or len(fourth)>3) :continue
                    if(len(first)>1 and first.startswith("0")) :continue
                    if(len(second)>1 and second.startswith("0")): continue
                    if(len(third)>1 and third.startswith("0")) :continue
                    if(len(fourth)>1 and fourth.startswith("0")): continue
                    
                    if(len(first)==3 and int(first)>255) :continue
                    if(len(second)==3 and int(second)>255) :continue
                    if(len(third)==3 and int(third)>255) :continue
                    if(len(fourth)==3 and int(fourth)>255) :continue
                    ans.append(f"{first}.{second}.{third}.{fourth}")
        '''if(len(s)<4 or len(s)>12) return ans
        limit1= (3 if len(s)>6 else len(s)-3)
        if(s.startsWith("0",0,1)){
            limit1=1
        }
        for(i in range(1,limit1)):
            if(i==3 and int(s[0:i])>=256):
                continue
            for(j in range(i+1,(i+4 if len(s)-i>5 else len(s)-2))):
                first=""
                if((j-i!=1 and s[j:j+1].startsWith("0")) or (j-i==3 and int(s[i+1:j])>=256)):
                    continue
                else: first=s[i+1:j]
                for(k in range(j+1,(j+4 if len(s)-j>4 else len(s)-1))):
                    if(not(isdigit(first))): continue
                    second=""
                    if((k-j!=1 and s[k:k+1].startsWith("0") or (k-j==3 and int(s[j+1:k])>=256)):
                        continue
                    else: first=s[j+1:k]
                    for(r in range(k+1,(3 if len(s)-k>3 else len(s)))):
                        if((r-k!=1 and s[r:r+1].startsWith("0")) or (r-k==3 and int(s[k+1:r])>=256)):
                            continue
                        else third=s[k+1:r]
                        if(isdigit(first) and isdigit(second) and isdigit(third) and isdigit(fourth)):
                            ans.add(f"{first}.{second}.{third}.{fourth}")
        '''
        return ans