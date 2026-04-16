#include<stdio.h>
#include<stdlib.h>
#include<stdbool.h>   // for bool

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

bool isSame(struct node* root1, struct node* root2)
{
    if(root1 == NULL && root2 == NULL)
        return true;

    if(root1 == NULL || root2 == NULL)
        return false;

    return (root1->data == root2->data &&
            isSame(root1->left, root2->left) &&
            isSame(root1->right, root2->right));
}

int main()
{
    struct node* root1 = NULL;
    struct node* root2 = NULL;

    root1 = insert(root1, 10);
    insert(root1, 20);
    insert(root1, 7);

    root2 = insert(root2, 10);
    insert(root2, 20);
    insert(root2, 7);

    if(isSame(root1, root2))
        printf("BSTs are SAME\n");
    else
        printf("BSTs are NOT SAME\n");

    return 0;
}