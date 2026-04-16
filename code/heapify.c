#include <stdio.h>

#define MAX 100

int heap[MAX];
int size;

// Swap function
void swap(int *a, int *b){
    int temp = *a;
    *a = *b;
    *b = temp;
}

// Heapify DOWN (Min Heap)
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

// Build Min Heap from array
void buildHeap(){
    for(int i = size/2; i >= 1; i--){
        heapify(i);
    }
}

// Display heap
void display(){
    for(int i = 1; i <= size; i++){
        printf("%d ", heap[i]);
    }
    printf("\n");
}

// Main function
int main(){
    printf("Enter number of elements: ");
    scanf("%d", &size);

    printf("Enter elements:\n");
    for(int i = 1; i <= size; i++){
        scanf("%d", &heap[i]);
    }

    buildHeap();

    printf("Min Heap after Heapify:\n");
    display();

    return 0;
}