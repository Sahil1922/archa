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

// Insert into Max Heap
void insert(int val){
    if(size == MAX - 1){
        printf("Heap Overflow\n");
        return;
    }

    size++;
    heap[size] = val;

    int i = size;

    // Heapify UP
    while(i > 1 && heap[i] > heap[i/2]){
        swap(&heap[i], &heap[i/2]);
        i = i / 2;
    }
}

// Heapify DOWN
void heapify(int i){
    int largest = i;
    int left = 2 * i;
    int right = 2 * i + 1;

    if(left <= size && heap[left] > heap[largest])
        largest = left;

    if(right <= size && heap[right] > heap[largest])
        largest = right;

    if(largest != i){
        swap(&heap[i], &heap[largest]);
        heapify(largest);
    }
}

// Delete maximum element
int deleteMax(){
    if(size == 0){
        printf("Heap Underflow\n");
        return -1;
    }

    int max = heap[1];
    heap[1] = heap[size];
    size--;

    heapify(1);

    return max;
}

// Peek maximum element
int peek(){
    if(size == 0){
        printf("Heap is empty\n");
        return -1;
    }

    return heap[1];
}

// Display heap
void display(){
    if(size == 0){
        printf("Heap is empty\n");
        return;
    }

    printf("Max Heap: ");
    for(int i = 1; i <= size; i++){
        printf("%d ", heap[i]);
    }
    printf("\n");
}

// Main function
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

    printf("Peek (Maximum element): %d\n", peek());

    printf("Deleted Maximum element: %d\n", deleteMax());

    display();

    return 0;
}