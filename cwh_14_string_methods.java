public class cwh_14_string_methods {
    public static void main(String[] args) {
        String name = "suhel";

        System.out.println(name.length());
         System.out.println(name.toLowerCase());
         System.out.println(name.toUpperCase());
        // System.out.println(uString);
        //  System.out.println(name.trim());
        String noonTrimmedString = "Husain";
        System.out.println(noonTrimmedString);
        String trimmedString = noonTrimmedString.trim();
        System.out.println(trimmedString);
        System.out.println(name.substring(3));
       // System.out.println(name.substring(3, 0));
       System.out.println(name.replace('s', 'r'));
       System.out.println(name.replace("s","soo"));
       System.out.println(name.startsWith("su"));
       System.out.println(name.endsWith("I"));


       

    }
}


        

