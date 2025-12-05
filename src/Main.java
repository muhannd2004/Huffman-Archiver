import java.nio.ByteBuffer;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        HuffmanCompression huffmanCompression = new HuffmanCompression(1);

        // Map<ByteBuffer, long[]> hash = huffmanCompression.compress("/home/muhannd/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver/example.txt");
        long start = System.currentTimeMillis();

        Map<ByteBuffer, long[]> hash =
            huffmanCompression.compress("/home/muhannd/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/needed/gbbct10_old.seq");

        long end = System.currentTimeMillis();

        System.out.println("Time taken: " + (end - start)/1000 + " s");
        // for (ByteBuffer me : hash.keySet()) {
        //     System.out.println(me + " " + hash.get(me)[0]);
        // }
    }
}




        // Long[] longman = {4L, 15L, 7L, 2L, 11L};
        // byte[][] arr = {
        //     {12, -55, 87, 33, -12, 44, -91, 5},
        //     {-7, 99, 0, -120, 45, 67, -3, 88},
        //     {23, -11, -32, 78, 90, -45, 12, -9},
        //     {56, 34, -90, -12, 11, 3, 77, -100},
        //     {-22, 17, 55, -33, 9, 101, -8, 4}
        // };

        // HuffmanTree huffmanTree = new HuffmanTree(9, 8 * 5);
        // HuffmanMinHeap minHeap = new HuffmanMinHeap(huffmanTree, 9);

        // for (int i = 0; i < arr.length; i++) {
        //     int idx = huffmanTree.addLeafNode(longman[i], arr[i]);
        //     minHeap.insert(idx);
        // }   

        // while (minHeap.size != 1) {
        //     int leftChildIdx  = minHeap.pop();
        //     int rightChildIdx = minHeap.pop();
        //     Long leftChildfreq = huffmanTree.freq[leftChildIdx];
        //     Long rightChildfreq = huffmanTree.freq[rightChildIdx];

        //     int idx = huffmanTree.addInternalNode(leftChildfreq+rightChildfreq, leftChildIdx, rightChildIdx);
        //     minHeap.insert(idx);
        // }

        // for(int i=0; i < 9; i++){
        //     System.out.print(huffmanTree.freq[i] + "====>");
        // }
        // int idxl = huffmanTree.left[minHeap.heap[0]];
        // int idxr = huffmanTree.right[minHeap.heap[0]];
        // System.out.println();
        // long frqMe = huffmanTree.freq[minHeap.heap[0]];
        // long frqMel = huffmanTree.freq[idxl];
        // long frqMer = huffmanTree.freq[idxr];
        //  System.out.print(frqMe + "===" + frqMel + "====" +frqMer + "======"+ huffmanTree.isLeaf.get(idxr));