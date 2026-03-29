package lr09;

class Node {
    public int value;
    public Node next;

    public Node(int value, Node next) {
        this.value = value;
        this.next = next;
    }
}

public class task4 {

    public static void main(String[] args) {

        // Создание узлов
        Node node0 = new Node(0, null);
        Node node1 = new Node(1, null);
        Node node2 = new Node(2, null);
        Node node3 = new Node(3, null);

        // Связывание узлов в список
        node0.next = node1;
        node1.next = node2;
        node2.next = node3;

        // Вывод списка
        Node ref = node0;
        System.out.println("Однонаправленный список:");
        while (ref != null) {
            System.out.print("Node(value=" + ref.value + ") -> ");
            ref = ref.next;
        }

    }
}