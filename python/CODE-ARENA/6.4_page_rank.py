
# 6.4 A simple PageRank-style idea

pages = ["A", "B", "C"]

links = {
    "A": ["B", "C"],
    "B": ["C"],
    "C": ["A"]
}

rank = {page: 1.0 for page in pages}

for _ in range(10):
    new_rank = {page: 0.0 for page in pages}

    for source in pages:
        destinations = links[source]

        for destination in destinations:
            new_rank[destination] += (
                rank[source] / len(destinations)
            )

    rank = new_rank

print(rank)