#include<stdio.h>
#include<stdlib.h>
#include<math.h>
struct node
{
 int data;
 struct node* left;
 struct node* right;
};

struct node* create(int data)
{
    struct node* temp = (struct node*) malloc(sizeof(struct node));
    temp->data = data;
    temp->left = NULL;
    temp->right = NULL;
    return temp;
}

struct node* insert(struct node* root, int data)
{
    if(root == NULL)
    {
        root = create(data);
    }
    if(root->data > data)
    {
        root->left = insert(root->left, data);
    }
    if(root->data < data)
    {
        root->right = insert(root->right, data);
    }
return root;          
}

struct node* min(struct node* root)
{
    if(root ==  NULL)
    {
        return NULL;
    }
    else if(root->left == NULL)
    {
        return root;
    }    
    else
    {
        return min(root->left);
    }
    
}

struct node* max(struct node* root)
{
    if(root ==  NULL)
    {
        return NULL;
    }
    else if(root->left == NULL)
    {
        return root;
    }    
    else
    {
        return max(root->right);
    }

}
void inorder(struct node* root)
{
    if(root==NULL)
    return;

    if(root->left!=NULL)
    {
        inorder(root->left);
    }
    printf("%d->", root->data);

    if(root->right!=NULL)
    {
        inorder(root->right);
    }
}

void postorder(struct node* root)
{
    if(root->left != NULL)
    {
        postorder(root->left);
    }
    if(root->right != NULL)
    {
        postorder(root->right);
    }
    printf("%d->", root->data);
}
void preorder(struct node* root)
{
    printf("%d->", root->data);

    if(root->left != NULL)
    {
        preorder(root->left);
    }
    if(root->right != NULL)
    {
        preorder(root->right);
    }
   
}

 
struct node* delete(struct node* root, int data)
{
    struct node* temp;
     if(root == NULL)
     {
        return NULL;
     }

    else if(root->data < data)
     {
        root->right = delete(root->right, data);
     }

    else if(root->data > data)
     {  
        root->left = delete(root->left, data);
     }
    else 
    {
      if(root->left == NULL && root->right == NULL)
      {
        free(root);
        return NULL;
      }
      else if(root->left == NULL || root->right == NULL)
      {
        // replacement of node will here with parent and child
        if(root->left == NULL)
        {
            temp = root->right;
        }
        else
        {
            temp = root->left;
        }
        free(root);
        return temp;
      }
      else
      {
        temp = min(root->right);
        root->data = temp->data;
        root->right = delete(root->right, temp->data);
      }
      
      }
          return root;

    }


int main()

{
    struct node* root = NULL;
    int n;
    printf("Enter size of array: ");
    scanf("%d", &n);
    int arr[n];
    int i;
    printf("Enter array element: ");
    for(i=0;i<n;i++)
    {
        scanf("%d", &arr[i]);
    }
    
    for(i=0;i<n;i++)
    {
        root= insert(root,arr[i]);
       
    }
   printf("Inorder traversal: ");
   inorder(root);
   printf("\n");

   printf("Postorder traversal: ");
   postorder(root);
   printf("\n");

   printf("Preorder traversal: ");
   preorder(root);
   printf("\n");
   
   printf("Enter data to delete: ");
   int del;
   scanf("%d", &del);
   printf("Delete the node: ");
   delete(root, del);
   inorder(root);

return 0;

}