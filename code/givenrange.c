#include<stdio.h>
#include<stdlib.h>

struct node
{
    int data;
    struct node* left;
    struct node* right;
};

// Create node
struct node* create(int data)
{
    struct node* temp = (struct node*)malloc(sizeof(struct node));
    temp->data = data;
    temp->left = temp->right = NULL;
    return temp;
}

// Insert into BST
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

void printInRange(struct node* root, int low, int high)
{
    if(root == NULL)
        return;

    // If current node is greater than low → check left
    if(root->data > low)
        printInRange(root->left, low, high);

    // If current node is in range → print
    if(root->data >= low && root->data <= high)
        printf("%d ", root->data);

    // If current node is less than high → check right
    if(root->data < high)
        printInRange(root->right, low, high);
}

int main()
{
    struct node* root = NULL;

    root = insert(root, 10);
    insert(root, 20);
    insert(root, 7);
    insert(root, 11);
    insert(root, 21);

    int low = 10, high = 20;

    printf("Values in range [%d, %d]: ", low, high);
    printInRange(root, low, high);

    return 0;
}