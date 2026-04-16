#include <stdio.h>
#include <stdlib.h>

typedef struct Node
{
    int data;
    struct Node *left, *right;
} Node;

// Create node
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

// Find minimum
Node *findMin(Node *root)
{
    while (root && root->left != NULL)
        root = root->left;
    return root;
}

// Delete node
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
        // No child
        if (root->left == NULL && root->right == NULL)
        {
            free(root);
            return NULL;
        }
        // One child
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
        // Two children
        Node *temp = findMin(root->right);
        root->data = temp->data;
        root->right = deleteNode(root->right, temp->data);
    }
    return root;
}

// Queue structure
typedef struct Queue
{
    Node *data[100];
    int front, rear;
} Queue;

void initQueue(Queue *q)
{
    q->front = q->rear = -1;
}

int isEmpty(Queue *q)
{
    return q->front == -1;
}

void enqueue(Queue *q, Node *node)
{
    if (q->rear == 99)
        return;

    if (q->front == -1)
        q->front = 0;

    q->data[++q->rear] = node;
}

Node *dequeue(Queue *q)
{
    if (isEmpty(q))
        return NULL;

    Node *temp = q->data[q->front];

    if (q->front == q->rear)
        q->front = q->rear = -1;
    else
        q->front++;

    return temp;
}

// Level order traversal
void levelOrder(Node *root)
{
    if (root == NULL)
        return;

    Queue q;
    initQueue(&q);

    enqueue(&q, root);

    while (!isEmpty(&q))
    {
        Node *current = dequeue(&q);
        printf("%d ", current->data);

        if (current->left != NULL)
            enqueue(&q, current->left);
        if (current->right != NULL)
            enqueue(&q, current->right);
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

    printf("Level order : ");
    levelOrder(root);

    return 0;
}

/*
Example Input:
Insert: 50 30 70 20 40 60 80

Output:
Level order: 50 30 70 20 40 60 80
*/