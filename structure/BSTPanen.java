package structure;

import model.Panen;

public class BSTPanen {
    private class Node {
        Panen data;
        Node left, right;

        public Node(Panen data) {
            this.data = data;
        }
    }

    private Node root;

    public void insert(Panen data) {
        root = insertRec(root, data);
    }

    public boolean isEmpty() {
        return root == null;
    }

    private Node insertRec(Node node, Panen data) {
        if (node == null) return new Node(data);
        if (data.getHarga() < node.data.getHarga()) {
            node.left = insertRec(node.left, data);
        } 
        else {
            node.right = insertRec(node.right, data);
        }
        return node;
    }

    public void inOrder() {
        System.out.println("=== Daftar Gudang ===");
        if (isEmpty()) {
            System.out.println("(Kosong)");
            return;
        }
        inOrderRec(root);
    }

    private void inOrderRec(Node node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.println("-" + node.data);
            inOrderRec(node.right);
        }
    }

    public void clear() {
        root = null;
    }

    public void remove(Panen target) {
        root = removeRec(root, target);
    }

    private Node removeRec(Node node, Panen target) {
        if (node == null) return null;

        if (target.getHarga() < node.data.getHarga()) {
            node.left = removeRec(node.left, target);
        } else if (target.getHarga() > node.data.getHarga()) {
            node.right = removeRec(node.right, target);
        } else {
            // harga sama, bandingkan lebih detail
            if (node.data.equals(target)) {
                // Kasus 1: node tidak punya anak
                if (node.left == null && node.right == null) return null;
                // Kasus 2: satu anak
                if (node.left == null) return node.right;
                if (node.right == null) return node.left;
                // Kasus 3: dua anak
                Node minRight = findMin(node.right);
                node.data = minRight.data;
                node.right = removeRec(node.right, minRight.data);
            } else {
                node.right = removeRec(node.right, target); // cari di kanan
            }
        }
        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

}
