public class BinarySearchTree {
    Node root;

    void insert(int key)
    {
        root= insert(root, key);
    }

    Node insert(Node root, int value)
    {

        if(root==null)
        {
            Node node= new Node(value);
            root= node;
            return root;
        }

        //otherwise go down tree
        else if(value<root.value)
        {
            root.left= insert(root.left, value);
        }
        else
        {
            root.right= insert(root.right, value);
        }

        // return unchanged node
        return root;
    }

    boolean search(int value)
    {
        return search(root, value);
    }

    boolean search(Node root, int value)
    {
        if(root==null)
        {
            return false;
        }

        if(root.value== value)
        {
            return true;
        }

        if(value<root.value)
        {
            return search(root.left, value);
        }

        else
        {
            return search(root.right, value);
        }
    }

}
