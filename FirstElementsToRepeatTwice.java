import java.util.HashSet;
class FirstElementsToRepeatTwice{
    static char ElementToRepeatTwice(String s){
        HashSet<Character>set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(set.contains(ch)){
              return ch;
            }
              set.add(ch);
        }
     return ' ';
    }

public static void main(String[]args){
String s="abccbaacz";
System.out.println(ElementToRepeatTwice(s));

}
}
