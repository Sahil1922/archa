#include<stdio.h>
#include<stdlib.h>

#define MAX 100

struct node{
    int data;
    struct node* left;
    struct node* right;
};

struct node* queue[MAX];
int front = -1;
int rear = -1;

struct node* create(int data)
{
    struct node* temp = (struct node*) malloc(sizeof(struct node));
    temp->data = data;
    temp->left = NULL;
    temp->right = NULL;
    return temp;
}

int isempty()
{
   if(front == -1)
       return 1;
   else
       return 0;
}

void enqueue(struct node* x)
{
    if(front == -1 && rear == -1)
    {
        front = rear = 0;
    }
    else
    {
        rear++;
    }
    queue[rear] = x;
}

struct node* dequeue()
{
    if(isempty())
    {
        printf("Underflow\n");
        return NULL;
    }

    struct node* temp = queue[front];

    if(front == rear)
    {
        front = rear = -1;
    }
    else
    {
        front++;
    }

    return temp;
}

void levelorder(struct node* root)
{
    if(root == NULL)
        return;

    enqueue(root);

    while(front != -1)
    {
        struct node* temp = dequeue();

        printf("%d ", temp->data);

        if(temp->left != NULL)
            enqueue(temp->left);

        if(temp->right != NULL)
            enqueue(temp->right);
    }
}

int main()
{
    struct node* root = create(11);
    root->left = create(22);
    root->right = create(33);
    root->left->left = create(44);
    root->left->right = create(55);

    levelorder(root);

    return 0;
}