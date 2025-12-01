import java.io.FileInputStream;
import java.io.IOException;


public class HuffmanCompression {
    /**
     * n is the number of bytes to count
     */

    public void compress(String filePath, int n){

    }

    public void countFrequencies(String filePath, int n){

        // byte[] buffer = new byte[n];
        // int numChuncksRead = 0;
        try (FileInputStream stream = new FileInputStream(filePath)){
            // int bytesRead;
            // while ((bytesRead = stream.read(buffer)) != -1) {
            //     // numChuncksRead++;
            //     // byte[] chunk = Arrays.copyOf(buffer, bytesRead);
            //     // map.put(chunk, map.getOrDefault(chunk, 0L)+1);
            // }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

  

}
