package app.domain;

public interface Normalizer {
    String normalizeOf(String raw);
    Normalizer DEFAULT = raw -> raw == null ? "" : raw.toLowerCase();
}
