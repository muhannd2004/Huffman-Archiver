import java.io.FileInputStream;
import java.io.FileOutputStream;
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
    int theRemainCount = 0;
    byte[] theRemainByte = null;



    HuffmanCompression(int n){
        this.n = n;
    }
    public void  compress(String filePath, String outFile){

        int bufferSize = 10240 *5;
        int numOfDiffData = 0; // number of leafs in huffman

        byte[] probeArray = new byte[n];
        ByteBuffer probeKey = ByteBuffer.wrap(probeArray);


     


        Map<ByteBuffer, int[]> hash = new HashMap<>(10240 * 10);
        try (FileInputStream stream = new FileInputStream(filePath);
            FileChannel channel = stream.getChannel();
        ){
            ByteBuffer buffer = ByteBuffer.allocateDirect(bufferSize);

        while (channel.read(buffer) != -1) {
               
            buffer.flip(); 

            while (buffer.remaining() >= n) {
                    
                // Read into the reusable probe array
                buffer.get(probeArray); 

                int[] counter = hash.get(probeKey);

                if (counter != null) {
                
                    counter[0]++;
                } else {
                    numOfDiffData++;
                    byte[] permanentData = Arrays.copyOf(probeArray, n);
                    ByteBuffer permanentKey = ByteBuffer.wrap(permanentData);
                    hash.put(permanentKey, new int[]{1});
                }
            }

            buffer.compact();
            }
            buffer.flip();
            if (buffer.hasRemaining()) {
                this.theRemainCount = buffer.remaining();
                this.theRemainByte = new byte[buffer.remaining()];
                buffer.get(this.theRemainByte);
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

        Map<ByteBuffer, Integer> maptoCompress = new HashMap<>(10240 * 10);
        mapOrgToComp(huffmanTree, rootIdx, 0, 0, maptoCompress);



        writeCompressedFile(filePath,maptoCompress, outFile, huffmanTree, rootIdx);

    }

    public int buildTree(Map<ByteBuffer, int[]> hash, HuffmanTree huffmanTree, HuffmanMinHeap huffmanMinHeap){

        for (ByteBuffer byteBuf : hash.keySet()) {
            ByteBuffer view = byteBuf.duplicate();
            int value = hash.get(view)[0];
            int idx = huffmanTree.addLeafNode(value, view);
            huffmanMinHeap.insert(idx);
        }

        while (huffmanMinHeap.size != 1) {
            int leftChildIdx  = huffmanMinHeap.pop();
            int rightChildIdx = huffmanMinHeap.pop();
            int leftChildfreq = huffmanTree.freq[leftChildIdx];
            int rightChildfreq = huffmanTree.freq[rightChildIdx];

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

    
    public void writeCompressedFile(String inputFile, Map<ByteBuffer, Integer> maptoCompress, String outFile, HuffmanTree huffmanTree, int rootIdx){
        
        try (FileInputStream finput = new FileInputStream(inputFile);
                FileChannel inChannel = finput.getChannel();
                FileOutputStream foutput = new FileOutputStream(outFile);
                FileChannel outChannel = foutput.getChannel()) {
            
            long fileSize = inChannel.size();
            long totalPatterns = (fileSize - theRemainCount) / n;
            ByteBuffer header = ByteBuffer.allocate(24 + theRemainCount);
            header.putInt(n); 
            header.putLong(totalPatterns);
            header.putInt(theRemainCount); 
            header.putLong((long)compressedbytes.length); // We need to know how many entries are in the table alos th size of huffman left and  write
            if(theRemainByte != null) {
                header.put(theRemainByte);
            }
            header.flip();
            outChannel.write(header);


            // table write

            int numLeaves = compressedbytes.length;

            ByteBuffer treeBuffer = ByteBuffer.allocate(numLeaves * 4);
            for (int i = 0; i < numLeaves; i++) {
                    treeBuffer.putInt(huffmanTree.freq[i]);
            }
            treeBuffer.flip();
            outChannel.write(treeBuffer);

            ByteBuffer dataBuf = ByteBuffer.wrap(huffmanTree.leafDataBuffer, 0, huffmanTree.bufferPtr);
            outChannel.write(dataBuf);

            int BUFFER_SIZE = 8 * 1024 * 1024 *8 *10;
            ByteBuffer inBuffer = ByteBuffer.allocateDirect(BUFFER_SIZE);  
            ByteBuffer outBuffer = ByteBuffer.allocateDirect(BUFFER_SIZE); 
            byte[] probeArray = new byte[n];
            ByteBuffer probeKey = ByteBuffer.wrap(probeArray);
            
            long currentBits = 0;
            int currentBitCount = 0;

           

            while (inChannel.read(inBuffer) != -1 ) {
                inBuffer.flip();
                
                while (inBuffer.remaining() >= n ) {
                    inBuffer.get(probeArray);
                    
                    Integer idx = maptoCompress.get(probeKey);
                    if (idx != null) {
                        long code = compressedbytes[idx];
                        int codeLen = compressedbytessize[idx];
                        
                        currentBits = (currentBits << codeLen) | code;
                        currentBitCount += codeLen;
                        
                        while (currentBitCount >= 8) {
                            currentBitCount -= 8;
                            byte b = (byte) ((currentBits >> currentBitCount) & 0xFF);
                            
                            if (!outBuffer.hasRemaining()) {
                                outBuffer.flip();
                                outChannel.write(outBuffer);
                                outBuffer.clear();
                            }
                            outBuffer.put(b);
                        }
                    }
                }
                
                inBuffer.compact();
            }
            
            // Pad and write remaining bits
          if (currentBitCount > 0) {
            currentBits <<= (8 - currentBitCount);
            
            if (!outBuffer.hasRemaining()) {
                outBuffer.flip();
                outChannel.write(outBuffer);
                outBuffer.clear();
            }

            outBuffer.put((byte) (currentBits & 0xFF));
        }

        // Flush final compressed data
        outBuffer.flip();
        if (outBuffer.hasRemaining()) {
            outChannel.write(outBuffer);
        }

        }catch (IOException e) {
            e.printStackTrace();
        }
    
    }
}
  

