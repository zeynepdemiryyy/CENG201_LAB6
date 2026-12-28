# CENG 201 – Lab 6: Analysis and Homework

## Student Information

- **Name:** SAFİYE ZEYNEP DEMİRYÜLEK
- **Student ID:** 240440010
- **Date:** 23/11/2026

# Exercise 1 – Section D: Browser History Analysis

## D1. Step-by-step state trace

Stack contents below are shown from **top to bottom**. `—` means empty.

| Step | Operation | Current page | Back stack (top → bottom) | Forward stack (top → bottom) |
|---:|---|---|---|---|
| 0 | Initial state | — | — | — |
| 1 | `visit(google.com)` | google.com | — | — |
| 2 | `visit(youtube.com)` | youtube.com | google.com | — |
| 3 | `goBack()` | google.com | — | youtube.com |
| 4 | `goForward()` | youtube.com | google.com | — |
| 5 | `goBack()` | google.com | — | youtube.com |
| 6 | `visit(Facebook.com)` | Facebook.com | google.com | — |
| 7 | `visit(stackoverflow.com)` | stackoverflow.com | Facebook.com → google.com | — |

At step 6, visiting a new page after going Back clears the old forward path (`youtube.com`). The browser cannot move Forward to that stale page after branching to Facebook.

## D2. What happens to the forward stack when a new page is visited?

When `visit(url)` is called, the previous current page is pushed onto `backStack`, the new URL becomes `currentPage`, and every item in `forwardStack` is removed. This is necessary because the forward stack represents the path that was abandoned by navigating Back. A new visit creates a different browsing branch, so the abandoned forward path is no longer valid.

## D3. Why are stacks suitable for browser navigation?

Back and Forward navigation follow the Last In, First Out (LIFO) rule. The most recently left page should be the first page restored by Back. Similarly, the most recently backed-out page should be restored first by Forward. Two stacks model these two histories directly and allow constant-time insertion/removal at their tops.

## D4. Operation complexity

| Operation | Time complexity | Explanation |
|---|---:|---|
| `push` | O(1) | Create one node and link it to the current top. |
| `pop` | O(1) | Read the top node and move `top` to `top.next`. |
| `peek` | O(1) | Read the top node without changing the stack. |
| `visit` | O(n) worst case | Push current page in O(1), set current page in O(1), then clear up to n forward-stack nodes. |
| `goBack` | O(1) | One push and one pop, each O(1). |
| `goForward` | O(1) | One push and one pop, each O(1). |
| `displayHistory` | O(b + f) | Displays every page in both stacks. |

Here, n is the number of pages in the forward stack before a visit, b is the number of back-stack pages, and f is the number of forward-stack pages.

# Homework A – Time Complexity Table

The structures are assumed to contain n elements. The linked-list cases explicitly follow the stated pointer availability: singly linked list has only `head`; doubly linked list has both `head` and `tail`; stack has `top`; queue has `front` and `rear`.

| Operation | Singly Linked List (`head` only) | Doubly Linked List (`head`, `tail`) | Stack (`top`) | Queue (`front`, `rear`) |
|---|---:|---:|---:|---:|
| Search for a value | O(n) | O(n) | O(n) | O(n) |
| Access first element | O(1) | O(1) | O(1) via `top` | O(1) via `front` |
| Access middle element | O(n) | O(n) | O(n) | O(n) |
| Insert at beginning | O(1) | O(1) | O(1) (`push`) | O(1) only if treated as a general linked list; not a standard queue operation |
| Insert at end | O(n) | O(1) | O(1) (`push` at top) | O(1) (`enqueue` at rear) |
| Delete from beginning | O(1) | O(1) | O(1) (`pop` at top) | O(1) (`dequeue` at front) |
| Delete from end | O(n) | O(1) | O(n) for deleting the bottom; O(1) only for `pop` at top | O(n) for deleting the rear; O(1) only for standard `dequeue` at front |

### Important interpretation notes

- A singly linked list with only `head` must traverse to the node before the last node to delete the tail, so deletion from end is O(n).
- A doubly linked list with `tail` can delete its last node in O(1), because `tail.prev` is directly available. Updating `tail` is constant time.
- A stack's standard insertion/removal point is its top. Therefore `push` and `pop` are O(1); removing the bottom element is not a standard stack operation and takes O(n) with a linked representation.
- A queue's standard insertion/removal points are rear/front. `enqueue` and `dequeue` are O(1) with both pointers. Removing the rear is not the standard FIFO operation and takes O(n) in a singly linked queue.
- Accessing the middle element requires traversal for linked structures and for stack/queue abstractions; none of the given structures supports random indexing.

# Homework B – Choosing the Appropriate Data Structure

## B1. Frequent insertion and deletion at the beginning

A singly linked list is a suitable choice when the application frequently inserts and deletes at the beginning. Both operations update the `head` reference and take O(1) time. An array-based list may need to shift many elements, resulting in O(n) time for these operations.

## B2. Music playlist with forward/backward navigation and deletion from the end

A doubly linked list with both `head` and `tail` is suitable. The `next` reference supports forward navigation, while `prev` supports backward navigation. The `tail` pointer provides direct access to the final song, and the previous pointer allows deletion of the final node in O(1), assuming the node is already identified as the tail.

## B3. Printer waiting line (FIFO)

A queue is the correct choice because the first document submitted should be the first document printed. `enqueue` adds a new print job at the rear and `dequeue` removes the oldest job from the front, both in O(1) when front and rear pointers are maintained. A stack is unsuitable because it is LIFO: the most recently submitted document would be printed first, violating FIFO fairness.

# Homework C – Ordered Complexity Analysis

Consider the singly linked list:

```text
head → 10 → 20 → 30 → 40 → 50 → null
```

Assume the list has only a `head` pointer and no `tail` pointer.

## C1. Cost of common operations

| Step | Operation | Cost | Traversal required? | Reason |
|---:|---|---:|---|---|
| 1 | Access first node (`10`) | O(1) | No | `head` directly references the first node. |
| 2 | Search for `40` | O(n) | Yes | Follow `next` links until the target is found. |
| 3 | Insert `5` at the beginning | O(1) | No | Set new node's `next` to old head and update `head`. |
| 4 | Insert `60` at the end | O(n) | Yes | Without `tail`, traverse to the last node (`50`). |
| 5 | Delete the first node | O(1) | No | Move `head` to `head.next`. |
| 6 | Delete the last node (`50`) | O(n) | Yes | Find the node before the last node so its `next` can be set to null. |

For a list of n nodes, traversals can inspect up to n nodes, so the corresponding operations are O(n). Constant-time pointer updates are O(1).

## C2. How does a doubly linked list with head and tail change deletion from the end?

With a doubly linked list, `tail` directly references the last node and the last node has a `prev` reference. Deletion can set `tail = tail.prev` and then set the new tail's `next = null` (or set both `head` and `tail` to null for a one-node list). No traversal is required, so deleting the last node is O(1). This assumes the list is non-empty and the `prev` link is maintained correctly.

## C3. Bottlenecks when n = 10,000

- Operations requiring a full traversal (search, access middle, insertion at end without a tail pointer, deletion at end in a singly linked list) may inspect up to 10,000 nodes.
- Repeating an O(n) operation many times can dominate runtime; for example, performing 10,000 full searches can lead to O(n²) total work in the worst case.
- Operations at known endpoints remain efficient: insertion/deletion at the head is O(1); with a maintained tail pointer, insertion at the end is also O(1).
- A doubly linked list uses extra memory for the `prev` reference in each node, but supports backward traversal and O(1) deletion at a known tail.
- Choosing the right structure and maintaining the required endpoint pointers avoids unnecessary traversal.

## Final Summary

The key distinction is whether the required node is directly reachable through a maintained pointer. Operations at known endpoints can be O(1); searching for a value, reaching the middle, or finding a predecessor in a singly linked list generally requires O(n) traversal. Stacks and queues are efficient when operations follow their restricted access rules (LIFO and FIFO).
