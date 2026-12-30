# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def leafSimilar(self, root1: TreeNode | None, root2: TreeNode | None) -> bool:
        pattern1=[]
        self.leaf(root1,pattern1)
        pattern2=[]
        self.leaf(root2,pattern2)
        return (pattern1==pattern2)
    def leaf(self,root:TreeNode,lst:list):
        if(root is None):
            return
        if(root.left is None and root.right is None):
            lst.append(root.val)
        self.leaf(root.left,lst)
        self.leaf(root.right,lst)

        