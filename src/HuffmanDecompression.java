import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public class HuffmanDecompression {


    void decompress(String compressedFile, String outputFile) {
        try (FileInputStream finput = new FileInputStream(compressedFile);
             FileChannel inChannel = finput.getChannel();
             FileOutputStream foutput = new FileOutputStream(outputFile);
             FileChannel outChannel = foutput.getChannel()) {
            
            ByteBuffer headHeader = ByteBuffer.allocate(24);
            inChannel.read(headHeader);
            headHeader.flip();
            int n = headHeader.getInt();
            long totalPatterns = headHeader.getLong();
            int theRemainCount = headHeader.getInt();
            long compressedbytesLength = headHeader.getLong();

            ByteBuffer remainHeader = ByteBuffer.allocate(theRemainCount);
            inChannel.read(remainHeader);
            remainHeader.flip();
            byte[] remainingBytes = new byte[theRemainCount];
            remainHeader.get(remainingBytes,0, theRemainCount);


            //table
            int numLeaves = (int)compressedbytesLength;
            int totalNodes = (numLeaves * 2) - 1;

            // Read frequency array
            ByteBuffer freqBuffer = ByteBuffer.allocate(numLeaves * 4);
            inChannel.read(freqBuffer);
            freqBuffer.flip();
            int[] frequencies = new int[numLeaves];
            for (int i = 0; i < numLeaves; i++) {
                frequencies[i] = freqBuffer.getInt();
            }
            
            // Read leaf data buffer
            byte[] leafDataBuffer = new byte[numLeaves * n];
            ByteBuffer leafDataBuf = ByteBuffer.wrap(leafDataBuffer);
            inChannel.read(leafDataBuf);

            // Rebuild the Huffman tree
            HuffmanTree huffmanTree = new HuffmanTree(totalNodes, numLeaves * n);
            HuffmanMinHeap huffmanMinHeap = new HuffmanMinHeap(huffmanTree, totalNodes);
            
            // Add leaf nodes with their frequencies
            for (int i = 0; i < numLeaves; i++) {
                ByteBuffer view = ByteBuffer.wrap(leafDataBuffer, i * n, n);
                int idx = huffmanTree.addLeafNode(frequencies[i], view);
                huffmanMinHeap.insert(idx);
            }
            
            // Build the tree (same as compression)
            while (huffmanMinHeap.size != 1) {
                int leftChildIdx  = huffmanMinHeap.pop();
                int rightChildIdx = huffmanMinHeap.pop();
                int leftChildfreq = huffmanTree.freq[leftChildIdx];
                int rightChildfreq = huffmanTree.freq[rightChildIdx];

                int idx = huffmanTree.addInternalNode(leftChildfreq + rightChildfreq, leftChildIdx, rightChildIdx);
                huffmanMinHeap.insert(idx);
            }
            
            // Root should match what was stored
            int rootIdx = huffmanMinHeap.pop();
          


            ByteBuffer inBuffer = ByteBuffer.allocateDirect(65536*10); 
            ByteBuffer outBuffer = ByteBuffer.allocateDirect(65536*10); 
            
            int currentNode = rootIdx;
            long patternsFound = 0;

            while (inChannel.read(inBuffer) != -1 && patternsFound < totalPatterns) {
                inBuffer.flip();

                while (inBuffer.hasRemaining() && patternsFound < totalPatterns) {
                    byte b = inBuffer.get();

                    for (int i = 7; i >= 0; i--) {
                        
                        int bit = (b >> i) & 1;

                        // Walk the tree
                        if (bit == 0) {
                            currentNode = huffmanTree.left[currentNode];
                        } else {
                            currentNode = huffmanTree.right[currentNode];
                        }

                        // Check if we reached a leaf
                        if (huffmanTree.isLeaf.get(currentNode)) {
                            
                            int offset = huffmanTree.left[currentNode];
                            
                            if (outBuffer.remaining() < n) {
                                outBuffer.flip();
                                outChannel.write(outBuffer);
                                outBuffer.clear();
                            }

                            outBuffer.put(huffmanTree.leafDataBuffer, offset, n);

                            patternsFound++;
                            
                            currentNode = rootIdx;

                            if (patternsFound == totalPatterns) {
                                break;
                            }
                        }
                    }
                }
                inBuffer.clear();
            }

            if (outBuffer.position() > 0) {
                outBuffer.flip();
                outChannel.write(outBuffer);
            }

            if (theRemainCount > 0) {
                ByteBuffer ending = ByteBuffer.allocate(theRemainCount);
                ending.put(remainingBytes);
                ending.flip();
                outChannel.write(ending);
            }
         
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
