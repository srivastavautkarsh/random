# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    pattern1=[]
    def leafSimilar(self, root1: TreeNode | None, root2: TreeNode | None) -> bool:
        self.pattern1=[]
        self.getLeaf(root1)
        print(self.pattern1)
        return self.checkSameLeaf(root2) and len(self.pattern1)==0


    def getLeaf(self,  root: TreeNode):
        if(root is None): return
        if(root.left is None and root.right is None):
            self.pattern1.append(root.val)
            return
        self.getLeaf(root.left)
        self.getLeaf(root.right)
        
        
    def checkSameLeaf(self,  root: TreeNode)->bool:
        if(root is None): return True
        if(root.left is None and root.right is None):
            return len(self.pattern1)>0 and self.pattern1.pop(0)==root.val
        return self.checkSameLeaf(root.left) and self.checkSameLeaf(root.right)
