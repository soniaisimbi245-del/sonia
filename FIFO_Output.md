...
=== FIFO Page Replacement (Frames: 3) ===
Page 7 -> FAULT| Frames (oldest to newest): [7]
Page 0 -> FAULT| Frames (oldest to newest): [7, 0]
Page 1 -> FAULT| Frames (oldest to newest): [7, 0, 1]
Page 2 -> FAULT| Frames (oldest to newest): [0, 1, 2]
Page 0 -> HIT  | Frames (oldest to newest): [0, 1, 2]
Page 3 -> FAULT| Frames (oldest to newest): [1, 2, 3]
Page 0 -> FAULT| Frames (oldest to newest): [2, 3, 0]
Page 4 -> FAULT| Frames (oldest to newest): [3, 0, 4]
Page 2 -> FAULT| Frames (oldest to newest): [0, 4, 2]
Page 3 -> FAULT| Frames (oldest to newest): [4, 2, 3]
Page 0 -> FAULT| Frames (oldest to newest): [2, 3, 0]
Page 3 -> HIT  | Frames (oldest to newest): [2, 3, 0]
Page 2 -> HIT  | Frames (oldest to newest): [2, 3, 0]
Total Page Faults: 10
Total Page Hits:   3
'''
