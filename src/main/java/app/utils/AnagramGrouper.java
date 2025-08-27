package app.utils;

import app.domain.Normalizer;
import app.domain.SignatureStrategy;
import lombok.RequiredArgsConstructor;

import java.util.*;

@RequiredArgsConstructor
public class AnagramGrouper {
    private final Normalizer normalizer;
    private final SignatureStrategy signatureStrategy;

    public List<List<String>> group(List<String> words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String raw : words) {
            if (raw == null) continue;
            String norm = normalizer.normalizeOf(raw);
            if (norm.isEmpty()) continue;
            String signature = signatureStrategy.signature(norm);
            groups.computeIfAbsent(signature, k -> new ArrayList<>()).add(norm);
        }

        for (List<String> group : groups.values()) {
            Collections.sort(group);
        }

        List<List<String>> result = new ArrayList<>(groups.values());
        result.sort(Comparator.comparingInt(g -> g.size() == 1 ? 1 : 0));

        return result;
    }

}
