public class stringbuilder {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("Hello");
        str.append(" World");
        System.out.println(str);
        str.setCharAt(5, '2');
        System.out.println(str);
        str.append(" Goodbey");
        System.out.println(str);
        str.deleteCharAt(5);
        System.out.println(str);
        str.insert(5, ' ');
        System.out.println(str);
        StringBuilder sb = new StringBuilder("Mathematics");
        sb.reverse();
        System.out.println(sb);
    }   
}
