#LCA -COMMAN ANCESTOR
  class solution{
       public TreeNode lca(TreeNode root,int p,int q){
          if(root == null) return null;
          if(p<root.val && q<root.val){
               return lca(root.left,p,q);
          }
          if(p>root.val && q>root.val){
               return lca(root.right,p,q);
          }
       }
       return root; 
  }
