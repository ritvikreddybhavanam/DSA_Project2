import java.util.Scanner;

// Book Class
class Book {
    int bookID;
    String title;
    String author;

    public Book(int bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
    }
}

// AVL Tree Node
class AVLNode {
    Book book;
    AVLNode left, right;
    int height;

    public AVLNode(Book book) {
        this.book = book;
        this.height = 1;
    }
}

// AVL Tree Class
class AVLTree {

    private int height(AVLNode node) {
        return (node == null) ? 0 : node.height;
    }

    private int getBalance(AVLNode node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    private AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    public AVLNode insert(AVLNode node, Book book) {

        if (node == null)
            return new AVLNode(book);

        if (book.bookID < node.book.bookID)
            node.left = insert(node.left, book);
        else if (book.bookID > node.book.bookID)
            node.right = insert(node.right, book);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // Left Left
        if (balance > 1 && book.bookID < node.left.book.bookID)
            return rightRotate(node);

        // Right Right
        if (balance < -1 && book.bookID > node.right.book.bookID)
            return leftRotate(node);

        // Left Right
        if (balance > 1 && book.bookID > node.left.book.bookID) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left
        if (balance < -1 && book.bookID < node.right.book.bookID) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    private AVLNode minValueNode(AVLNode node) {
        AVLNode current = node;

        while (current.left != null)
            current = current.left;

        return current;
    }

    public AVLNode delete(AVLNode root, int bookID) {

        if (root == null)
            return root;

        if (bookID < root.book.bookID)
            root.left = delete(root.left, bookID);

        else if (bookID > root.book.bookID)
            root.right = delete(root.right, bookID);

        else {

            if ((root.left == null) || (root.right == null)) {

                AVLNode temp = null;

                if (root.left != null)
                    temp = root.left;
                else
                    temp = root.right;

                if (temp == null) {
                    root = null;
                } else {
                    root = temp;
                }

            } else {

                AVLNode temp = minValueNode(root.right);

                root.book = temp.book;

                root.right = delete(root.right, temp.book.bookID);
            }
        }

        if (root == null)
            return root;

        root.height = Math.max(height(root.left), height(root.right)) + 1;

        int balance = getBalance(root);

        // Left Left
        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        // Left Right
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // Right Right
        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        // Right Left
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    public Book search(AVLNode root, int bookID) {

        if (root == null)
            return null;

        if (bookID == root.book.bookID)
            return root.book;

        if (bookID < root.book.bookID)
            return search(root.left, bookID);

        return search(root.right, bookID);
    }

    public void inorder(AVLNode root) {
        if (root != null) {
            inorder(root.left);
            displayBook(root.book);
            inorder(root.right);
        }
    }

    public void preorder(AVLNode root) {
        if (root != null) {
            displayBook(root.book);
            preorder(root.left);
            preorder(root.right);
        }
    }

    public void postorder(AVLNode root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            displayBook(root.book);
        }
    }

    private void displayBook(Book book) {
        System.out.println(
                "Book ID: " + book.bookID +
                        ", Title: " + book.title +
                        ", Author: " + book.author);
    }
}

// Main Class
public class CO1 {

    static AVLNode root = null;
    static AVLTree tree = new AVLTree();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LibraryNet AVL Catalog =====");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display Books (Inorder)");
            System.out.println("5. Display Books (Preorder)");
            System.out.println("6. Display Books (Postorder)");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    Book newBook = new Book(id, title, author);
                    root = tree.insert(root, newBook);

                    System.out.println("Book Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Book ID to Delete: ");
                    int deleteID = sc.nextInt();

                    root = tree.delete(root, deleteID);

                    System.out.println("Book Deleted Successfully!");
                    break;

                case 3:
                    System.out.print("Enter Book ID to Search: ");
                    int searchID = sc.nextInt();

                    Book found = tree.search(root, searchID);

                    if (found != null) {
                        System.out.println("\nBook Found:");
                        System.out.println("Book ID : " + found.bookID);
                        System.out.println("Title   : " + found.title);
                        System.out.println("Author  : " + found.author);
                    } else {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("\nBooks in Sorted Order:");
                    tree.inorder(root);
                    break;

                case 5:
                    System.out.println("\nPreorder Traversal:");
                    tree.preorder(root);
                    break;

                case 6:
                    System.out.println("\nPostorder Traversal:");
                    tree.postorder(root);
                    break;

                case 7:
                    System.out.println("Exiting LibraryNet...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}