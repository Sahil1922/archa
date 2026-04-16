#include<stdio.h>
#include<stdlib.h>
#include<math.h>

// using recursion and linked list
struct node{
    struct node* left;
    struct node* right;
    int data;
};

struct node* create(int data)
{
    struct node* temp = (struct node*) malloc(sizeof(struct node));
    temp->data =data;
    temp->left = NULL;
    temp->right = NULL;
    return temp;

}

struct node* insert(struct node* root, int data)
{
    if(root==NULL)
    {
        root = create(data);
    }

    if(root->data > data)
    { 
        root->left = insert(root->left, data);
    }
    if(root->data < data)
    {
        root->right = insert(root->right, data);
    }
    return root;
}

// traversal

void inorder(struct node* root)
{
    if(root==NULL)
    {
        return;
    }

    if(root->left!=NULL)
    {
        inorder(root->left);
    }
    printf("%d->", root->data);

    if(root->right!=NULL)
    {
        inorder(root->right);
    }
}

void postorder(struct node* root)
{
    if(root->left!=NULL)
    {
        postorder(root->left);
    }
    if(root->right!=NULL)
    {
        postorder(root->right);
    }
    printf("%d->", root->data);
}

void preorder(struct node* root)
{
    printf("%d->", root->data);
    if(root->left!=NULL)
    {
        preorder(root->left);
    }
    if(root->right!=NULL)
    {
        preorder(root->right);
    }
}

int main()
{
    struct node* root = NULL;
    int arr[5] = {10,20,7,11,21};
    for(int i=0;i<5;i++)
    {
        root = insert(root, arr[i]);
    }

    inorder(root);
    printf("\n");
    preorder(root);
    printf("\n");
    postorder(root);

}