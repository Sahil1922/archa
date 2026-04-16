#include <stdio.h>
#include <stdlib.h>

struct Node {
    int data;
    struct Node *left, *right;
};

struct Node* createNode(int data){
    struct Node* node = (struct Node*)malloc(sizeof(struct Node));
    node->data = data;
    node->left = node->right = NULL;
    return node;
}

struct Node* insert(struct Node* root, int data){
    if(root == NULL) return createNode(data);

    if(data < root->data)
        root->left = insert(root->left, data);
    else
        root->right = insert(root->right, data);

    return root;
}

// Floor
int findFloor(struct Node* root, int key){
    int floor = -1;

    while(root){
        if(root->data == key)
            return root->data;

        if(root->data > key)
            root = root->left;
        else{
            floor = root->data;
            root = root->right;
        }
    }
    return floor;
}

// Ceil
int findCeil(struct Node* root, int key){
    int ceil = -1;

    while(root){
        if(root->data == key)
            return root->data;

        if(root->data < key)
            root = root->right;
        else{
            ceil = root->data;
            root = root->left;
        }
    }
    return ceil;
}