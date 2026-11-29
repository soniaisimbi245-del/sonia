package com.mycompany.operatingsystems;
import java.util.*;
public class LruPageReplacement {
    public static void runLru(int[] pages, int frameCount) {
        List<Integer> frames = new ArrayList<>();
        int pageFaults = 0;
        int pageHits = 0;
        System.out.println("=== LRU Page Replacement (Frames: " + frameCount + ") ===");
        for (int page : pages) {
            if (frames.contains(page)) {
                pageHits++;
                frames.remove(Integer.valueOf(page));
                frames.add(page);
                System.out.printf("Page %d -> HIT  | Frames (LRU to MRU): %s%n", page, frames);
            } else {
                pageFaults++;
                if (frames.size() == frameCount) {
                    frames.remove(0);
                }
                frames.add(page);
                System.out.printf("Page %d -> FAULT| Frames (LRU to MRU): %s%n", page, frames);
            } }
        System.out.println("Total Page Faults: " + pageFaults);
        System.out.println("Total Page Hits:   " + pageHits + "\n");
    }
    public static void main(String[] args) {
        int[] referenceString = {7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2};
        int frames = 3;
        runLru(referenceString, frames);
    }
}
