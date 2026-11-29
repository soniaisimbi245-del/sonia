package com.mycompany.operatingsystems;
import java.util.*;
public class OptimalPageReplacement {
    public static void runOptimal(int[] pages, int frameCount) {
        List<Integer> frames = new ArrayList<>();
        int pageFaults = 0;
        int pageHits = 0;
        System.out.println("=== Optimal Page Replacement (Frames: " + frameCount + ") ===");
        for (int i = 0; i < pages.length; i++) {
            int page = pages[i];
            if (frames.contains(page)) {
                pageHits++;
                System.out.printf("Page %d -> HIT  | Frames: %s%n", page, frames);
            } else {
                pageFaults++;
                if (frames.size() < frameCount) {
                    frames.add(page);
                } else {
                    int victimIndex = 0;
                    int farthestUse = -1;

                    for (int f = 0; f < frames.size(); f++) {
                        int framePage = frames.get(f);
                        int nextUse = Integer.MAX_VALUE;

                        for (int j = i + 1; j < pages.length; j++) {
                            if (pages[j] == framePage) {
                                nextUse = j;
                                break;
                            }
                        }

                        if (nextUse > farthestUse) {
                            farthestUse = nextUse;
                            victimIndex = f;
                        }
                    }
                    frames.set(victimIndex, page);
                }
                System.out.printf("Page %d -> FAULT| Frames: %s%n", page, frames);
            }
        }

        System.out.println("Total Page Faults: " + pageFaults);
        System.out.println("Total Page Hits:   " + pageHits + "\n");
    }
    public static void main(String[] args) {
        int[] referenceString = {7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2};
        int frames = 3;
        runOptimal(referenceString, frames);
    }
}
