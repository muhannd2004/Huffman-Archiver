# Huffman-Archiver

the 7zip compression
muhannd@muhannd:~/test$ 7z a compressed.7z gbbct10_old.seq

7-Zip 23.01 (x64) : Copyright (c) 1999-2023 Igor Pavlov : 2023-06-20
 64-bit locale=en_US.UTF-8 Threads:12 OPEN_MAX:1024

Scanning the drive:
1 file, 496612972 bytes (474 MiB)

Creating archive: compressed.7z

Add new data to archive: 1 file, 496612972 bytes (474 MiB)

                        
Files read from disk: 1
Archive size: 119359145 bytes (114 MiB)
Everything is Ok
![alt text](image.png)

---
muhannd@muhannd:~/test$ 7z a compressedlec.7z "Algorithms - Lectures 7 (Greedy algorithms).pdf" 

7-Zip 23.01 (x64) : Copyright (c) 1999-2023 Igor Pavlov : 2023-06-20
 64-bit locale=en_US.UTF-8 Threads:12 OPEN_MAX:1024

Scanning the drive:
1 file, 726100 bytes (710 KiB)

Creating archive: compressedlec.7z

Add new data to archive: 1 file, 726100 bytes (710 KiB)

    
Files read from disk: 1
Archive size: 509537 bytes (498 KiB)
Everything is Ok

![alt text](image-1.png)

----

muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 1 

Compression completed:
Original size: 496612972 bytes
Compressed size: 251609997 bytes
Compression ratio: 0.5067
Compression time: 16539 ms
Compressed file written to: /home/muhannd/test/22011902.1.gbbct10_old.seq.hc

---
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 2 

Compression completed:
Original size: 496612972 bytes
Compressed size: 208503116 bytes
Compression ratio: 0.4199
Compression time: 14141 ms
Compressed file written to: /home/muhannd/test/22011902.2.gbbct10_old.seq.hc

----

muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 3

Compression completed:
Original size: 496612972 bytes
Compressed size: 186935406 bytes
Compression ratio: 0.3764
Compression time: 11534 ms
Compressed file written to: /home/muhannd/test/22011902.3.gbbct10_old.seq.hc

---

muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 4

Compression completed:
Original size: 496612972 bytes
Compressed size: 176988135 bytes
Compression ratio: 0.3564
Compression time: 15165 ms
Compressed file written to: /home/muhannd/test/22011902.4.gbbct10_old.seq.hc


----
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 5

Compression completed:
Original size: 496612972 bytes
Compressed size: 201098896 bytes
Compression ratio: 0.4049
Compression time: 21082 ms
Compressed file written to: /home/muhannd/test/22011902.5.gbbct10_old.seq.hc

---

muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 9

Compression completed:
Original size: 496612972 bytes
Compressed size: 322289930 bytes
Compression ratio: 0.6490
Compression time: 40657 ms
Compressed file written to: /home/muhannd/test/22011902.9.gbbct10_old.seq.hc


---


muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c "/home/muhannd/test/Algorithms - Lectures 7 (Greedy algorithms).pdf" 1

Compression completed:
Original size: 726100 bytes
Compressed size: 687751 bytes
Compression ratio: 0.9472
Compression time: 578 ms
Compressed file written to: /home/muhannd/test/22011902.1.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c "/home/muhannd/test/Algorithms - Lectures 7 (Greedy algorithms).pdf" 2

Compression completed:
Original size: 726100 bytes
Compressed size: 1262182 bytes
Compression ratio: 1.7383
Compression time: 781 ms
Compressed file written to: /home/muhannd/test/22011902.2.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c "/home/muhannd/test/Algorithms - Lectures 7 (Greedy algorithms).pdf" 3

Compression completed:
Original size: 726100 bytes
Compressed size: 2296092 bytes
Compression ratio: 3.1622
Compression time: 775 ms
Compressed file written to: /home/muhannd/test/22011902.3.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c "/home/muhannd/test/Algorithms - Lectures 7 (Greedy algorithms).pdf" 4

Compression completed:
Original size: 726100 bytes
Compressed size: 1944942 bytes
Compression ratio: 2.6786
Compression time: 773 ms
Compressed file written to: /home/muhannd/test/22011902.4.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c "/home/muhannd/test/Algorithms - Lectures 7 (Greedy algorithms).pdf" 5

Compression completed:
Original size: 726100 bytes
Compressed size: 1632358 bytes
Compression ratio: 2.2481
Compression time: 703 ms
Compressed file written to: /home/muhannd/test/22011902.5.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ 
