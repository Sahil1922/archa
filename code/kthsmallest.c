#include <stdio.h>
#include <stdlib.h>

// BST Node
struct Node {
    int data;
    struct Node* left;
    struct Node* right;
};

// Create new node
struct Node* createNode(int data) {
    struct Node* newNode = (struct Node*)malloc(sizeof(struct Node));
    newNode->data = data;
    newNode->left = newNode->right = NULL;
    return newNode;
}

// Insert in BST
struct Node* insert(struct Node* root, int data) {
    if (root == NULL)
        return createNode(data);

    if (data < root->data)
        root->left = insert(root->left, data);
    else
        root->right = insert(root->right, data);

    return root;
}

// Find k-th smallest
void kthSmallest(struct Node* root, int k, int* count, int* result) {
    if (root == NULL || *count >= k)
        return;

    // Left
    kthSmallest(root->left, k, count, result);

    // Visit node
    (*count)++;
    if (*count == k) {
        *result = root->data;
        return;
    }

    // Right
    kthSmallest(root->right, k, count, result);
}

// Main
int main() {
    struct Node* root = NULL;

    // Insert nodes
    root = insert(root, 5);
    insert(root, 3);
    insert(root, 7);
    insert(root, 2);
    insert(root, 4);
    insert(root, 6);
    insert(root, 8);

    int k = 3;
    int count = 0;
    int result = -1;

    kthSmallest(root, k, &count, &result);

    if (result != -1)
        printf("%d-th smallest element is: %d\n", k, result);
    else
        printf("Less than %d elements in BST\n", k);

    return 0;
}