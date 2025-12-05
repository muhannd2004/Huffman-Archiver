import java.util.Arrays;

public class HuffmanHash {

    byte[] bigBuffer; 
    int bufferPtr = 0;

    int[] keys;  
    long[] values; 
    int size = 0;
    int n; //chunk size

    public HuffmanHash(int estimatedEntries, int chunkSize, int totalDataSize){
        this.n = chunkSize;

        // n * numberOfLeafs
        this.bigBuffer = new byte[totalDataSize];
        
        int tableSize = (int) (estimatedEntries / 0.75); 
        this.keys = new int[tableSize];
        this.values = new long[tableSize];
        
        Arrays.fill(keys, -1); // -1 indicates "Empty Slot"
    }

    public void put(byte[] data, int length){
        
        int hash = computeHash(data, 0, length); 
        int index = Math.abs(hash) % keys.length;

        while (keys[index] != -1) {
        // Compare INPUT (Data) vs STORED (bigBuffer at keys[index])
        if (areEqual(data, keys[index], length)) {
            values[index]++; 
            return;        
        }
        index = (index + 1) % keys.length;
        }

        if (bufferPtr + length > bigBuffer.length) {
            
        }

        System.arraycopy(data, 0, bigBuffer, bufferPtr, length);
        
        keys[index] = bufferPtr; // Store the address
        values[index] = 1;
        bufferPtr += length;     // Advance the pointer
        size++;
    }

    int computeHash(byte[] data, int offset, int length) {
        int hash = 0x811c9dc5;
        for (int i = 0; i < length; i++) {
            hash ^= (data[offset + i] & 0xFF);
            hash *= 0x01000193;
        }
        return hash;
    }

    boolean areEqual(byte[] input, int bufferOffset, int length) {
        for (int i = 0; i < length; i++) {
            // Compare input[i] vs bigBuffer[bufferOffset + i]
            if (input[i] != bigBuffer[bufferOffset + i]) return false;
        }
        return true;
    }

    void resize(){
        int size = bigBuffer.length;
        int newSize;
        if (size / 2 >  Integer.MAX_VALUE) {
            newSize  = Integer.MAX_VALUE;
        }else{
            newSize = size*2;
        }

        int[] newBigBuffer = new int[newSize];

        for (int i = 0; i < newBigBuffer.length; i++) {
            
        }
    }
}
