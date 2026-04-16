#include <stdio.h>
#include <stdlib.h>

struct Node {
    int data;
    struct Node* left;
    struct Node* right;
};

struct Node* createNode(int data) {
    struct Node* newNode = (struct Node*)malloc(sizeof(struct Node));
    newNode->data = data;
    newNode->left = newNode->right = NULL;
    return newNode;
}

struct Node* insert(struct Node* root, int data) {
    if (root == NULL)
        return createNode(data);

    if (data < root->data)
        root->left = insert(root->left, data);
    else
        root->right = insert(root->right, data);

    return root;
}

// Print keys in range
void printInRange(struct Node* root, int L, int R) {
    if (root == NULL)
        return;

    // Left subtree (only if needed)
    if (root->data > L)
        printInRange(root->left, L, R);

    // Print if in range
    if (root->data >= L && root->data <= R)
        printf("%d ", root->data);

    // Right subtree (only if needed)
    if (root->data < R)
        printInRange(root->right, L, R);
}

// Main
int main() {
    struct Node* root = NULL;

    // Build BST
    root = insert(root, 10);
    insert(root, 5);
    insert(root, 15);
    insert(root, 3);
    insert(root, 7);
    insert(root, 12);
    insert(root, 18);

    int L = 7, R = 15;

    printf("Keys in range [%d, %d]: ", L, R);
    printInRange(root, L, R);

    return 0;
}