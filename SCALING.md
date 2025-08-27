# Scalability Considerations

## 10 Million Words
- Use streaming (`Files.lines(...)`) instead of loading the entire file into memory.
- Keep results in memory using a `LinkedHashMap<String, List<String>>`.
- Ensure JVM has sufficient heap memory (tens of GB not required, ~1–2GB should be fine).

## 100 Billion Words
- Memory-based approach no longer works.
- Possible solutions:
    - **External Sorting + Merging**: process file in chunks, group locally, then merge groups.
    - **Database / Key-Value Store** (e.g., Redis, Cassandra, RocksDB): store signatures as keys and append words.

This approach scales horizontally to billions of records.
