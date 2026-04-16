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

// Insert into Min Heap
void insert(int val){
    if(size == MAX-1){
        printf("Heap Overflow\n");
        return;
    }

    size++;
    heap[size] = val;

    int i = size;

    // Heapify Up
    while(i > 1 && heap[i] < heap[i/2]){
        swap(&heap[i], &heap[i/2]);
        i = i/2;
    }
}

// Display Heap
void display(){
    if(size == 0){
        printf("Heap is empty\n");
        return;
    }

    printf("Min Heap: ");
    for(int i = 1; i <= size; i++){
        printf("%d ", heap[i]);
    }
    printf("\n");
}

// Main Function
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

    return 0;
}