import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.DigestInputStream;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage:");
            System.err.println("  Compression: java -jar huffman_22011902.jar c <absolute_path_to_input_file> <n>");
            System.err.println("  Decompression: java -jar huffman_22011902.jar d <absolute_path_to_input_file>");
            System.exit(1);
        }

        String mode = args[0];
        String inputFile = args[1];

        if (mode.equals("c")) {
            // Compression mode
            if (args.length < 3) {
                System.err.println("Error: n is required for compression");
                System.err.println("Usage: java -jar huffman_22011902.jar c <absolute_path_to_input_file> <n>");
                System.exit(1);
            }

            int n = Integer.parseInt(args[2]);
            File input = new File(inputFile);
            
            if (!input.exists()) {
                System.err.println("Error: Input file does not exist: " + inputFile);
                System.exit(1);
            }

            // Generate output filename: <id>.<n>.filename.hc
            String fileName = input.getName();
            String outputFile = input.getParent() + File.separator + "22011902." + n + "." + fileName + ".hc";

            long originalSize = input.length();
            
            // Compression
            HuffmanCompression huffmanCompression = new HuffmanCompression(n);
            long startTime = System.currentTimeMillis();
            huffmanCompression.compress(inputFile, outputFile);
            long endTime = System.currentTimeMillis();

            File compressed = new File(outputFile);
            long compressedSize = compressed.length();
            double compressionRatio = (double) compressedSize / originalSize;

            System.out.println("\nCompression completed:");
            System.out.println("Original size: " + originalSize + " bytes");
            System.out.println("Compressed size: " + compressedSize + " bytes");
            System.out.println("Compression ratio: " + String.format("%.4f", compressionRatio));
            System.out.println("Compression time: " + (endTime - startTime) + " ms");
            System.out.println("Compressed file written to: " + outputFile);

        } else if (mode.equals("d")) {
            // Decompression mode
            File input = new File(inputFile);
            
            if (!input.exists()) {
                System.err.println("Error: Input file does not exist: " + inputFile);
                System.exit(1);
            }

            
            String fileName = input.getName();
           
            if (fileName.endsWith(".hc")) {
                fileName = fileName.substring(0, fileName.length() - 3);
            }
            
            if (fileName.matches("^\\d+\\.\\d+\\..*")) {
                fileName = fileName.replaceFirst("^\\d+\\.\\d+\\.", "");
            }
            
            String outputFile = input.getParent() + File.separator + "extracted." + fileName;

            // Decompression
            HuffmanDecompression huffmanDecompression = new HuffmanDecompression();
            long startTime = System.currentTimeMillis();
            huffmanDecompression.decompress(inputFile, outputFile);
            long endTime = System.currentTimeMillis();

            System.out.println("\nDecompression completed:");
            System.out.println("Decompression time: " + (endTime - startTime) + " ms");
            System.out.println("Decompressed file written to: " + outputFile);

            // ============ HASH VERIFICATION (REMOVE BEFORE SUBMISSION) ============
            // Calculate SHA-256 hashes to verify decompression correctness
            String originalInputFile = inputFile.replaceFirst("22011902\\.\\d+\\.", "").replace(".hc", "");
            File originalFile = new File(input.getParent() + File.separator + input.getName().replaceFirst("^22011902\\.\\d+\\.", "").replace(".hc", ""));
            
            if (originalFile.exists()) {
                String originalHash = calculateSHA256(originalFile.getAbsolutePath());
                String decompressedHash = calculateSHA256(outputFile);
                
                System.out.println("\n--- Verification ---");
                System.out.println("Original SHA-256:     " + originalHash);
                System.out.println("Decompressed SHA-256: " + decompressedHash);
                System.out.println("Files match: " + originalHash.equals(decompressedHash));
            }
            // ======================================================================

        } else {
            System.err.println("Error: Invalid mode '" + mode + "'. Use 'c' for compression or 'd' for decompression.");
            System.exit(1);
        }
    }

    private static String calculateSHA256(String filePath) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (FileInputStream fis = new FileInputStream(filePath);
             DigestInputStream dis = new DigestInputStream(fis, digest)) {
            byte[] buffer = new byte[8192];
            while (dis.read(buffer) != -1);
        }
        byte[] hashBytes = digest.digest();
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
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