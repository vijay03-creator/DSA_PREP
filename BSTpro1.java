#BST - INSERT INTO BST
class Solution{
    public TreeNode insertintobst(Treenode root,int val){
        if(root==null){
            return newTreenode(val);
        }
        if(val<root.val){
            root.left=insertintobst(root.left,val);
        }
        if(val>root.val){
            root.right=insertintobst(root.right,val);
        }
    }
    return root;
}
