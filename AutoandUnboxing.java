import java.util.Arrays;

public class AutoandUnboxing {
    public static void main(String[] args) {
        Integer[] wrapper = new Integer[5];
        wrapper[0] =50;
        System.out.println(Arrays.toString(wrapper));
        System.out.println(wrapper[0].getClass().getName());
    }
}
