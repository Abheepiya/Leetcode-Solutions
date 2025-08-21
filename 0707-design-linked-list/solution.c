#include <stdlib.h>

typedef struct Node {
    int val;
    struct Node * next;
} Node;

typedef struct MyLinkedList {
    Node * head;
    int size;
} MyLinkedList;


MyLinkedList* myLinkedListCreate() {
    MyLinkedList * list = malloc(sizeof(MyLinkedList));
    list->head = NULL;   // dummy node
    list->size = 0;
    return list;
}

int myLinkedListGet(MyLinkedList* obj, int index) {
    if(index<0 || index>=obj->size) return -1;

    // find the first node (first is dummy)
    Node * cur = obj->head;
    for(int i = 0; i < index;i++){
        cur = cur->next;
    }
    return cur->val;
}

void myLinkedListAddAtHead(MyLinkedList* obj, int val) {
    Node * cur = obj->head;
    Node * newNode = malloc(sizeof(Node));
    newNode->val = val;
    newNode->next = cur; 
    // start one/ end one update with original 
    obj->head = newNode;
    obj->size++;
}

void myLinkedListAddAtTail(MyLinkedList* obj, int val) {
    Node * newNode = malloc(sizeof(Node));
    newNode->val = val;
    newNode->next = NULL; 

    if(obj->head == NULL){
        obj->head = newNode;
    } else {
        Node * cur = obj->head;
        while(cur->next!=NULL){
            cur = cur->next;
        }
        cur->next = newNode;
    }
    obj->size++;
}

void myLinkedListAddAtIndex(MyLinkedList* obj, int index, int val) {
  if(index<0 || index>obj->size) return;
  else if (index == 0){
    myLinkedListAddAtHead(obj,val);
  } else if (index == obj->size){
    myLinkedListAddAtTail(obj,val);
  } else {
    Node * newNode = malloc(sizeof(Node));
    newNode->val = val;
    newNode->next = NULL; 

    Node * cur = obj->head;
    for(int i = 0; i< index-1; i++){
        cur = cur->next;
    }
    newNode->next = cur->next;
    cur->next = newNode;
    obj->size++;
  }
}

void myLinkedListDeleteAtIndex(MyLinkedList* obj, int index) {
    if(index < 0 || index >= obj->size) return;

    Node* toDelete;
    if (index == 0){
        toDelete = obj->head;
        obj->head = obj->head->next;
    } else {
        Node * cur = obj->head;
        for(int i = 0; i< index-1; i++){
            cur = cur->next;
        }
        toDelete = cur->next;
        cur->next = cur->next->next;
    }
    free(toDelete);
    obj->size--;
}

void myLinkedListFree(MyLinkedList* obj) {
    Node *cur = obj->head;
    while (cur != NULL) {
        Node *next = cur->next;
        free(cur);
        cur = next;
    }
    free(obj);
}

/**
 * Your MyLinkedList struct will be instantiated and called as such:
 * MyLinkedList* obj = myLinkedListCreate();
 * int param_1 = myLinkedListGet(obj, index);
 
 * myLinkedListAddAtHead(obj, val);
 
 * myLinkedListAddAtTail(obj, val);
 
 * myLinkedListAddAtIndex(obj, index, val);
 
 * myLinkedListDeleteAtIndex(obj, index);
 
 * myLinkedListFree(obj);
*/
