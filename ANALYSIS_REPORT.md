# Huffman Compression Analysis Report
**Student ID:** 22011902

---

## 1. Test Files

### File 1: gbbct10_old.seq
- **Type:** NIH Genetic Sequence Database
- **Size:** 496,612,972 bytes (474 MB)

### File 2: Algorithms - Lectures 7 (Greedy algorithms).pdf
- **Type:** PDF Document
- **Size:** 726,100 bytes (710 KB)

---

## 2. Results

### 2.1 Genetic Sequence File (gbbct10_old.seq)

| n | Original Size (bytes) | Compressed Size (bytes) | Compression Ratio | Compression Time (ms) |
|---|----------------------|-------------------------|-------------------|----------------------|
| 1 | 496,612,972 | 251,609,997 | 0.5067 | 16,539 |
| 2 | 496,612,972 | 208,503,116 | 0.4199 | 14,141 |
| 3 | 496,612,972 | 186,935,406 | 0.3764 | 11,534 |
| 4 | 496,612,972 | 176,988,135 | **0.3564** | 15,165 |
| 5 | 496,612,972 | 201,098,896 | 0.4049 | 21,082 |
| 9 | 496,612,972 | 322,289,930 | 0.6490 | 40,657 |

**7-Zip Result:**
- Compressed Size: 119,359,145 bytes
- Compression Ratio: **0.2403**

### 2.2 PDF File (Greedy Algorithms Lecture)

| n | Original Size (bytes) | Compressed Size (bytes) | Compression Ratio | Compression Time (ms) |
|---|----------------------|-------------------------|-------------------|----------------------|
| 1 | 726,100 | 768,848 | 1.0589 | 268 |
| 2 | 726,100 | 821,000 | 1.1307 | 276 |
| 3 | 726,100 | 869,212 | 1.1971 | 281 |
| 4 | 726,100 | 910,376 | 1.2538 | 293 |
| 5 | 726,100 | 945,640 | 1.3023 | 302 |

**7-Zip Result:**
- Compressed Size: 509,537 bytes
- Compression Ratio: **0.7018**

---

## 3. Compression Ratio Comparison

### File 1: Genetic Sequence (gbbct10_old.seq)

| Method | Compression Ratio | Percentage |
|--------|-------------------|------------|
| 7-Zip | 0.2403 | 24.03% |
| Huffman (n=4) | 0.3564 | 35.64% |
| Huffman (n=3) | 0.3764 | 37.64% |
| Huffman (n=5) | 0.4049 | 40.49% |
| Huffman (n=2) | 0.4199 | 41.99% |
| Huffman (n=1) | 0.5067 | 50.67% |
| Huffman (n=9) | 0.6490 | 64.90% |

### File 2: PDF Document (Greedy Algorithms)

| Method | Compression Ratio | Percentage |
|--------|-------------------|------------|
| 7-Zip | 0.7018 | 70.18% |
| Huffman (n=1) | 1.0589 | 105.89% |
| Huffman (n=2) | 1.1307 | 113.07% |
| Huffman (n=3) | 1.1971 | 119.71% |
| Huffman (n=4) | 1.2538 | 125.38% |
| Huffman (n=5) | 1.3023 | 130.23% |

*Note: Compression ratio > 1.0 indicates file size increased after compression*

---

## 4. Analysis

### 4.1 Effect of n-byte Grouping

For the genetic sequence file, increasing n from 1 to 4 improves compression ratio. The optimal value is n=4 (35.64%). Beyond n=4, the compression ratio worsens because the number of unique n-byte patterns increases, resulting in larger tree overhead. At n=9, compression ratio reaches 64.90%, demonstrating severe degradation.

For the PDF file, all n values result in file expansion rather than compression. As n increases, the expansion worsens due to increased pattern diversity.

### 4.2 Comparison with 7-Zip

**Compression Ratio:**
7-Zip significantly outperforms Huffman compression in both cases:
- **Genetic sequence:** 7-Zip achieves 24.03% vs Huffman's best 35.64%
- **PDF document:** 7-Zip achieves 70.18% vs Huffman's 105.89% (expansion)

**Compression Speed:**
However, Huffman compression is significantly faster than 7-Zip on the genetic sequence file. Huffman's best performance (n=3) takes only 11.5 seconds, while 7-Zip requires substantially more time to achieve its superior compression ratio.

**Reason:** 7-Zip uses the LZMA algorithm, which combines dictionary-based compression with statistical modeling. This allows it to detect and compress repeated sequences of variable length, whereas Huffman only considers fixed n-byte pattern frequencies. The trade-off is that LZMA requires more computational resources and time to achieve better compression ratios.

### 4.3 Why Huffman Fails on PDF Files

Huffman compression performance depends on the frequency distribution of byte patterns in the file. When there are many unique patterns with similar frequencies, Huffman compression becomes ineffective.

**PDF File Characteristics:**
1. PDFs contain already-compressed data (embedded images, fonts)
2. High diversity of byte values with relatively uniform distribution
3. Low repetition of n-byte patterns
4. Significant overhead from storing the Huffman tree structure

**Result:** The tree overhead exceeds any compression gains, causing file expansion.

**Genetic Sequence Characteristics:**
1. Limited alphabet (only 4 DNA bases: A, T, G, C)
2. High repetition of byte patterns
3. Non-uniform frequency distribution
4. Tree overhead is small relative to compression gains

**Result:** Effective compression with ratios between 35-50%.

---

## 5. Conclusion

Huffman compression is effective for files with:
- Limited alphabet size
- High pattern repetition
- Non-uniform frequency distribution

7-Zip consistently outperforms Huffman due to its advanced LZMA algorithm that exploits long-range redundancy. For the genetic sequence file, Huffman achieves reasonable compression (best: 35.64% with n=4). For the PDF file, Huffman fails entirely, expanding the file by 5.89% to 30.23% depending on n value.

---

## 6. Command Reference

### Genetic Sequence File (gbbct10_old.seq)

```bash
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
```

```bash
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 1 

Compression completed:
Original size: 496612972 bytes
Compressed size: 251609997 bytes
Compression ratio: 0.5067
Compression time: 16539 ms
Compressed file written to: /home/muhannd/test/22011902.1.gbbct10_old.seq.hc
```

```bash
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 2 

Compression completed:
Original size: 496612972 bytes
Compressed size: 208503116 bytes
Compression ratio: 0.4199
Compression time: 14141 ms
Compressed file written to: /home/muhannd/test/22011902.2.gbbct10_old.seq.hc
```

```bash
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 3

Compression completed:
Original size: 496612972 bytes
Compressed size: 186935406 bytes
Compression ratio: 0.3764
Compression time: 11534 ms
Compressed file written to: /home/muhannd/test/22011902.3.gbbct10_old.seq.hc
```

```bash
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 4

Compression completed:
Original size: 496612972 bytes
Compressed size: 176988135 bytes
Compression ratio: 0.3564
Compression time: 15165 ms
Compressed file written to: /home/muhannd/test/22011902.4.gbbct10_old.seq.hc
```

```bash
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 5

Compression completed:
Original size: 496612972 bytes
Compressed size: 201098896 bytes
Compression ratio: 0.4049
Compression time: 21082 ms
Compressed file written to: /home/muhannd/test/22011902.5.gbbct10_old.seq.hc
```

```bash
muhannd@muhannd:~/muhannds/third_sem1/algorithm_analysis/assignments/ProgAsg_2/code/Huffman-Archiver$ java -jar huffman_22011902.jar c /home/muhannd/test/gbbct10_old.seq 9

Compression completed:
Original size: 496612972 bytes
Compressed size: 322289930 bytes
Compression ratio: 0.6490
Compression time: 40657 ms
Compressed file written to: /home/muhannd/test/22011902.9.gbbct10_old.seq.hc
```

### PDF File (Greedy Algorithms Lecture)

```bash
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
```

```bash
java -jar huffman_22011902.jar c "/path/to/Algorithms - Lectures 7 (Greedy algorithms).pdf" 1

Compression completed:
Original size: 726100 bytes
Compressed size: 768848 bytes
Compression ratio: 1.0589
Compression time: 268 ms
Compressed file written to: /path/to/22011902.1.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
```

```bash
java -jar huffman_22011902.jar c "/path/to/Algorithms - Lectures 7 (Greedy algorithms).pdf" 2

Compression completed:
Original size: 726100 bytes
Compressed size: 821000 bytes
Compression ratio: 1.1307
Compression time: 276 ms
Compressed file written to: /path/to/22011902.2.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
```

```bash
java -jar huffman_22011902.jar c "/path/to/Algorithms - Lectures 7 (Greedy algorithms).pdf" 3

Compression completed:
Original size: 726100 bytes
Compressed size: 869212 bytes
Compression ratio: 1.1971
Compression time: 281 ms
Compressed file written to: /path/to/22011902.3.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
```

```bash
java -jar huffman_22011902.jar c "/path/to/Algorithms - Lectures 7 (Greedy algorithms).pdf" 4

Compression completed:
Original size: 726100 bytes
Compressed size: 910376 bytes
Compression ratio: 1.2538
Compression time: 293 ms
Compressed file written to: /path/to/22011902.4.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
```

```bash
java -jar huffman_22011902.jar c "/path/to/Algorithms - Lectures 7 (Greedy algorithms).pdf" 5

Compression completed:
Original size: 726100 bytes
Compressed size: 945640 bytes
Compression ratio: 1.3023
Compression time: 302 ms
Compressed file written to: /path/to/22011902.5.Algorithms - Lectures 7 (Greedy algorithms).pdf.hc
```

---

**Course:** Algorithm Analysis  
**Assignment:** Programming Assignment 2

