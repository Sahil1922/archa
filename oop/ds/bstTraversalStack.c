#include <stdio.h>
#include <stdlib.h>

typedef struct Node
{
    int data;
    struct Node *left, *right;
} Node;

// Create new node
Node *createNode(int data)
{
    Node *newNode = (Node *)malloc(sizeof(Node));
    newNode->data = data;
    newNode->left = newNode->right = NULL;
    return newNode;
}

// Insert into BST
Node *insert(Node *root, int data)
{
    if (root == NULL)
        return createNode(data);

    if (data < root->data)
        root->left = insert(root->left, data);
    else if (data > root->data)
        root->right = insert(root->right, data);

    return root;
}

// Find minimum node (used in deletion)
Node *findMin(Node *root)
{
    while (root && root->left != NULL)
        root = root->left;
    return root;
}

// Delete node from BST
Node *deleteNode(Node *root, int key)
{
    if (root == NULL)
        return NULL;

    if (key < root->data)
        root->left = deleteNode(root->left, key);
    else if (key > root->data)
        root->right = deleteNode(root->right, key);
    else
    {
        // Case 1: No child
        if (root->left == NULL && root->right == NULL)
        {
            free(root);
            return NULL;
        }
        // Case 2: One child
        else if (root->left == NULL)
        {
            Node *temp = root->right;
            free(root);
            return temp;
        }
        else if (root->right == NULL)
        {
            Node *temp = root->left;
            free(root);
            return temp;
        }
        // Case 3: Two children
        Node *temp = findMin(root->right);
        root->data = temp->data;
        root->right = deleteNode(root->right, temp->data);
    }
    return root;
}

// Stack structure for traversal
typedef struct Stack
{
    Node *data[100];
    int top;
} Stack;

void initStack(Stack *s)
{
    s->top = -1;
}

int isEmpty(Stack *s)
{
    return s->top == -1;
}

void push(Stack *s, Node *node)
{
    s->data[++s->top] = node;
}

Node *pop(Stack *s)
{
    return s->data[s->top--];
}

// Preorder traversal using stack
void preorderIterative(Node *root)
{
    if (root == NULL)
        return;

    Stack s;
    initStack(&s);
    push(&s, root);

    while (!isEmpty(&s))
    {
        Node *current = pop(&s);
        printf("%d ", current->data);

        if (current->right != NULL)
            push(&s, current->right);
        if (current->left != NULL)
            push(&s, current->left);
    }
}

// Postorder traversal using two stacks
void postorderIterative(Node *root)
{
    if (root == NULL)
        return;

    Stack s1, s2;
    initStack(&s1);
    initStack(&s2);

    push(&s1, root);

    while (!isEmpty(&s1))
    {
        Node *current = pop(&s1);
        push(&s2, current);

        if (current->left != NULL)
            push(&s1, current->left);
        if (current->right != NULL)
            push(&s1, current->right);
    }

    while (!isEmpty(&s2))
    {
        Node *current = pop(&s2);
        printf("%d ", current->data);
    }
}

// Inorder traversal using stack
void inorderIterative(Node *root)
{
    Stack s;
    initStack(&s);
    Node *current = root;

    while (current != NULL || !isEmpty(&s))
    {
        while (current != NULL)
        {
            push(&s, current);
            current = current->left;
        }

        current = pop(&s);
        printf("%d ", current->data);
        current = current->right;
    }
}

// Main
int main()
{
    Node *root = NULL;

    root = insert(root, 50);
    insert(root, 30);
    insert(root, 70);
    insert(root, 20);
    insert(root, 40);
    insert(root, 60);
    insert(root, 80);

    printf("Inorder:  ");
    inorderIterative(root);

    return 0;
}

/*
Example Input:
Insert: 50 30 70 20 40 60 80

Output:
Inorder : 20 30 40 50 60 70 80
Preorder: 50 30 20 40 70 60 80
Postorder: 20 40 30 60 80 70 50

*/