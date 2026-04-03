# ttl-cache-from-interview
TTL Cache from Interview

This project is based on a real technical interview task for a Senior Java position.

The goal was simple at first glance:

> Implement an in-memory cache with TTL (time-to-live)

But as the discussion progressed, it quickly turned into a deeper conversation about trade-offs, system design and real-world constraints.

---

Problem

Design a cache that:

- stores key-value pairs
- supports TTL (expiration time)
- returns only non-expired values

---

Approach

The implementation is intentionally simple:

- store value + expiration timestamp
- validate TTL on read (lazy expiration)
- no background cleanup
