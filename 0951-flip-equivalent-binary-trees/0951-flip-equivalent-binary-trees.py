# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    tmp = TreeNode()

    def flipEquiv(self, root1: TreeNode | None, root2: TreeNode | None) -> bool:
        if root1 is None and root2 is None:
            return True
        if root1 is None or root2 is None:
            return False
        if root1.val != root2.val:
            return False
        if (
            root1.left is not None
            and root2.left is not None
            and root1.left.val == root2.left.val
        ) or (root1.left is None and root2.left is None):
            print(f"{root1.left},{root1.right},{root1.val}")
            if (
                root1.right is not None
                and root2.right is not None
                and root1.right.val == root2.right.val
            ) or (root1.right is None and root2.right is None):
                return self.flipEquiv(root1.left, root2.left) and self.flipEquiv(
                    root1.right, root2.right
                )
            return False
        elif (
            root1.left is not None
            and root2.right is not None
            and root1.left.val == root2.right.val
        ) or (root1.left is None and root2.right is None):
            print(f"flipped left{root1.left},{root1.right},{root1.val}")
            if (
                root1.right is not None
                and root2.left is not None
                and root1.right.val == root2.left.val
            ) or (root1.right is None and root2.left is None):
                print(f"flipped right{root1.left},{root1.right},{root1.val}")
            tmp = root2.left
            root2.left = root2.right
            root2.right = tmp
            return self.flipEquiv(root1.left, root2.left) and self.flipEquiv(
                root1.right, root2.right
            )
            return False

        else:
            print(
                f"false{root1.left},{root1.right},{root1} & {root2.left},{root2.right},{root2.val}"
            )
            return False
