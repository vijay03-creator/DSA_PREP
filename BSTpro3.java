Class Solution{
    public TreeNode deleteNode(TreeNode root,int key){
         if(root==null) return null;
         if(key<root.val){
             root.left = deleteNode(root.left,key);
         }
         if(key>root.val){
             root.right = delteNode(root.right,key);
          }
          else{
             if(root.left==null){
                return root.right;
             }
             if(root.right==null){
                return root.left;
             }
             TreeNode successor = root.right;
             while(successor.left!=null){
                 successor = successor.left;
             }
             root.val = successor.val;
             root.right = deleteNode(root.right,sucessor.val);
        }
        return root;
   }
    
}
          
