#include <stdio.h>
#include <stdlib.h>

#define MAX 100

typedef struct Heap
{
    int arr[MAX];
    int size;
} Heap;

// Init
void initHeap(Heap *h)
{
    h->size = 0;
}

// Position helpers
int parent(int i) { return (i - 1) / 2; }
int leftChild(int i) { return 2 * i + 1; }
int rightChild(int i) { return 2 * i + 2; }

// Swap
void swap(int *a, int *b)
{
    int t = *a;
    *a = *b;
    *b = t;
}

// Heapify up (max heap)
void heapifyUp(Heap *h, int i)
{
    while (i > 0 && h->arr[parent(i)] < h->arr[i])
    {
        swap(&h->arr[parent(i)], &h->arr[i]);
        i = parent(i);
    }
}

// Heapify down (max heap)
void heapifyDown(Heap *h, int i)
{
    int largest = i;
    int l = leftChild(i);
    int r = rightChild(i);

    if (l < h->size && h->arr[l] > h->arr[largest])
        largest = l;

    if (r < h->size && h->arr[r] > h->arr[largest])
        largest = r;

    if (largest != i)
    {
        swap(&h->arr[i], &h->arr[largest]);
        heapifyDown(h, largest);
    }
}

// Insert
void insert(Heap *h, int data)
{
    if (h->size == MAX)
        return;

    h->arr[h->size] = data;
    heapifyUp(h, h->size);
    h->size++;
}

// Delete max (root)
int deleteMax(Heap *h)
{
    if (h->size == 0)
        return -1;

    int max = h->arr[0];
    h->arr[0] = h->arr[h->size - 1];
    h->size--;

    heapifyDown(h, 0);

    return max;
}

// Level order
void levelOrder(Heap *h)
{
    for (int i = 0; i < h->size; i++)
        printf("%d ", h->arr[i]);
}

// Preorder
void preorder(Heap *h, int i)
{
    if (i >= h->size)
        return;

    printf("%d ", h->arr[i]);
    preorder(h, leftChild(i));
    preorder(h, rightChild(i));
}

// Inorder
void inorder(Heap *h, int i)
{
    if (i >= h->size)
        return;

    inorder(h, leftChild(i));
    printf("%d ", h->arr[i]);
    inorder(h, rightChild(i));
}

// Postorder
void postorder(Heap *h, int i)
{
    if (i >= h->size)
        return;

    postorder(h, leftChild(i));
    postorder(h, rightChild(i));
    printf("%d ", h->arr[i]);
}

// Main
int main()
{
    Heap h;
    initHeap(&h);

    insert(&h, 50);
    insert(&h, 30);
    insert(&h, 70);
    insert(&h, 20);
    insert(&h, 40);
    insert(&h, 60);
    insert(&h, 80);

    printf("Level order: ");
    levelOrder(&h);

    printf("\nPreorder: ");
    preorder(&h, 0);

    printf("\nInorder: ");
    inorder(&h, 0);

    printf("\nPostorder: ");
    postorder(&h, 0);

    deleteMax(&h);

    printf("\nAfter deleteMax (Level order): ");
    levelOrder(&h);

    return 0;
}

/*
Example Input:
Insert: 50 30 70 20 40 60 80

Output:
Level order: 80 40 70 20 30 50 60
Preorder: 80 40 20 30 70 50 60
Inorder: 20 40 30 80 50 70 60
Postorder: 20 30 40 50 60 70 80
After deleteMax (Level order): 70 40 60 20 30 50
*/