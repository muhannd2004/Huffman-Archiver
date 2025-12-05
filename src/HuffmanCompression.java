import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;


public class HuffmanCompression {
    /**
     * n is the number of bytes to count
     */

    long[] compressedbytes;
    int[] compressedbytessize;
    int n;

    HuffmanCompression(int n){
        this.n = n;
    }
    public Map<ByteBuffer, long[]>  compress(String filePath){

        int bufferSize = 10240;
        int numOfDiffData = 0; // number of leafs in huffman

        int theRemainCount;
        byte[] theRemainByte;

        byte[] probeArray = new byte[n];
        ByteBuffer probeKey = ByteBuffer.wrap(probeArray);
        
        Map<ByteBuffer, long[]> hash = new HashMap<>(10240);
        try (FileInputStream stream = new FileInputStream(filePath);
            FileChannel channel = stream.getChannel();
        ){
            ByteBuffer buffer = ByteBuffer.allocateDirect(bufferSize);

        while (channel.read(buffer) != -1) {
               
            buffer.flip(); 

            while (buffer.remaining() >= n) {
                    
                // Read into the reusable probe array
                buffer.get(probeArray); 

                long[] counter = hash.get(probeKey);

                if (counter != null) {
                
                    counter[0]++;
                } else {
                    numOfDiffData++;
                    byte[] permanentData = Arrays.copyOf(probeArray, n);
                    ByteBuffer permanentKey = ByteBuffer.wrap(permanentData);
                    hash.put(permanentKey, new long[]{1L});
                }
            }

            buffer.compact();
            }
            buffer.flip();
            if (buffer.hasRemaining()) {
                System.out.println(buffer.remaining());
                theRemainCount = buffer.remaining();
                theRemainByte = new byte[buffer.remaining()];
                buffer.get(theRemainByte);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

   

        int totalNodes =(numOfDiffData << 1) - 1;
        
        HuffmanTree huffmanTree = new HuffmanTree(totalNodes, numOfDiffData * n);
        HuffmanMinHeap huffmanMinHeap = new HuffmanMinHeap(huffmanTree, totalNodes);

        int rootIdx = buildTree(hash, huffmanTree, huffmanMinHeap);


        // initilize values that map
        compressedbytes = new long[numOfDiffData];
        compressedbytessize = new int[numOfDiffData];
        /////////////////////////////////////////////////////////////////////////
        //map to compressed

        Map<ByteBuffer, Integer> maptoCompress = new HashMap<>();
        mapOrgToComp(huffmanTree, rootIdx, 0, 0, maptoCompress);

    //   for (ByteBuffer key : maptoCompress.keySet()) {

    //         // Convert ByteBuffer (the key) → String (ASCII)
    //         ByteBuffer copy = key.asReadOnlyBuffer();
    //         StringBuilder sb = new StringBuilder();
    //         while (copy.hasRemaining()) {
    //             sb.append((char) (copy.get() & 0xFF));
    //         }

    //         int index = maptoCompress.get(key);
    //         int size  = compressedbytessize[index];

    //         // Print both next to each other
    //         System.out.println(sb + "  =>  " + size);
    //     }

        return hash;

    }

    public int buildTree(Map<ByteBuffer, long[]> hash, HuffmanTree huffmanTree, HuffmanMinHeap huffmanMinHeap){

        for (ByteBuffer byteBuf : hash.keySet()) {
            ByteBuffer view = byteBuf.duplicate();

            int idx = huffmanTree.addLeafNode(hash.get(view)[0], view);
            huffmanMinHeap.insert(idx);
        }

        while (huffmanMinHeap.size != 1) {
            int leftChildIdx  = huffmanMinHeap.pop();
            int rightChildIdx = huffmanMinHeap.pop();
            Long leftChildfreq = huffmanTree.freq[leftChildIdx];
            Long rightChildfreq = huffmanTree.freq[rightChildIdx];

            int idx = huffmanTree.addInternalNode(leftChildfreq+rightChildfreq, leftChildIdx, rightChildIdx);
            huffmanMinHeap.insert(idx);
        }

        int rootIdx = huffmanMinHeap.pop();

        return rootIdx;

    }

    public void mapOrgToComp(HuffmanTree huffmanTree, int idx, long byteDepth, int depth, Map<ByteBuffer, Integer> maptoCompress){
        if (huffmanTree.isLeaf.get(idx)){
            // get the offset of the current in byte[] and make it the index of the compressedbytes and compressedBytesize
            // map the byte to the index
            int offset = huffmanTree.left[idx];
            int value = offset / n ;
            compressedbytes[value] = byteDepth;
            compressedbytessize[value] = depth;

            ByteBuffer key = ByteBuffer.wrap(huffmanTree.leafDataBuffer, offset, n);
            maptoCompress.put(key, value);
            return;
        }

        int idxLeft = huffmanTree.left[idx];
        int idxRigh = huffmanTree.right[idx];

        mapOrgToComp(huffmanTree, idxLeft, byteDepth << 1, depth+1, maptoCompress);

        mapOrgToComp(huffmanTree, idxRigh, (byteDepth<< 1)| 1 , depth+1, maptoCompress);

        return;
    }

    public void writeCompressedFile(Map<ByteBuffer, Integer> maptoCompress, String outFile){
        
        // try (FileInputStream finput = new FileInputStream(outFile0)){
            
        // } catch (Exception e) {
        //     // TODO: handle exception
        // }
    }
  

}
