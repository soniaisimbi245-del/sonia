```
=== LRU Page Replacement (Frames: 3) ===
Page 7 -> FAULT| Frames (LRU to MRU): [7]
Page 0 -> FAULT| Frames (LRU to MRU): [7, 0]
Page 1 -> FAULT| Frames (LRU to MRU): [7, 0, 1]
Page 2 -> FAULT| Frames (LRU to MRU): [0, 1, 2]
Page 0 -> HIT  | Frames (LRU to MRU): [1, 2, 0]
Page 3 -> FAULT| Frames (LRU to MRU): [2, 0, 3]
Page 0 -> HIT  | Frames (LRU to MRU): [2, 3, 0]
Page 4 -> FAULT| Frames (LRU to MRU): [3, 0, 4]
Page 2 -> FAULT| Frames (LRU to MRU): [0, 4, 2]
Page 3 -> FAULT| Frames (LRU to MRU): [4, 2, 3]
Page 0 -> FAULT| Frames (LRU to MRU): [2, 3, 0]
Page 3 -> HIT  | Frames (LRU to MRU): [2, 0, 3]
Page 2 -> HIT  | Frames (LRU to MRU): [0, 3, 2]
Total Page Faults: 9
Total Page Hits:   4
```
