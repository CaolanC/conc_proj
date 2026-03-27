package whorchestrator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

interface StockerRouteStrategy {
    List<String> sectionsOrder(Map<String, Integer> carrying, List<Section> sections);
}

class StockerDescendingLoadRouteStrategy implements StockerRouteStrategy {
    @Override
    public List<String> sectionsOrder(Map<String, Integer> carrying, List<Section> sections) {
        List<String> ordered = new ArrayList<>();

        for (Section section : sections) {
            String name = section.name;
            if (carrying.getOrDefault(name, 0) > 0) {
                ordered.add(name);
            }
        }

        ordered.sort((a, b) -> Integer.compare(
            carrying.getOrDefault(b, 0),
            carrying.getOrDefault(a, 0)
        ));

        return ordered;
    }
}