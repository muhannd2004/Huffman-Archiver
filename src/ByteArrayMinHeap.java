
public class ByteArrayMinHeap {
   
    HuffmanTree huffmanTree;
    int[] heap;
    int size = 0;
    public ByteArrayMinHeap(HuffmanTree huffmanTree, int capcity) {
        this.heap = new int[capcity];
        this.huffmanTree = huffmanTree;
    }

    public void insert(int idx){
        heap[size] = idx;
        siftUp(size);
        size++;
    }


    public int pop(){
        if (size == 0) return -1;
        int poped = heap[0];
        size--;
        heap[0] =heap[size];
        siftDown(0);

        return poped;
    }

    public void siftUp(int i){
        
        while (i != 0) {
            int parent = (i-1) >>> 1;
            if (huffmanTree.freq[heap[parent]] <= huffmanTree.freq[heap[i]]) break;
            swap(i, parent);
            i = parent;
        }
    }

    public void siftDown(int i){ 
        while (true) {
            int left = (i << 1) + 1;
            if (left >= size) break;

            int right = left + 1;
            int smallest = left;

            if (right < size && huffmanTree.freq[heap[right]] < huffmanTree.freq[heap[left]]) {
                smallest = right;
            }

            if (huffmanTree.freq[heap[i]] <= huffmanTree.freq[heap[smallest]]) break;

            swap(i, smallest);
            i = smallest;
        }
       
    }

    public void swap(int i, int j){
        int tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }
}
