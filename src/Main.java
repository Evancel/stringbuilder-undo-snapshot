public class Main {
    public static void main(String[] args) {
        MyStringBuilder sb = new MyStringBuilder("Hello");

        sb.append(", world");
        System.out.println(sb);
        // Hello, world

        sb.append("!");
        System.out.println(sb);
        // Hello, world!

        sb.undo();
        System.out.println(sb);
        // Hello, world

        sb.undo();
        System.out.println(sb);
        // Hello
    }
}
