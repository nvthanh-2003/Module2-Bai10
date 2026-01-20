package PhuongThucLinkedList;

public class MyLinkedListTest {
    public static void main(String[] args) {
        MyLinkedList<String> list = new MyLinkedList<>();

        list.addFirst("Node 1");
        list.addLast("Node 3");
        list.add(1, "Node 2");

        System.out.println("Kích thước: " + list.size());
        System.out.println("Phần tử tại index 1: " + list.get(1));
        System.out.println("Có chứa 'Node 2' không? " + list.contains("Node 2"));

        list.remove(1);
        System.out.println("Sau khi xóa, size còn: " + list.size());
    }
}
