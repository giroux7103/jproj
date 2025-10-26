package com.mg.utils;

public class BinaryTreeNode {
    private BinaryTreeNode parent;
    private BinaryTreeNode left;
    private BinaryTreeNode right;

    protected BinaryTreeNode() {

    }

    public boolean isExternal() {
        if (left == null && right == null) {
            return true;
        }
        return false;
    }

    public boolean isInternal() {
        return !isExternal();
    }

    public boolean isRoot() {
        return (parent == null);
    }

}
