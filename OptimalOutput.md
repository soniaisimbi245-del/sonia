```
=== Optimal Page Replacement (Frames: 3) ===
Page 7 -> FAULT| Frames: [7]
Page 0 -> FAULT| Frames: [7, 0]
Page 1 -> FAULT| Frames: [7, 0, 1]
Page 2 -> FAULT| Frames: [2, 0, 1]
Page 0 -> HIT  | Frames: [2, 0, 1]
Page 3 -> FAULT| Frames: [2, 0, 3]
Page 0 -> HIT  | Frames: [2, 0, 3]
Page 4 -> FAULT| Frames: [2, 4, 3]
Page 2 -> HIT  | Frames: [2, 4, 3]
Page 3 -> HIT  | Frames: [2, 4, 3]
Page 0 -> FAULT| Frames: [2, 0, 3]
Page 3 -> HIT  | Frames: [2, 0, 3]
Page 2 -> HIT  | Frames: [2, 0, 3]
Total Page Faults: 7
Total Page Hits:   6
```
