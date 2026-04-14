public class WrapperDemo {
    void main() {
        // Primitive type integer
        int x = 10;

        // Wrapper type Integer
        Integer y = 10;

        // Boxing
        int val1 = 10;
        Integer obj1 = Integer.valueOf(10);
        
        // Auto-Boxing
        int val2 = 10;
        Integer obj2 = val2;    // Under the hood: Integer obj2 = Integer.valueOf(val2);

        // Unboxing
        Integer obj3 = Integer.valueOf(10);
        int val3 = obj3.intValue();

        // Auto-Unboxing 
        Integer obj4 = Integer.valueOf(10);
        int val4 = obj4;        // Under the hood: int val4 = obj4.intValue();

        // Don't Auto-Unbox nulls
        Integer obj5 = null;
        int val5 = obj5.intValue();        // NPE
    }
}
