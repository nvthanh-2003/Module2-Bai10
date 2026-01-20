package ArrayList;

public class MyListTest {
    public static void main(String[] args) {

        MyList<String> list = new MyList<>();

        list.add("Java");
        list.add("PHP");
        list.add("C#");
        list.add(1, "Python");

        System.out.println("Kích thước hiện tại: " + list.size());

        System.out.println("Phần tử tại index 1: " + list.get(1));

        System.out.println("Có chứa 'Java' không? " + list.contains("Java"));
        System.out.println("Vị trí của 'C#': " + list.indexOf("C#"));

        String removed = list.remove(2);
        System.out.println("Đã xóa phần tử: " + removed);
        System.out.println("Kích thước sau khi xóa: " + list.size());

        list.clear();
        System.out.println("Kích thước sau khi clear: " + list.size());
    }
}