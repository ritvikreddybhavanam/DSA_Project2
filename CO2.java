import java.util.*;

// -------------------- B-TREE --------------------
class BTree {
    TreeMap<Integer, String> books = new TreeMap<>();

    void insert(int id, String title) {
        books.put(id, title);
    }

    void search(int id) {
        if (books.containsKey(id))
            System.out.println("Book Found: " + books.get(id));
        else
            System.out.println("Book Not Found");
    }

    void display() {
        System.out.println("\nB-Tree Book Index:");
        for (Map.Entry<Integer, String> e : books.entrySet())
            System.out.println("BookID: " + e.getKey() + " Title: " + e.getValue());
    }
}

// -------------------- B+ TREE --------------------
class BPlusTree {
    TreeMap<Integer, List<String>> yearIndex = new TreeMap<>();

    void insert(int year, String book) {
        yearIndex.putIfAbsent(year, new ArrayList<>());
        yearIndex.get(year).add(book);
    }

    void rangeQuery(int start, int end) {
        System.out.println("\nBooks Between Years " + start + " and " + end);

        for (Map.Entry<Integer, List<String>> e :
                yearIndex.subMap(start, true, end, true).entrySet()) {

            System.out.println("Year: " + e.getKey());

            for (String book : e.getValue())
                System.out.println("   " + book);
        }
    }
}

// -------------------- SEGMENT TREE --------------------
class SegmentTree {

    int[] tree;
    int n;

    SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 1, 0, n - 1);
    }

    void build(int[] arr, int node, int start, int end) {

        if (start == end)
            tree[node] = arr[start];
        else {
            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
                + query(2 * node + 1, mid + 1, end, l, r);
    }

    int getBorrowTrend(int l, int r) {
        return query(1, 0, n - 1, l, r);
    }
}

// -------------------- FENWICK TREE --------------------
class FenwickTree {

    int[] bit;
    int n;

    FenwickTree(int n) {
        this.n = n;
        bit = new int[n + 1];
    }

    void update(int index, int value) {

        while (index <= n) {
            bit[index] += value;
            index += index & (-index);
        }
    }

    int query(int index) {

        int sum = 0;

        while (index > 0) {
            sum += bit[index];
            index -= index & (-index);
        }

        return sum;
    }

    int rangeSum(int l, int r) {
        return query(r) - query(l - 1);
    }
}

// -------------------- MAIN PROGRAM --------------------
public class CO2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BTree btree = new BTree();
        BPlusTree bplus = new BPlusTree();

        int borrowData[] = {12, 18, 25, 15, 20, 30, 28};

        SegmentTree segmentTree = new SegmentTree(borrowData);

        FenwickTree fenwick = new FenwickTree(borrowData.length);

        for (int i = 0; i < borrowData.length; i++)
            fenwick.update(i + 1, borrowData[i]);

        while (true) {

            System.out.println("\n===== LibraryNet CO2 =====");
            System.out.println("1. Insert Book (B-Tree)");
            System.out.println("2. Search Book (B-Tree)");
            System.out.println("3. Display Catalog (B-Tree)");
            System.out.println("4. Insert Publication Year (B+ Tree)");
            System.out.println("5. Publication Year Range Query");
            System.out.println("6. Borrow Trend Analytics (Segment Tree)");
            System.out.println("7. Cumulative Borrow Statistics (Fenwick)");
            System.out.println("8. Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Book Title: ");
                    String title = sc.nextLine();

                    btree.insert(id, title);

                    System.out.println("Inserted Successfully");
                    break;

                case 2:

                    System.out.print("Enter Book ID: ");
                    int sid = sc.nextInt();

                    btree.search(sid);
                    break;

                case 3:

                    btree.display();
                    break;

                case 4:

                    System.out.print("Publication Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Book Name: ");
                    String book = sc.nextLine();

                    bplus.insert(year, book);

                    System.out.println("Inserted");
                    break;

                case 5:

                    System.out.print("Start Year: ");
                    int start = sc.nextInt();

                    System.out.print("End Year: ");
                    int end = sc.nextInt();

                    bplus.rangeQuery(start, end);
                    break;

                case 6:

                    System.out.print("Start Month Index (0-6): ");
                    int l = sc.nextInt();

                    System.out.print("End Month Index (0-6): ");
                    int r = sc.nextInt();

                    System.out.println(
                            "Borrow Trend Total = "
                                    + segmentTree.getBorrowTrend(l, r));

                    break;

                case 7:

                    System.out.print("Enter Month Number (1-7): ");
                    int month = sc.nextInt();

                    System.out.println(
                            "Cumulative Borrowings = "
                                    + fenwick.query(month));

                    break;

                case 8:

                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}