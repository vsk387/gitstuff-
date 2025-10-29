//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        BinaryTree bt= new BinaryTree();

        bt.root= new Node(5);
        bt.root.left= new Node(6);
        bt.root.right= new Node(7);
        bt.root.left.left= new Node(8);
        bt.root.left.right= new Node(9);
        bt.root.right.left= new Node(10);
        bt.root.right.right= new Node(11);

        bt.dfsWithLevels(bt.root);

        BinarySearchTree bst= new BinarySearchTree();

        bst.insert(5);
        bst.insert(6);
        bst.insert(8);
        bst.insert(1);

        System.out.println(bst.search(8));
        System.out.println(bst.search(2));

    }
}