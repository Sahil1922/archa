#include<stdio.h>
#include<stdlib.h>
#include<limits.h>

struct node
{
    int data;
    struct node* left;
    struct node* right;
};

struct node* create(int data)
{
    struct node* temp = (struct node*)malloc(sizeof(struct node));
    temp->data = data;
    temp->left = temp->right = NULL;
    return temp;
}

// Function to find max path sum
int maxPathSumUtil(struct node* root, int* maxSum)
{
    if(root == NULL)
        return 0;

    int left = maxPathSumUtil(root->left, maxSum);
    int right = maxPathSumUtil(root->right, maxSum);

    // Ignore negative values
    if(left < 0) left = 0;
    if(right < 0) right = 0;

    int currentSum = left + right + root->data;

    // Update global max
    if(currentSum > *maxSum)
        *maxSum = currentSum;

    // Return max path including this node
    return root->data + (left > right ? left : right);
}

int maxPathSum(struct node* root)
{
    int maxSum = INT_MIN;
    maxPathSumUtil(root, &maxSum);
    return maxSum;
}

int main()
{
    struct node* root = create(10);
    root->left = create(2);
    root->right = create(10);
    root->left->left = create(20);
    root->left->right = create(1);
    root->right->right = create(-25);
    root->right->right->left = create(3);
    root->right->right->right = create(4);

    printf("Maximum Path Sum: %d", maxPathSum(root));

    return 0;
}