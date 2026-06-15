public class StringDemo {
    static void main(String[] args) {
        char [] ch = {'a','b','c'};
        String s2 = new String(ch);
        System.out.println(s2);

        System.out.println("--------Sting Methods--------");
        System.out.println("----------Length()---------");
        String name = " vishal ";
        String email = "abcghjntfghbtr@gmail.com";
        String password = "abc@098";
        System.out.println(email.length());
        int i = name.length();
        System.out.println("---------isEmpty()---------");
        System.out.println(name.isEmpty());
        System.out.println("----------trim()---------");
        System.out.println(name.trim());
        System.out.println("----------equals()---------");
        String s1 = "vishal";
        String s3 = "Vishal";
        System.out.println(s1.equals(s3));
        System.out.println("----------equalsIgnoreCase()---------");
        System.out.println(s1.equalsIgnoreCase(s3));
        System.out.println("----------compareTo()---------");
        String sh = "A";
        String h = "a";
        System.out.println(sh.compareTo(h));
        System.out.println("----------concat(String str)---------");
        String str1 = "Vishal";
        String str2 = "Kushwaha";
        System.out.println(str1 + str2);
        System.out.println(str1 + 10);
        System.out.println(str1 + 10 + 20);
        System.out.println(10 + 20 + str1);
        System.out.println(10 + str1 + 20);
        System.out.println(str1 + 20/10);
        System.out.println(str1.concat(str2));
        System.out.println("----------join(CharSequence delimeter , CharSequence... elements---------");
        System.out.println(String.join("/" + str1,str2));
        System.out.println("----------subSequence(int beginIndex, int endIndex)---------");
        System.out.println(str1.subSequence(1,6));
        System.out.println("----------substring(int beginIndex)---------");
        System.out.println(str1.substring(1));


        System.out.println("---------Update Method---------");
        System.out.println("---------replace()---------");
        String s4 = "this is demo";
        System.out.println(s4.replace("is","war"));
        System.out.println("---------raplaceFirst()---------");
        System.out.println(s4.replaceFirst("is","war"));
        System.out.println("---------replaceAll()---------");
        System.out.println(s4.replaceAll("is","war"));
        System.out.println(s4.replaceAll("is(.)","war"));
        System.out.println(s4.replaceAll("is(.*)","war"));


        System.out.println("---------Searching Method---------");
        System.out.println("---------indexOf()---------");
        String s = "vishal";
        System.out.println(s.indexOf("v"));
        System.out.println(s.indexOf("sh"));
        System.out.println("---------lastIndexOf()---------");
        System.out.println(s.lastIndexOf("v"));
        System.out.println("---------charAt()---------");
        System.out.println(s.charAt(2));
        System.out.println("---------contains()---------");
        System.out.println(s.contains("l"));
        System.out.println("---------startsWith()---------");
        System.out.println(s.startsWith("i"));
        System.out.println("---------endsWith()---------");
        System.out.println(s.endsWith("l"));

        System.out.println("---------String Conversion Method---------");
        System.out.println("---------String Case Conversion---------");
        System.out.println("---------toUpperCase()---------");
        String s5 = "vishal kushwaha";
        System.out.println(s5.toUpperCase());
        System.out.println("---------toLowerCase()---------");
        String st = "VISHU KUSHWAHA";
        System.out.println(st.toLowerCase());

        System.out.println("---------String Type Conversion---------");
        System.out.println("---------valueOf()---------");
        int a = 10;
        String b = String.valueOf(a);
        System.out.println(b);
        System.out.println("---------toCharArray()---------");
        String c = "Kushwaha Ji";
        char [] ch1  = c.toCharArray();
        System.out.println(ch1);
    }
}