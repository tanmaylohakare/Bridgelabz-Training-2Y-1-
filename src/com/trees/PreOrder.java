package com.trees;

import java.util.ArrayDeque;
import java.util.Queue;

public class PreOrder {

    public static void perOrder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        perOrder(root.left);
        perOrder(root.right);
    }
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static void inOrder(Node root)
    {
        if(root== null)
        {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }
    public static void postOrder(Node root)
    {
        if(root == null)
        {
            return;
        }

        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.data);
    }
    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static void levelOrder(Node root) {

        if (root == null) {
            return;
        }

        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {

            Node current = queue.poll();
            System.out.print(current.data + " ");

            if (current.left != null) {
                queue.offer(current.left);
            }

            if (current.right != null) {
                queue.offer(current.right);
            }
        }
    }



    public static void main(String args[]) {
        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.right = new Node(4);
        root.left.left = new Node(5);

        root.right.right = new Node(6);
        root.right.left = new Node(7);

        System.out.println("PreOrder Traversal :- ");
        perOrder(root);

        System.out.println("\nInOrder Traversal :- ");
        inOrder(root);
    }

}

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

}