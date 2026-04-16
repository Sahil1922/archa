#include <stdio.h>

#define MAX 100

int heap[MAX];
int size = 0;

// Swap function
void swap(int *a, int *b){
    int temp = *a;
    *a = *b;
    *b = temp;
}

// Insert (needed to build heap)
void insert(int val){
    if(size == MAX-1){
        printf("Heap Overflow\n");
        return;
    }

    size++;
    heap[size] = val;

    int i = size;

    // Heapify UP
    while(i > 1 && heap[i] < heap[i/2]){
        swap(&heap[i], &heap[i/2]);
        i = i/2;
    }
}

// Heapify DOWN
void heapify(int i){
    int smallest = i;
    int left = 2*i;
    int right = 2*i + 1;

    if(left <= size && heap[left] < heap[smallest])
        smallest = left;

    if(right <= size && heap[right] < heap[smallest])
        smallest = right;

    if(smallest != i){
        swap(&heap[i], &heap[smallest]);
        heapify(smallest);
    }
}

// Delete Min (root)
int deleteMin(){
    if(size == 0){
        printf("Heap Underflow\n");
        return -1;
    }

    int min = heap[1];          // store root
    heap[1] = heap[size];       // replace with last element
    size--;

    heapify(1);                 // fix heap

    return min;
}

// Display heap
void display(){
    if(size == 0){
        printf("Heap is empty\n");
        return;
    }

    printf("Heap: ");
    for(int i = 1; i <= size; i++){
        printf("%d ", heap[i]);
    }
    printf("\n");
}

// Main
int main(){
    int n, val;

    printf("Enter number of elements: ");
    scanf("%d", &n);

    printf("Enter elements:\n");
    for(int i = 0; i < n; i++){
        scanf("%d", &val);
        insert(val);
    }

    display();

    printf("Deleted Min Element: %d\n", deleteMin());

    display();

    return 0;
}