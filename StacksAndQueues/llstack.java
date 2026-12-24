public class llstack {

    private class Node {

        String item;
        Node next;
    }

    private Node first = null;

    public boolean isEmpty() {
        return first == null;
    }

    public void push(String item) {
        Node Oldfirst = first;
        first = new Node();

        first.item = item;
        first.next = Oldfirst;
    }

    public String pop() {
        String item = first.item;
        first = first.next;
        return item;
    }
}
