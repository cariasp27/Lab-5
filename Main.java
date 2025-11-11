import java.util.ArrayList;

class Main {
  public static void main(String[] args) {

    // Step 1 - Create a BST tree object called lab5Tree
    BST<Integer> lab5Tree = new BST();
    // Step 2 - Insert the following values: 13, 22, 36, 5, 48, 17, 39, 2, 26, 40,
    // 29, 34, 10
    lab5Tree.insert(13);
    lab5Tree.insert(22);
    lab5Tree.insert(36);
    lab5Tree.insert(5);
    lab5Tree.insert(48);
    lab5Tree.insert(17);
    lab5Tree.insert(39);
    lab5Tree.insert(2);
    lab5Tree.insert(26);
    lab5Tree.insert(40);
    lab5Tree.insert(29);
    lab5Tree.insert(34);
    lab5Tree.insert(10);
    // Step 3 - Delete the value 17
    if(lab5Tree.delete(17)){
      System.out.println("The element with value 17 deleted succesfully");
    }
    else{
      System.out.println("Element could not be found");
    }
    // Step 4 - Traverse and output the values using inorder (sorted)
    System.out.println("The BST in order using inorder ");
    lab5Tree.inorder();
    System.out.println("\n");

    // Step 5 - Traverse and output the values using postorder
    System.out.println("The BST traversed using postorder ");
    lab5Tree.postorder();
    System.out.println("\n");
    // Step 6 - Traverse and output the values using preorder
      System.out.println("The BST in traversed using preorder ");
    lab5Tree.preorder();
    System.out.println("\n");
    // Step 7 - Display the result of a search for the value 36
    if(lab5Tree.search(36)){
      System.out.println("36 was successfully found in the BST");
    }
    else{
      System.out.println("Element could not be found");
    }
    // Step 8 - Display the result of a search for the value 37
    if(lab5Tree.search(37)){
      System.out.println("37 was successfully found in the BST");
    }
    else{
      System.out.println("Element could not be found");
    }
    // Step 9 - Using the path() method, display the path from the root to 2
    System.out.println("This is the path from the root to 2: ");
      for(BST.TreeNode<Integer> node: lab5Tree.path(2)){
        System.out.println(node.element);
      }
    // Step 10 - Display the path from the root to 34
    System.out.println("\nThis is the path from the root to 34: ");
      for(BST.TreeNode<Integer> node: lab5Tree.path(34)){
        System.out.println(node.element);
      }
  }
}