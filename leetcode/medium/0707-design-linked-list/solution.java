class node
{
    int data;
    node add;
    node(int data)
    {
        this.data=data;
    }
}
class MyLinkedList {
    node root;
    int size;
    public MyLinkedList() {
         root=null;
         size=0;
    }
    
    public int get(int index) {
        node t=root;
        if(index>=size||index<0)
            return -1;
        while(index>=1)
        {
            t=t.add;
            index--;
        }
        return t.data;
    }
    
    public void addAtHead(int val) {
        node n=new node(val);
        if(root==null)
        {
            root=n;
            size++;
            return;
        }
        n.add=root;
        root=n;
        size++;
    }
    
    public void addAtTail(int val) {
        node n=new node(val);
       node t=root;
       if(root==null)
       {
           root=n;
           size++;
           return;
       }
       while(t.add!=null)
       {
          t=t.add;
       }
       t.add=n;
       size++;
    }
    
    public void addAtIndex(int index, int val) {
        node n=new node(val);
        if(index<=0)
        {
            addAtHead(val);
            return;
        }
        if(index>size)
            return;
        node t=root;
        while(index>1)
        {
            t=t.add;
            index--;
        }
        n.add=t.add;
        t.add=n;
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index>=size)
        {
              return;
        }
        node t=root;
        if(index==0)
        {
            root=root.add;
            t.add=null;
            size--;
            return;
        }
        
        while(index>1)
        {
            t=t.add;
            index--;
        }
        node y=t.add;
        t.add=y.add;
        y.add=null;
        size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */