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

// Find LCA
struct Node* findLCA(struct Node* root, int n1, int n2) {
    if (root == NULL)
        return NULL;

    if (root->data > n1 && root->data > n2)
        return findLCA(root->left, n1, n2);

    if (root->data < n1 && root->data < n2)
        return findLCA(root->right, n1, n2);

    return root;
}

// Find distance from a node
int findDistance(struct Node* root, int key) {
    int dist = 0;

    while (root != NULL) {
        if (key < root->data) {
            root = root->left;
        } else if (key > root->data) {
            root = root->right;
        } else {
            return dist;
        }
        dist++;
    }
    return -1; // not found
}

// Shortest distance
int shortestDistance(struct Node* root, int n1, int n2) {
    struct Node* lca = findLCA(root, n1, n2);

    if (lca == NULL)
        return -1;

    int d1 = findDistance(lca, n1);
    int d2 = findDistance(lca, n2);

    if (d1 == -1 || d2 == -1)
        return -1;

    return d1 + d2;
}

// Main
int main() {
    struct Node* root = NULL;
    int n, val, n1, n2;

    printf("Enter number of nodes: ");
    scanf("%d", &n);

    printf("Enter %d elements:\n", n);
    for (int i = 0; i < n; i++) {
        scanf("%d", &val);
        root = insert(root, val);
    }

    printf("Enter two nodes: ");
    scanf("%d %d", &n1, &n2);

    int result = shortestDistance(root, n1, n2);

    if (result != -1)
        printf("Shortest distance between %d and %d is: %d\n", n1, n2, result);
    else
        printf("One or both nodes not found in BST\n");

    return 0;
}