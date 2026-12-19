import java.util.ArrayList;

public class MinHeap {
    private ArrayList<Edge> heap = new ArrayList<Edge>();

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void insert(Edge edge) {
        heap.add(edge);
        int i = heap.size() - 1;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(parent).weight <= heap.get(i).weight) break;
            swap(parent, i);
            i = parent;
        }
    }

    public Edge extractMin() {
        if (heap.isEmpty()) return null;
        Edge minimum = heap.get(0);
        Edge last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            int i = 0;
            while (true) {
                int left = 2 * i + 1;
                int right = 2 * i + 2;
                int smallest = i;

                if (left < heap.size() &&
                    heap.get(left).weight < heap.get(smallest).weight) smallest = left;
                if (right < heap.size() &&
                    heap.get(right).weight < heap.get(smallest).weight) smallest = right;

                if (smallest == i) break;
                swap(i, smallest);
                i = smallest;
            }
        }
        return minimum;
    }

    private void swap(int a, int b) {
        Edge temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }
}
