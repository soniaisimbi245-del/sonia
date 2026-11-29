package com.mycompany.operatingsystems;
import java.util.*;
public class FifoPageReplacement {
    public static void runFifo(int[] pages, int frameCount) {
        Set<Integer> inMemory = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        int pageFaults = 0;
        int pageHits = 0;
        System.out.println("=== FIFO Page Replacement (Frames: " + frameCount + ") ===");
        for (int page : pages) {
            if (inMemory.contains(page)) {
                pageHits++;
                System.out.printf("Page %d -> HIT  | Frames (oldest to newest): %s%n", page, queue);
            } else {
                pageFaults++;
                if (queue.size() == frameCount) {
                    int evicted = queue.poll();
                    inMemory.remove(evicted);
                }
                queue.offer(page);
                inMemory.add(page);
                System.out.printf("Page %d -> FAULT| Frames (oldest to newest): %s%n", page, queue);
            }}
        System.out.println("Total Page Faults: " + pageFaults);
        System.out.println("Total Page Hits:   " + pageHits + "\n");
    }
    public static void main(String[] args) {
        int[] referenceString = {7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2};
        int frames = 3;
        runFifo(referenceString, frames);
    }}
