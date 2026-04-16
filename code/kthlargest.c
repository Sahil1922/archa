#include <stdio.h>
#include <stdlib.h>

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

// Insert into BST
struct Node* insert(struct Node* root, int data) {
    if (root == NULL)
        return createNode(data);

    if (data < root->data)
        root->left = insert(root->left, data);
    else
        root->right = insert(root->right, data);

    return root;
}

// Utility function for kth largest
int kthLargestUtil(struct Node* root, int k, int* count) {
    if (root == NULL)
        return -1;

    // Right subtree
    int right = kthLargestUtil(root->right, k, count);

    if (*count >= k)
        return right;

    // Visit node
    (*count)++;
    if (*count == k)
        return root->data;

    // Left subtree
    return kthLargestUtil(root->left, k, count);
}

// Wrapper
int kthLargest(struct Node* root, int k) {
    int count = 0;
    return kthLargestUtil(root, k, &count);
}

// Main
int main() {
    struct Node* root = NULL;
    int n, val, k;

    printf("Enter number of nodes: ");
    scanf("%d", &n);

    printf("Enter %d elements:\n", n);
    for (int i = 0; i < n; i++) {
        scanf("%d", &val);
        root = insert(root, val);
    }

    printf("Enter value of k: ");
    scanf("%d", &k);

    int result = kthLargest(root, k);

    if (result != -1)
        printf("%d-th largest element is: %d\n", k, result);
    else
        printf("Invalid k (less nodes in BST)\n");

    return 0;
}