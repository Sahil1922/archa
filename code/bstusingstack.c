#include<stdio.h>
#include<stdlib.h>

struct node{
    int data;
    struct node* left;
    struct node* right;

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

struct node* stack[100];
int top = -1;


void push(struct node* n)
{
    stack[++top] = n;
}

struct node* pop()
{
    return stack[top--];
}

int isempty()
{
    return top ==-1;
}

void inorder(struct node* root)
{
    struct node* curr = root;
    while(curr!=NULL || !isempty())
    {
        while(curr!=NULL)
        {
            push(curr);
            curr = curr->left;
        }

        curr = pop();
        printf("%d->", curr->data);
        curr = curr->right;
    }
}

void preorder(struct node* root)
{
    stack[++top] = root;
    while(top != -1)
    {
          struct node* curr = stack[top--];
          printf("%d->", curr->data);
          if(curr->right)
          {
            stack[++top] = curr->right;
          }
          if(curr->left)
          {
            stack[++top] = curr->left;
          }
    }
}

void postorder(struct node* root)
{
    if(root == NULL)
    return;

    struct node* s1[100];
    struct node* s2[100];
    int top1 = -1;
    int top2 = -1;

    s1[++top1] = root;
    while(top1!=-1)
    {
        struct node* curr = s1[top1--];
        s2[++top2] = curr;

        if(curr->left)
        {
            s1[++top1] = curr->left;
        }

        if(curr->right)
        {
            s1[++top1] = curr->right;
        }
    }
while(top2!=-1)
{
    printf("%d->", s2[top2--]->data);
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
    return 0;
}