#include<stdio.h>
#include<stdlib.h>

struct node
{
    int data;
    struct node* left;
    struct node* right;
};

struct node* create(int data)
{
    struct node* temp = (struct node*)malloc(sizeof(struct node));
    temp->data = data;
    temp->left = temp->right = NULL;
    return temp;
}

struct node* insert(struct node* root, int data)
{
    if(root == NULL)
        return create(data);

    if(data < root->data)
        root->left = insert(root->left, data);
    else
        root->right = insert(root->right, data);

    return root;
}

struct node* search(struct node* root, int key)
{
    if(root == NULL || root->data == key)
        return root;

    if(key < root->data)
        return search(root->left, key);

    return search(root->right, key);
}

int main()
{
    struct node* root = NULL;

    root = insert(root, 10);
    insert(root, 20);
    insert(root, 7);
    insert(root, 11);
    insert(root, 21);

    int key = 11;

    struct node* result = search(root, key);

    if(result != NULL)
        printf("Element found: %d\n", result->data);
    else
        printf("Element not found\n");

    return 0;
}