package whorchestrator;

import whorchestrator.StagingArea;
import java.util.Map;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;

enum SelectionStrategy {

}

interface StockerSelectionStrategy {
    List<String> getPickupOrder(List<String> sectionNames);
}

class StockerRandomSelectionStrategy implements StockerSelectionStrategy {
    private final Random random = new Random();

    @Override
    public List<String> getPickupOrder(List<String> sectionNames) {
        List<String> shuffled = new ArrayList<>(sectionNames);
        Collections.shuffle(shuffled, random);
        return shuffled;
    }
}