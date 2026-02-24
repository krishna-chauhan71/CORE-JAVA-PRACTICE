package  com.company;
public class kc_14_string_methods {
    public static void main(String[] args) {
        String name = "Harry";
//        String name = new String("Harry");
//        System.out.println(name);

//        ....first method
        int value = name.length();
        System.out.println(value);

//        ..second method
        System.out.println(name.toLowerCase());
//        ...third method
        System.out.println(name.toUpperCase());
//        ...fourth method
        String nonTrimmedString ="    HARRY   ";
        System.out.println(nonTrimmedString);
        String TrimmedString ="    HARRY   ";
        System.out.println(TrimmedString.trim());

//        ...fifth method
        System.out.println(name.substring(2));

//        ..sixth method
        System.out.println(name.substring(2,4));
//        ..seventh method
        System.out.println(name.replace('r','p'));
//        ...eight method
        System.out.println(name.startsWith("Ha"));
//        ...ninth method
        System.out.println(name.endsWith("ry"));
//        ...tenth method
        System.out.println(name.charAt(4));
//        ...eleventh method
        System.out.println(name.indexOf("H"));
//        ..twelve method
        System.out.println(name.indexOf("s",3)); //jab char mathch nhi hoga to -1 return hoga
        System.out.println(name.indexOf("r",3));
//        ...Thirtheen method
        System.out.println(name.lastIndexOf("k"));
        System.out.println(name.lastIndexOf("y"));

//        ...fourtheen method
        System.out.println(name.lastIndexOf("r",3));
//        ...fifteen method
        System.out.println(name.equals("harry"));
        System.out.println(name.equals("Harry"));
        }
}
