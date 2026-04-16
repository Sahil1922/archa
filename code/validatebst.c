#include <stdio.h>
#include <stdlib.h>
#include <limits.h>

// Node structure
struct Node {
    int data;
    struct Node* left;
    struct Node* right;
};

// Create node
struct Node* createNode(int data) {
    struct Node* newNode = (struct Node*)malloc(sizeof(struct Node));
    newNode->data = data;
    newNode->left = newNode->right = NULL;
    return newNode;
}

// Validate BST
int isBST(struct Node* root, int min, int max) {
    if (root == NULL)
        return 1;

    // Check current node
    if (root->data <= min || root->data >= max)
        return 0;

    // Check left and right subtree
    return isBST(root->left, min, root->data) &&
           isBST(root->right, root->data, max);
}

// Main
int main() {
    struct Node* root = createNode(5);
    root->left = createNode(6);
    root->right = createNode(7);
    root->left->left = createNode(2);
    root->left->right = createNode(4);

    if (isBST(root, INT_MIN, INT_MAX))
        printf("Valid BST\n");
    else
        printf("Not a BST\n");

    return 0;
}