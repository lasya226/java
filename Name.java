public class Name{
    public static void main(String[] args){
        String name = "This is a string";
        System.out.println(name.toUpperCase());
        //uppercase
        String s = name.toLowerCase();
        System.out.println(s);
        //lowercase
        int i = name.length();
        System.out.println(i);
        //length
        System.out.println(name.isEmpty());
        //return true or false
        char c = name.charAt(0);
        System.out.println(c);
        //returns character
        System.out.println(name.indexOf('i'));
        //index value
        System.out.println(name.lastIndexOf('i'));
        //index of last character
        String s1 = name.concat(" name ");
        System.err.println(s1);
        //using concat method
        System.out.println(name + " " + s);
        //using operator
        System.out.println(name + (5+3));
        // adding number to a string
        System.out.println("hello".concat("world"));
        //concat using strings
        String s2 = new String("This is a string");
        System.out.println(s2);
        //it refers as new value
        String s3 = s1 + i;
        System.out.println(s3);
        // we can print a string and integer together

    }
}