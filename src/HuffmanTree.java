public class HuffmanTree {
    
    Long[] freq;    // Common data for everyone
    
    // The "Super Buffer" - One array to rule them all
    byte[] leafDataBuffer; 
    int bufferPtr = 0; // Where to write the next byte

    // For Internal: left/right = Child Indices
    // For Leaf:     left = Buffer Offset, right = Data Length
    int[] left;    
    int[] right;   
    
    java.util.BitSet isLeaf;
    int nodePtr = 0;
    public HuffmanTree(int nodeCapacity, int totalDataCapacity) {
        freq = new Long[nodeCapacity];
        left = new int[nodeCapacity];
        right = new int[nodeCapacity];
        isLeaf = new java.util.BitSet(nodeCapacity);
        
        // Example: If average bytes is 10, size this to 10 * nodeleafCapacity
        leafDataBuffer = new byte[totalDataCapacity];
    }

    public int addInternalNode(Long v1, int leftChildIdx, int rightChildIdx) {
        int index = nodePtr++;
        freq[index] = v1;
        left[index] = leftChildIdx;   // Standard usage
        right[index] = rightChildIdx; // Standard usage
        // isLeaf is false
        return index;
    }

    public int addLeafNode(Long v1, byte[] data) {
        int index = nodePtr++;
        freq[index] = v1;
        
        // 1. Store the actual bytes in the Super Buffer
        int offset = bufferPtr;
        int length = data.length;
        
        // Safety check (optional but recommended)
        if (bufferPtr + length > leafDataBuffer.length) {
            throw new RuntimeException("Buffer full!");
        }
        
        System.arraycopy(data, 0, leafDataBuffer, bufferPtr, length);
        bufferPtr += length;

        // 2. Reuse left/right to remember where we put the data
        left[index] = offset;  // REUSE
        right[index] = length; // REUSE
        
        isLeaf.set(index);
        return index;
    }

    public byte[] getLeafData(int index) {
        if (!isLeaf.get(index)) throw new IllegalArgumentException("Not a leaf");
        
        int offset = left[index];  // Decode offset
        int length = right[index]; // Decode length
        
        // Reconstruct the array (Small allocation here, but only on demand)
        byte[] result = new byte[length];
        System.arraycopy(leafDataBuffer, offset, result, 0, length);
        return result;
    }

    
}
