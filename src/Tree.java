import java.awt.Graphics;
import java.util.ArrayDeque;
import java.util.ArrayList;

public class Tree {
    
    Node root;

    public Tree() {
    }

    public void add(int val) {
        if (root == null) {
            root = new Node(val);
            return;
        }

        addHelper(root, val);
    }

    private void addHelper(Node root, int target) {
        if (root == null) {
            return;
        }
        
        if (target <= root.val) {
            if (root.left == null) {
                root.left = new Node(target);
            } else {
                addHelper(root.left, target);
            }
        } else {
            if (root.right == null) {
                root.right = new Node(target);
            } else {
                addHelper(root.right, target);
            }
        }
    }

    public void print() {
        preorderTraversal(root);
    }

    private void preorderTraversal(Node root) {
        if (root == null) {
            return;
        }

        System.out.println(root.val);
        preorderTraversal(root.left);
        preorderTraversal(root.right);
    }

    public int getHeight(Node root, int count) {
        if (root == null) return 0;
        return 1 + Math.max(getHeight(root.left, count), getHeight(root.right, count));
    }

    public int leafNodeCount() {
        return leafNodeHelper(root, 0);
    }

    private int leafNodeHelper(Node root, int count) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            count += 1;
        }

        return count + leafNodeHelper(root.left, count) + leafNodeHelper(root.right, count);
    }

    public ArrayList<Node> dfs() {
        ArrayList<Node> arr = new ArrayList<>();
        dfsHelper(root, arr);
        return arr;
    }

    private void dfsHelper(Node root, ArrayList<Node> arr) {
        if (root == null) {
            return;
        }
        
        arr.add(root);
        if (root.left != null) {
            dfsHelper(root.left, arr);
            arr.add(root);
        }
        if (root.right != null) {
            dfsHelper(root.right, arr);
            arr.add(root);
        }
    }

    public ArrayList<Node> bfsHelper() {
        ArrayDeque<Node> q = new ArrayDeque<>();
        ArrayList<Node> arr = new ArrayList<>();
        Node curr = root;
        arr.add(curr);
        while (curr != null) {
            if (curr.left != null) {
                q.add(curr.left);
            }
            if (curr.right != null) {
                q.add(curr.right);
            }

            if (!q.isEmpty()) {
                curr = q.remove();
                arr.add(curr);
            } else {
                curr = null;
            }
        }
        return arr;
    }

    public ArrayList<Node> binarySearch(int target) {
        ArrayList<Node> arr = new ArrayList<>();
        Node curr = root;

        if (curr == null) {
            return arr;
        }
        
        while (curr != null) {
            arr.add(curr);

            if (curr.val == target) {
                break;
            } else if (curr.val < target) {
                curr = curr.right;
            } else {
                curr = curr.left;
            }
        }

        return arr;
    }

}
