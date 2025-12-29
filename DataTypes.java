public class DataTypes {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
//Java has two categories of data types: Primitive and Reference/Non-Primitive.
// 1. Primitive Data Types (8 types)

// a) Integer Types
// byte   b = 100;      // 1 byte  (-128 to 127)
// short  s = 10000;    // 2 bytes (-32,768 to 32,767)
// int    i = 100000;   // 4 bytes (-2^31 to 2^31-1)
// long   l = 100000L;  // 8 bytes (-2^63 to 2^63-1)

// b) Floating-Point Types
// float  f = 10.5f;    // 4 bytes (6-7 decimal digits)
// double d = 10.5;     // 8 bytes (15 decimal digits)

// c) Character Type
// char   c = 'A';      // 2 bytes (0 to 65,535)
// char   unicode = '\u0041';  // Unicode for 'A'

// d)Boolean Type
// boolean flag = true; // 1 bit (true or false)


// 2. Reference Data Types

// a)Class Types
// String str = "Hello";  // String is a class
// Integer num = 10;      // Wrapper class

// b)Array Types
// int[] numbers = {1, 2, 3};
// String[] names = new String[5];

//c) Interface Types
// List<String> list = new ArrayList<>();
// Map<String, Integer> map = new HashMap<>();