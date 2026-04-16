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

// 🔍 Find Inorder Successor
struct node* findSuccessor(struct node* root, int key)
{
    struct node* succ = NULL;

    while(root != NULL)
    {
        if(key < root->data)
        {
            succ = root;
            root = root->left;
        }
        else if(key > root->data)
        {
            root = root->right;
        }
        else
        {
            if(root->right != NULL)
            {
                struct node* temp = root->right;
                while(temp->left != NULL)
                    temp = temp->left;

                succ = temp;
            }
            break;
        }
    }
    return succ;
}

struct node* findPredecessor(struct node* root, int key)
{
    struct node* pred = NULL;

    while(root != NULL)
    {
        if(key > root->data)
        {
            pred = root;
            root = root->right;
        }
        else if(key < root->data)
        {
            root = root->left;
        }
        else
        {
            if(root->left != NULL)
            {
                struct node* temp = root->left;
                while(temp->right != NULL)
                    temp = temp->right;

                pred = temp;
            }
            break;
        }
    }
    return pred;
}

int main()
{
    struct node* root = NULL;

    root = insert(root, 10);
    insert(root, 20);
    insert(root, 7);
    insert(root, 11);
    insert(root, 21);

    int key = 10;

    struct node* succ = findSuccessor(root, key);
    struct node* pred = findPredecessor(root, key);

    if(succ)
        printf("Successor: %d\n", succ->data);
    else
        printf("No Successor\n");

    if(pred)
        printf("Predecessor: %d\n", pred->data);
    else
        printf("No Predecessor\n");

    return 0;
}