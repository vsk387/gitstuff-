import java.sql.SQLOutput;
import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree
{
    Node root;

    void inorder(Node node)
    {
        if(node==null)
        {
            return;
        }
        inorder(node.left);
        System.out.println(node.value);
        inorder(node.right);
    }

    void preorder(Node node)
    {
        if(node==null)
        {
            return;
        }

        System.out.println(node.value);
        preorder(node.left);
        preorder(node.right);
    }

    void postorder(Node node)
    {
        if(node==null)
        {
            return;
        }

        postorder(node.left);
        postorder(node.right);
        System.out.println(node.value);
    }

    void dfs(Node root)
    {
        if(root==null)
        {
            return;
        }

        Queue<Node> q= new LinkedList<>();
        q.add(root);

        while(!q.isEmpty())
        {
            Node node= q.poll();
            System.out.println(node.value);

            if(node.left!=null)
            {
                q.add(node.left);
            }

            if(node.right!=null)
            {
                q.add(node.right);
            }
        }
    }

    void dfsWithLevels(Node root)
    {
        if(root==null)
        {
            return;
        }

        Queue<Node> queue= new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty())
        {
            int size= queue.size();

            for(int i=0; i<size; i++)
            {
                Node node= queue.poll();
                System.out.print(node.value+" ");

                if(node.left!=null)
                {
                    queue.add(node.left);
                }

                if(node.right!=null)
                {
                    queue.add(node.right);
                }
            }
            System.out.println();
        }



    }
}
