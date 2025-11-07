import re
from collections import defaultdict

# --- Step 1: Mapper Function ---
## Converting the Document to Lowercase and Removing Punctuation and mapping each word to (word, 1)
def mapper(document):
    mapped = []
    text = document.lower()
    text = re.sub(r'[^\w\s]', '', text)  # remove punctuation
    words = text.split()
    for word in words:
        if word:
            mapped.append((word, 1))
    return mapped

# --- Step 2: Reducer Function ---
def reducer(key, values):
    return (key, sum(values))

# --- Main Program ---
documents = [
    "The quick brown fox jumps over the lazy dog.",
    "Never jump over the lazy dog quickly.",
    "A quick brown dog jumps over a lazy fox.",
    "The quick fox is not a dog."
]

print("--- Input Documents ---")
for doc in documents:
    print("- " + doc)
print("\n==============================\n")

# --- MAP PHASE ---
print("--- 1. Map Phase ---")
mapped_pairs = []
for doc in documents:
    for pair in mapper(doc):
        mapped_pairs.append(pair)
        print(f"  Mapper output: {pair[0]}={pair[1]}")
print("\n==============================\n")

# --- SHUFFLE & SORT PHASE ---
print("--- 2. Shuffle & Sort Phase (Grouping) ---")
shuffled_data = defaultdict(list)
for key, value in mapped_pairs:
    shuffled_data[key].append(value)

for key in sorted(shuffled_data.keys()):
    print(f"  Grouped: ({key}, {shuffled_data[key]})")
print("\n==============================\n")

# --- REDUCE PHASE ---
print("--- 3. Reduce Phase ---")
final_counts = {}
for key in sorted(shuffled_data.keys()):
    reduced = reducer(key, shuffled_data[key])
    final_counts[reduced[0]] = reduced[1]
    print(f"  Reducer output: ({reduced[0]}, {reduced[1]})")
print("\n==============================\n")

# --- FINAL OUTPUT ---
print("--- Final Word Count Results ---")
for key, value in sorted(final_counts.items(), key=lambda x: -x[1]):
    print(f"{key:<15} {value}")
