## MapReduce Word Count Example

MapReduce is a programming model for processing very large datasets in parallel across many machines.
The pattern is simple:

    - Map (transform): Read input data and emit (key, value) pairs (your mapper).
    - Shuffle & Sort: The framework groups all values by key (key -> list(values)).
    - Reduce (aggregate): For each key, combine the list of values into a final output (your reducer).

Your program implements the classic Word Count example: count how many times each word appears across many documents.

### Real-world use cases for MapReduce / WordCount pattern

1. Log analysis: counting events, errors per hour, per endpoint.
2. Inverted index building: for search engines (map: word→docID, reduce: aggregate doc lists).
3. Analytics: clickstream aggregation, session counting.
4. ETL: extracting fields, transforming data, aggregating.
5. Recommendation preprocessing: building co-occurrence counts.
6. Large-scale text processing: language modeling, n-gram counting.
WordCount is the canonical example because it demonstrates mapping, shuffling and reduction simply.