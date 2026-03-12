import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;

// ============================================================
//  RANK RADAR - College Recommendation System
//  Topics Covered:
//  CO1: Big-O, Omega, Theta, Sorting & Searching Algorithms
//  CO2: Doubly Linked List, Circular Linked List, Cycle Detection
//  CO3: Stack, Circular Queue, Deque, Heap, Priority Queue
//  CO4: Hash Table Chaining, Open Addressing, Java Collections
// ============================================================

// ============================================================
//  CO2: ADT - College Node (used in Doubly Linked List)
// ============================================================
class CollegeNode {
    String name;
    String region;
    String stream;
    int    cutoff;
    double rating;
    CollegeNode prev, next;

    public CollegeNode(String name, String region, String stream, int cutoff, double rating) {
        this.name   = name;
        this.region = region;
        this.stream = stream;
        this.cutoff = cutoff;
        this.rating = rating;
        this.prev   = null;
        this.next   = null;
    }

    @Override
    public String toString() {
        return String.format("%-42s | %-8s | %-13s | Cutoff: %-7d | Rating: %.1f",
                name, region, stream, cutoff, rating);
    }
}

// ============================================================
//  CO2: Doubly Linked List - College Database
//  Insert O(1), Delete O(n), Search O(n), Traverse O(n)
// ============================================================
class CollegeDoublyLinkedList {
    private CollegeNode head, tail;
    private int size;

    public CollegeDoublyLinkedList() { head = tail = null; size = 0; }

    // CO2: Insert at tail - O(1)
    public void insertAtTail(CollegeNode node) {
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail      = node;
        }
        size++;
    }

    // CO2: Delete by name - O(n)
    public boolean deleteByName(String name) {
        CollegeNode curr = head;
        while (curr != null) {
            if (curr.name.equalsIgnoreCase(name)) {
                if (curr.prev != null) curr.prev.next = curr.next; else head = curr.next;
                if (curr.next != null) curr.next.prev = curr.prev; else tail = curr.prev;
                size--;
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    // CO2: Forward traverse - O(n)
    public void traverse() {
        CollegeNode curr = head;
        int i = 1;
        while (curr != null) { System.out.println("  " + i++ + ". " + curr); curr = curr.next; }
    }

    // CO2: Reverse traverse using prev pointers - O(n)
    public void reverseTraverse() {
        CollegeNode curr = tail;
        int i = 1;
        while (curr != null) { System.out.println("  " + i++ + ". " + curr); curr = curr.prev; }
    }

    // CO2: Linear Search by stream - O(n)
    public List<CollegeNode> searchByStream(String stream) {
        List<CollegeNode> result = new ArrayList<CollegeNode>();
        CollegeNode curr = head;
        while (curr != null) {
            if (curr.stream.equalsIgnoreCase(stream)) result.add(curr);
            curr = curr.next;
        }
        return result;
    }

    // CO2: Cycle detection - Floyd's two-pointer O(n), O(1) space
    public boolean hasCycle() {
        CollegeNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public int         getSize() { return size; }
    public CollegeNode getHead() { return head; }

    // Convert to array for use with sorting algorithms
    public CollegeNode[] toArray() {
        CollegeNode[] arr  = new CollegeNode[size];
        CollegeNode   curr = head;
        for (int i = 0; i < size; i++) { arr[i] = curr; curr = curr.next; }
        return arr;
    }
}

// ============================================================
//  CO2: Circular Singly Linked List - Recent Search History
//  Auto-evicts oldest when capacity exceeded
// ============================================================
class MyCircularLinkedList {

    private static class CNode {
        String data;
        CNode  next;
        CNode(String d) { data = d; }
    }

    private CNode tail;
    private int   size;
    private final int MAX = 5;

    // CO2: Insert - O(1)
    public void insert(String data) {
        CNode n = new CNode(data);
        if (tail == null) { tail = n; tail.next = tail; }
        else { n.next = tail.next; tail.next = n; tail = n; }
        size++;
        if (size > MAX) { tail.next = tail.next.next; size--; }
    }

    // CO2: Circular traverse - O(n)
    public void display() {
        if (tail == null) { System.out.println("  (empty)"); return; }
        CNode curr = tail.next;
        int   i    = 1;
        do { System.out.println("  " + i++ + ". " + curr.data); curr = curr.next; }
        while (curr != tail.next);
    }
}

// ============================================================
//  CO3: Stack (Array-based) - Undo / Action History
//  Push O(1), Pop O(1), Peek O(1)
// ============================================================
class ActionStack {
    private String[] stack;
    private int      top;
    private final int capacity;

    public ActionStack(int capacity) {
        this.capacity = capacity;
        stack = new String[capacity];
        top   = -1;
    }

    // CO3: Push - O(1)
    public void push(String action) {
        if (top == capacity - 1) { System.arraycopy(stack, 1, stack, 0, capacity - 1); top--; }
        stack[++top] = action;
    }

    // CO3: Pop - O(1)
    public String pop()  { return isEmpty() ? null : stack[top--]; }

    // CO3: Peek - O(1)
    public String peek() { return isEmpty() ? null : stack[top];   }

    public boolean isEmpty() { return top == -1; }

    public void display() {
        if (isEmpty()) { System.out.println("  (empty)"); return; }
        for (int i = top; i >= 0; i--)
            System.out.println("  " + (top - i + 1) + ". " + stack[i]);
    }
}

// ============================================================
//  CO3: Circular Queue (Array-based) - Request Processing
//  Enqueue O(1), Dequeue O(1)
// ============================================================
class MyCircularQueue {
    private String[] queue;
    private int front, rear, size, capacity;

    public MyCircularQueue(int capacity) {
        this.capacity = capacity;
        queue = new String[capacity];
        front = rear = size = 0;
    }

    // CO3: Enqueue - O(1)
    public boolean enqueue(String item) {
        if (size == capacity) return false;
        queue[rear] = item;
        rear        = (rear + 1) % capacity;
        size++;
        return true;
    }

    // CO3: Dequeue - O(1)
    public String dequeue() {
        if (isEmpty()) return null;
        String item = queue[front];
        front = (front + 1) % capacity;
        size--;
        return item;
    }

    public boolean isEmpty() { return size == 0; }
    public int     getSize() { return size; }

    public void display() {
        if (isEmpty()) { System.out.println("  (empty)"); return; }
        int idx = front;
        for (int i = 0; i < size; i++) {
            System.out.println("  " + (i + 1) + ". " + queue[idx]);
            idx = (idx + 1) % capacity;
        }
    }
}

// ============================================================
//  CO3: Deque - Bidirectional College Navigation
//  All operations O(1) using Java ArrayDeque
// ============================================================
class CollegeDeque {
    private final Deque<CollegeNode> deque = new ArrayDeque<CollegeNode>();

    public void        addFront(CollegeNode c) { deque.addFirst(c); }
    public void        addRear(CollegeNode c)  { deque.addLast(c);  }
    public CollegeNode removeFront()           { return deque.isEmpty() ? null : deque.pollFirst(); }
    public CollegeNode removeRear()            { return deque.isEmpty() ? null : deque.pollLast();  }
    public CollegeNode peekFront()             { return deque.isEmpty() ? null : deque.peekFirst(); }
    public CollegeNode peekRear()              { return deque.isEmpty() ? null : deque.peekLast();  }
    public boolean     isEmpty()               { return deque.isEmpty(); }
    public int         size()                  { return deque.size();    }

    public void display() {
        int i = 1;
        for (CollegeNode c : deque) System.out.println("  " + i++ + ". " + c);
    }
}

// ============================================================
//  CO3: Max-Heap (Array-based) - Top Colleges by Rating
//  Insert O(log n), Extract O(log n), Peek O(1)
//  Recurrence: T(n) = T(n/2) + O(1)  =>  O(log n)
// ============================================================
class CollegeHeap {
    private CollegeNode[] heap;
    private int           size;
    private final boolean isMaxHeap;

    public CollegeHeap(int capacity, boolean isMaxHeap) {
        heap           = new CollegeNode[capacity];
        size           = 0;
        this.isMaxHeap = isMaxHeap;
    }

    private boolean compare(CollegeNode a, CollegeNode b) {
        return isMaxHeap ? a.rating > b.rating : a.cutoff < b.cutoff;
    }

    // CO3: Heapify up - O(log n)
    public void insert(CollegeNode node) {
        if (size == heap.length) return;
        heap[size] = node;
        int i = size++;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (compare(heap[i], heap[parent])) {
                CollegeNode tmp = heap[i]; heap[i] = heap[parent]; heap[parent] = tmp;
                i = parent;
            } else break;
        }
    }

    // CO3: Extract root with heapify down - O(log n)
    public CollegeNode extract() {
        if (size == 0) return null;
        CollegeNode root = heap[0];
        heap[0] = heap[--size];
        heapifyDown(0);
        return root;
    }

    private void heapifyDown(int i) {
        int best = i, left = 2*i+1, right = 2*i+2;
        if (left  < size && compare(heap[left],  heap[best])) best = left;
        if (right < size && compare(heap[right], heap[best])) best = right;
        if (best != i) {
            CollegeNode tmp = heap[i]; heap[i] = heap[best]; heap[best] = tmp;
            heapifyDown(best);
        }
    }

    // CO3 + CO4: Top-K via Java PriorityQueue - O(n log k)
    public static List<CollegeNode> topKByRating(CollegeNode[] colleges, int k) {
        PriorityQueue<CollegeNode> pq =
            new PriorityQueue<CollegeNode>(Comparator.comparingDouble(c -> c.rating));
        for (CollegeNode c : colleges) {
            pq.offer(c);
            if (pq.size() > k) pq.poll();
        }
        List<CollegeNode> result = new ArrayList<CollegeNode>(pq);
        result.sort((a, b) -> Double.compare(b.rating, a.rating));
        return result;
    }

    public CollegeNode peek()    { return size > 0 ? heap[0] : null; }
    public boolean     isEmpty() { return size == 0; }
    public int         getSize() { return size; }
}

// ============================================================
//  CO4: Hash Table with Chaining - Region -> Colleges
//  Uses java.util.LinkedList for chaining buckets
//  Average O(1) insert/lookup, O(n) worst case
// ============================================================
class HashTableChaining {
    private static final int TABLE_SIZE = 16;
    private LinkedList<CollegeNode>[] table;

    @SuppressWarnings("unchecked")
    public HashTableChaining() {
        table = (LinkedList<CollegeNode>[]) new LinkedList[TABLE_SIZE];
        for (int i = 0; i < TABLE_SIZE; i++)
            table[i] = new LinkedList<CollegeNode>();
    }

    // CO4: Polynomial rolling hash - O(k) where k = key length
    private int hash(String key) {
        int h = 0;
        for (char c : key.toLowerCase().toCharArray())
            h = (h * 31 + c) % TABLE_SIZE;
        return Math.abs(h);
    }

    // CO4: Insert - O(1) average
    public void insert(CollegeNode college) {
        table[hash(college.region)].add(college);
    }

    // CO4: Lookup by region - O(1) average
    public List<CollegeNode> getByRegion(String region) {
        List<CollegeNode> result = new ArrayList<CollegeNode>();
        for (CollegeNode c : table[hash(region)])
            if (c.region.equalsIgnoreCase(region)) result.add(c);
        return result;
    }

    public void displayTable() {
        for (int i = 0; i < TABLE_SIZE; i++) {
            if (!table[i].isEmpty()) {
                System.out.print("  Bucket[" + i + "]: ");
                for (CollegeNode c : table[i]) System.out.print(c.name + " -> ");
                System.out.println("null");
            }
        }
    }
}

// ============================================================
//  CO4: Hash Table with Open Addressing (Linear Probing)
//  Average O(1), Worst O(n); uses lazy deletion flag
// ============================================================
class HashTableOpenAddressing {
    private static final int SIZE = 31;
    private CollegeNode[] table;
    private boolean[]     deleted;

    public HashTableOpenAddressing() {
        table   = new CollegeNode[SIZE];
        deleted = new boolean[SIZE];
    }

    private int hash(String key) {
        int h = 0;
        for (char c : key.toLowerCase().toCharArray()) h = (h * 37 + c) % SIZE;
        return Math.abs(h);
    }

    // CO4: Insert with linear probing - O(1) amortized
    public boolean insert(CollegeNode college) {
        int idx = hash(college.name);
        for (int i = 0; i < SIZE; i++) {
            int probe = (idx + i) % SIZE;
            if (table[probe] == null || deleted[probe]) {
                table[probe] = college; deleted[probe] = false; return true;
            }
        }
        return false;
    }

    // CO4: Search with linear probing - O(1) average
    public CollegeNode search(String name) {
        int idx = hash(name);
        for (int i = 0; i < SIZE; i++) {
            int probe = (idx + i) % SIZE;
            if (table[probe] == null && !deleted[probe]) return null;
            if (table[probe] != null && !deleted[probe]
                    && table[probe].name.equalsIgnoreCase(name)) return table[probe];
        }
        return null;
    }

    // CO4: Lazy delete - O(1) average
    public boolean delete(String name) {
        int idx = hash(name);
        for (int i = 0; i < SIZE; i++) {
            int probe = (idx + i) % SIZE;
            if (table[probe] == null && !deleted[probe]) return false;
            if (table[probe] != null && table[probe].name.equalsIgnoreCase(name)) {
                deleted[probe] = true; table[probe] = null; return true;
            }
        }
        return false;
    }
}

// ============================================================
//  CO1: All Sorting Algorithms
// ============================================================
class SortingAlgorithms {

    // CO1: Bubble Sort - O(n^2) time, O(1) space
    //      Best case O(n) with early exit on sorted input
    public static void bubbleSort(CollegeNode[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].cutoff > arr[j+1].cutoff) {
                    CollegeNode tmp = arr[j]; arr[j] = arr[j+1]; arr[j+1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // CO1: Selection Sort - O(n^2) all cases, O(1) space
    //      Minimises number of swaps compared to bubble sort
    public static void selectionSort(CollegeNode[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < n; j++)
                if (arr[j].rating > arr[maxIdx].rating) maxIdx = j;
            CollegeNode tmp = arr[i]; arr[i] = arr[maxIdx]; arr[maxIdx] = tmp;
        }
    }

    // CO1: Insertion Sort - O(n^2) worst, O(n) best
    //      Best choice for nearly-sorted or small arrays
    public static void insertionSort(CollegeNode[] arr) {
        for (int i = 1; i < arr.length; i++) {
            CollegeNode key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].cutoff > key.cutoff) arr[j+1] = arr[j--];
            arr[j+1] = key;
        }
    }

    // CO1: Merge Sort - O(n log n) all cases, O(n) space
    //      Recurrence: T(n) = 2T(n/2) + O(n)  =>  O(n log n) by Master Theorem
    public static void mergeSort(CollegeNode[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(CollegeNode[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1, n2 = right - mid;
        CollegeNode[] L = new CollegeNode[n1], R = new CollegeNode[n2];
        System.arraycopy(arr, left,    L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) arr[k++] = L[i].cutoff <= R[j].cutoff ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // CO1: Quick Sort - O(n log n) avg, O(n^2) worst, O(log n) stack space
    //      Recurrence: T(n) = T(k) + T(n-k-1) + O(n)
    public static void quickSort(CollegeNode[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(CollegeNode[] arr, int low, int high) {
        double pivot = arr[high].rating;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].rating >= pivot) {
                i++;
                CollegeNode tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
            }
        }
        CollegeNode tmp = arr[i+1]; arr[i+1] = arr[high]; arr[high] = tmp;
        return i + 1;
    }
}

// ============================================================
//  CO1: Searching Algorithms
// ============================================================
class SearchingAlgorithms {

    // CO1: Linear Search - O(n) time, O(1) space
    public static int linearSearch(CollegeNode[] arr, int targetCutoff) {
        for (int i = 0; i < arr.length; i++)
            if (arr[i].cutoff == targetCutoff) return i;
        return -1;
    }

    // CO1: Binary Search - O(log n) time, O(1) space
    //      Array must be sorted by cutoff
    //      Recurrence: T(n) = T(n/2) + O(1)  =>  O(log n)
    public static int binarySearch(CollegeNode[] arr, int targetCutoff) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if      (arr[mid].cutoff == targetCutoff) return mid;
            else if (arr[mid].cutoff <  targetCutoff) low  = mid + 1;
            else                                       high = mid - 1;
        }
        return -1;
    }

    // Find eligible colleges whose cutoff >= userRank
    public static List<CollegeNode> findEligible(CollegeNode[] sorted, int userRank) {
        List<CollegeNode> eligible = new ArrayList<CollegeNode>();
        for (CollegeNode c : sorted) if (c.cutoff >= userRank) eligible.add(c);
        return eligible;
    }
}

// ============================================================
//  CO4: Analytics using Java Collections
//       HashMap O(1), TreeMap O(log n), Queue, Set, PQ
// ============================================================
class CollegeAnalytics {
    // CO4: HashMap - stream -> colleges
    private Map<String, List<CollegeNode>> streamMap = new HashMap<String, List<CollegeNode>>();
    // CO4: TreeMap - region -> colleges (sorted keys)
    private Map<String, List<CollegeNode>> regionMap = new TreeMap<String, List<CollegeNode>>();

    public void addCollege(CollegeNode c) {
        if (!streamMap.containsKey(c.stream.toLowerCase()))
            streamMap.put(c.stream.toLowerCase(), new ArrayList<CollegeNode>());
        streamMap.get(c.stream.toLowerCase()).add(c);

        if (!regionMap.containsKey(c.region.toLowerCase()))
            regionMap.put(c.region.toLowerCase(), new ArrayList<CollegeNode>());
        regionMap.get(c.region.toLowerCase()).add(c);
    }

    public List<CollegeNode> getByStream(String stream) {
        List<CollegeNode> r = streamMap.get(stream.toLowerCase());
        return r != null ? r : new ArrayList<CollegeNode>();
    }

    public List<CollegeNode> getByRegion(String region) {
        List<CollegeNode> r = regionMap.get(region.toLowerCase());
        return r != null ? r : new ArrayList<CollegeNode>();
    }

    // CO3 + CO4: Recommend using Queue (ArrayDeque) + PriorityQueue
    public List<CollegeNode> recommendColleges(String stream, String region,
                                                int userRank, int age) {
        // CO3: Queue backed by ArrayDeque - O(1) enqueue/dequeue
        Queue<CollegeNode> queue = new ArrayDeque<CollegeNode>();

        List<CollegeNode> streamColleges = getByStream(stream);
        List<CollegeNode> regionColleges = getByRegion(region);

        // CO4: HashSet for O(1) duplicate detection
        Set<String> added = new HashSet<String>();

        // Priority 1: region + stream match
        for (CollegeNode c : streamColleges) {
            if (c.region.equalsIgnoreCase(region) && c.cutoff >= userRank) {
                queue.offer(c); added.add(c.name);
            }
        }
        // Priority 2: stream only
        for (CollegeNode c : streamColleges) {
            if (!added.contains(c.name) && c.cutoff >= userRank) {
                queue.offer(c); added.add(c.name);
            }
        }
        // Priority 3: region only
        for (CollegeNode c : regionColleges) {
            if (!added.contains(c.name) && c.cutoff >= userRank) {
                queue.offer(c);
            }
        }

        // CO3: Sort by rating using Java PriorityQueue (max-heap) - O(n log n)
        PriorityQueue<CollegeNode> topPQ =
            new PriorityQueue<CollegeNode>((a, b) -> Double.compare(b.rating, a.rating));
        for (CollegeNode c : queue) topPQ.offer(c);
        return new ArrayList<CollegeNode>(topPQ);
    }
}

// ============================================================
//  Student ADT
// ============================================================
class Student {
    String name, examName, region, preferredStream;
    int    age, rank;

    public Student(String name, int age, String examName,
                   int rank, String region, String stream) {
        this.name            = name;
        this.age             = age;
        this.examName        = examName;
        this.rank            = rank;
        this.region          = region;
        this.preferredStream = stream;
    }

    @Override
    public String toString() {
        return String.format("Name: %s | Age: %d | Exam: %s | Rank: %d | Region: %s | Stream: %s",
                name, age, examName, rank, region, preferredStream);
    }
}

// ============================================================
//  MAIN CLASS - RankRadar
// ============================================================
public class RankRadar {

    // CO1: Empirical time measurement utility
    static long measureTime(Runnable fn) {
        long start = System.nanoTime(); fn.run(); return System.nanoTime() - start;
    }

    static void printBanner() {
        System.out.println("\n==============================================================");
        System.out.println("        RANK RADAR  -  College Recommendation System         ");
        System.out.println("        Powered by Data Structures & Algorithms              ");
        System.out.println("==============================================================\n");
    }

    static void printSection(String title) {
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("  " + title);
        System.out.println("--------------------------------------------------------------");
    }

    static void seedDatabase(CollegeDoublyLinkedList dll,
                              HashTableChaining       htChain,
                              HashTableOpenAddressing htOpen,
                              CollegeAnalytics        analytics) {
        Object[][] data = {
            {"IIT Bombay",               "West",  "Engineering",   500,  9.8},
            {"IIT Delhi",                "North", "Engineering",   600,  9.7},
            {"IIT Madras",               "South", "Engineering",   700,  9.6},
            {"IIT Kharagpur",            "East",  "Engineering",   800,  9.5},
            {"NIT Trichy",               "South", "Engineering",  3000,  8.9},
            {"NIT Warangal",             "South", "Engineering",  3500,  8.8},
            {"AIIMS Delhi",              "North", "Medical",        50,  9.9},
            {"AIIMS Mumbai",             "West",  "Medical",        80,  9.7},
            {"CMC Vellore",              "South", "Medical",       200,  9.5},
            {"Kasturba Medical College", "South", "Medical",       500,  9.2},
            {"IIM Ahmedabad",            "West",  "Management",     99,  9.8},
            {"IIM Bangalore",            "South", "Management",     99,  9.7},
            {"IIM Calcutta",             "East",  "Management",     98,  9.6},
            {"XLRI Jamshedpur",          "East",  "Management",     95,  9.1},
            {"BITS Pilani",              "North", "Engineering",  1500,  9.2},
            {"VIT Vellore",              "South", "Engineering", 10000,  8.2},
            {"Manipal University",       "South", "Engineering", 15000,  8.0},
            {"SRM Institute",            "South", "Engineering", 20000,  7.8},
            {"Symbiosis Pune",           "West",  "Management",     85,  8.5},
            {"NMIMS Mumbai",             "West",  "Management",     80,  8.6},
            {"BHU Varanasi",             "North", "Engineering",  5000,  8.3},
            {"Jadavpur University",      "East",  "Engineering",  4000,  8.4},
            {"Anna University",          "South", "Engineering",  6000,  8.1},
            {"Delhi University",         "North", "Arts",           70,  8.7},
            {"JNU Delhi",                "North", "Arts",           60,  8.9},
            {"Presidency College",       "East",  "Arts",           65,  8.5},
            {"Miranda House",            "North", "Arts",           80,  8.8},
        };

        for (Object[] row : data) {
            CollegeNode node = new CollegeNode(
                (String) row[0], (String) row[1], (String) row[2],
                (int)    row[3], (double) row[4]);
            dll.insertAtTail(node);     // CO2: Doubly Linked List
            htChain.insert(node);       // CO4: Hash Table Chaining
            htOpen.insert(node);        // CO4: Hash Table Open Addressing
            analytics.addCollege(node); // CO4: Java Collections
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        printBanner();

        // --- Initialise all data structures ---
        CollegeDoublyLinkedList dll       = new CollegeDoublyLinkedList(); // CO2
        HashTableChaining       htChain   = new HashTableChaining();       // CO4
        HashTableOpenAddressing htOpen    = new HashTableOpenAddressing(); // CO4
        CollegeAnalytics        analytics = new CollegeAnalytics();        // CO4
        ActionStack             history   = new ActionStack(10);           // CO3
        MyCircularQueue         reqQueue  = new MyCircularQueue(20);       // CO3
        MyCircularLinkedList    recent    = new MyCircularLinkedList();     // CO2
        CollegeDeque            navDeque  = new CollegeDeque();            // CO3

        seedDatabase(dll, htChain, htOpen, analytics);

        // ----------------------------------------------------------
        //  STEP 1: Collect Student Info
        // ----------------------------------------------------------
        printSection("STUDENT INFORMATION");

        System.out.print("  Enter your name         : ");
        String name = sc.nextLine().trim();

        System.out.print("  Enter your age          : ");
        int age = Integer.parseInt(sc.nextLine().trim());

        System.out.println("  Exams : JEE | NEET | CAT | GATE | CUET");
        System.out.print("  Enter exam name         : ");
        String examName = sc.nextLine().trim();

        System.out.print("  Enter your rank         : ");
        int rank = Integer.parseInt(sc.nextLine().trim());

        System.out.println("  Regions : North | South | East | West");
        System.out.print("  Enter preferred region  : ");
        String region = sc.nextLine().trim();

        System.out.println("  Streams : Engineering | Medical | Management | Arts");
        System.out.print("  Enter preferred stream  : ");
        String stream = sc.nextLine().trim();

        Student student = new Student(name, age, examName, rank, region, stream);
        history.push("Search: " + name + " Rank:" + rank + " " + stream); // CO3
        reqQueue.enqueue(name + " - " + examName + " Rank " + rank);       // CO3
        recent.insert(name + " (" + stream + ", " + region + ")");         // CO2

        System.out.println("\n  Profile : " + student);

        // ----------------------------------------------------------
        //  STEP 2: Recommendations [CO4 + CO3]
        // ----------------------------------------------------------
        printSection("COLLEGE RECOMMENDATIONS  [CO4: HashMap + CO3: PriorityQueue]");

        long recTime = measureTime(() ->
                analytics.recommendColleges(stream, region, rank, age)); // CO1: timing
        List<CollegeNode> recs = analytics.recommendColleges(stream, region, rank, age);

        System.out.println("  Empirical time : " + recTime + " ns  [CO1: Measurement]");

        if (recs.isEmpty()) {
            System.out.println("  No colleges found. Try a higher rank or different stream.");
        } else {
            System.out.println("\n  Recommendations for " + name + " (Rank: " + rank + "):");
            System.out.println("  " + "-".repeat(88));
            System.out.printf("  %-3s %-40s %-9s %-13s %-8s %s%n",
                    "#", "College", "Region", "Stream", "Cutoff", "Rating");
            System.out.println("  " + "-".repeat(88));
            int num = 1;
            for (CollegeNode c : recs) {
                System.out.printf("  %-3d %-40s %-9s %-13s %-8d %.1f%n",
                        num++, c.name, c.region, c.stream, c.cutoff, c.rating);
                navDeque.addRear(c); // CO3: load into Deque for navigation
            }
        }

        // ----------------------------------------------------------
        //  STEP 3: Sorting  [CO1]
        // ----------------------------------------------------------
        printSection("SORTING ALGORITHMS  [CO1: Big-O Analysis]");
        CollegeNode[] all = dll.toArray();

        CollegeNode[] m = all.clone();
        long ms = measureTime(() -> SortingAlgorithms.mergeSort(m, 0, m.length - 1));
        System.out.println("  Merge Sort    (cutoff ASC)  : O(n log n)      | " + ms + " ns");

        CollegeNode[] q = all.clone();
        long qs = measureTime(() -> SortingAlgorithms.quickSort(q, 0, q.length - 1));
        System.out.println("  Quick Sort    (rating DESC) : O(n log n) avg  | " + qs + " ns");

        CollegeNode[] ins = all.clone();
        long is = measureTime(() -> SortingAlgorithms.insertionSort(ins));
        System.out.println("  Insertion Sort(cutoff)      : O(n^2)           | " + is + " ns");

        CollegeNode[] bub = all.clone();
        long bs = measureTime(() -> SortingAlgorithms.bubbleSort(bub));
        System.out.println("  Bubble Sort   (cutoff)      : O(n^2)           | " + bs + " ns");

        CollegeNode[] sel = all.clone();
        long ss = measureTime(() -> SortingAlgorithms.selectionSort(sel));
        System.out.println("  Selection Sort(rating)      : O(n^2)           | " + ss + " ns");

        System.out.println("\n  Sorted by Cutoff (Merge Sort result):");
        System.out.printf("  %-3s %-40s %s%n", "#", "College", "Cutoff");
        System.out.println("  " + "-".repeat(52));
        for (int i = 0; i < m.length; i++)
            System.out.printf("  %-3d %-40s %d%n", i+1, m[i].name, m[i].cutoff);

        // ----------------------------------------------------------
        //  STEP 4: Searching  [CO1]
        // ----------------------------------------------------------
        printSection("SEARCHING ALGORITHMS  [CO1: Linear O(n) vs Binary O(log n)]");

        List<CollegeNode> eligible = SearchingAlgorithms.findEligible(m, rank);
        System.out.println("  Eligible colleges (cutoff >= " + rank + "): " + eligible.size());

        int li = SearchingAlgorithms.linearSearch(m, rank);
        System.out.println("  Linear Search  cutoff=" + rank
                + " : " + (li >= 0 ? m[li].name : "not found") + "  [O(n)]");

        int bi = SearchingAlgorithms.binarySearch(m, rank);
        System.out.println("  Binary Search  cutoff=" + rank
                + " : " + (bi >= 0 ? m[bi].name : "not found") + "  [O(log n)]");

        // ----------------------------------------------------------
        //  STEP 5: Hash Table  [CO4]
        // ----------------------------------------------------------
        printSection("HASH TABLE - REGION LOOKUP  [CO4: Chaining & Open Addressing]");

        List<CollegeNode> regionResult = htChain.getByRegion(region);
        System.out.println("  Chaining -> " + regionResult.size()
                + " colleges in [" + region + "]  [O(1) avg]");
        for (CollegeNode c : regionResult) System.out.println("    * " + c.name);

        CollegeNode found = htOpen.search("IIT Bombay");
        System.out.println("\n  Open Addressing -> 'IIT Bombay': "
                + (found != null ? "Found" : "Not Found") + "  [O(1) avg]");

        // ----------------------------------------------------------
        //  STEP 6: Heap  [CO3]
        // ----------------------------------------------------------
        printSection("HEAP & PRIORITY QUEUE  [CO3: Insert/Extract O(log n)]");

        CollegeHeap maxHeap = new CollegeHeap(60, true);
        for (CollegeNode c : all) maxHeap.insert(c);

        System.out.println("  Max-Heap Top 5 by Rating:");
        for (int i = 0; i < 5 && !maxHeap.isEmpty(); i++) {
            CollegeNode top = maxHeap.extract();
            System.out.printf("  %d. %-38s Rating: %.1f%n", i+1, top.name, top.rating);
        }

        List<CollegeNode> topK = CollegeHeap.topKByRating(
                analytics.getByStream(stream).toArray(new CollegeNode[0]), 3);
        System.out.println("\n  Java PriorityQueue Top-3 in [" + stream + "]:");
        for (CollegeNode c : topK)
            System.out.printf("    * %-38s Rating: %.1f%n", c.name, c.rating);

        // ----------------------------------------------------------
        //  STEP 7: Stack  [CO3]
        // ----------------------------------------------------------
        printSection("ACTION STACK - HISTORY  [CO3: Push/Pop O(1)]");
        history.push("Viewed recommendations: " + stream);
        history.push("Filtered region: " + region);
        history.push("Applied rating sort");
        System.out.println("  History (LIFO order):");
        history.display();
        System.out.println("  Undo last: " + history.pop());

        // ----------------------------------------------------------
        //  STEP 8: Circular Queue  [CO3]
        // ----------------------------------------------------------
        printSection("CIRCULAR QUEUE - REQUEST QUEUE  [CO3: O(1) enqueue/dequeue]");
        System.out.println("  Pending requests:");
        reqQueue.display();
        System.out.println("  Processed: " + reqQueue.dequeue());

        // ----------------------------------------------------------
        //  STEP 9: Deque  [CO3]
        // ----------------------------------------------------------
        printSection("DEQUE - BIDIRECTIONAL NAVIGATION  [CO3: O(1) both ends]");
        System.out.println("  First college : " + (navDeque.peekFront() != null ? navDeque.peekFront().name : "N/A"));
        System.out.println("  Last  college : " + (navDeque.peekRear()  != null ? navDeque.peekRear().name  : "N/A"));

        // ----------------------------------------------------------
        //  STEP 10: DLL  [CO2]
        // ----------------------------------------------------------
        printSection("DOUBLY LINKED LIST OPS  [CO2]");
        System.out.println("  Total colleges : " + dll.getSize());
        System.out.println("  Cycle detected : " + dll.hasCycle() + "  [Floyd O(n)]");
        System.out.println("  In stream [" + stream + "] : " + dll.searchByStream(stream).size());

        // ----------------------------------------------------------
        //  STEP 11: Circular Linked List  [CO2]
        // ----------------------------------------------------------
        printSection("CIRCULAR LINKED LIST - RECENT SEARCHES  [CO2]");
        recent.display();

        // ----------------------------------------------------------
        //  STEP 12: Complexity Table  [CO1]
        // ----------------------------------------------------------
        printSection("ASYMPTOTIC COMPLEXITY SUMMARY  [CO1: Big-O, Omega, Theta]");
        System.out.println("  Algorithm / Structure     | Best Omega  | Avg Theta   | Worst O     | Space");
        System.out.println("  --------------------------+-------------+-------------+-------------+--------");
        System.out.println("  Linear Search             | O(1)        | O(n)        | O(n)        | O(1)");
        System.out.println("  Binary Search             | O(1)        | O(log n)    | O(log n)    | O(1)");
        System.out.println("  Bubble Sort               | O(n)        | O(n^2)      | O(n^2)      | O(1)");
        System.out.println("  Selection Sort            | O(n^2)      | O(n^2)      | O(n^2)      | O(1)");
        System.out.println("  Insertion Sort            | O(n)        | O(n^2)      | O(n^2)      | O(1)");
        System.out.println("  Merge Sort                | O(n log n)  | O(n log n)  | O(n log n)  | O(n)");
        System.out.println("  Quick Sort                | O(n log n)  | O(n log n)  | O(n^2)      | O(log n)");
        System.out.println("  Hash Table (Chaining)     | O(1)        | O(1)        | O(n)        | O(n)");
        System.out.println("  Hash Table (Open Addr.)   | O(1)        | O(1)        | O(n)        | O(n)");
        System.out.println("  Heap Insert / Extract     | O(1)        | O(log n)    | O(log n)    | O(n)");
        System.out.println("  DLL Insert / Search       | O(1)        | O(1)/O(n)   | O(n)        | O(n)");
        System.out.println("  Stack / Queue ops         | O(1)        | O(1)        | O(1)        | O(n)");

        // ----------------------------------------------------------
        //  FINAL SUMMARY
        // ----------------------------------------------------------
        System.out.println("\n==============================================================");
        System.out.println("                      FINAL SUMMARY                         ");
        System.out.println("==============================================================");
        System.out.printf("  Student  : %s  (Age: %d)%n", name, age);
        System.out.printf("  Exam     : %-10s  Rank   : %d%n", examName, rank);
        System.out.printf("  Stream   : %-10s  Region : %s%n", stream, region);
        System.out.printf("  Total Recommendations : %d%n", recs.size());
        System.out.println("==============================================================\n");

        sc.close();
    }
}