import java.util.ArrayList;
import java.util.Arrays;

public class Permutations {
    public static void main(String[] args) {
        perm("", "abc");
        ArrayList<String> ans = permList("", "abc");
        System.out.println(ans);
        System.out.println(permCount("", "abcd"));
    }
    static void perm(String p, String up){
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        for (int i = 0; i <= p.length(); i ++){
            String f = p.substring(0,i);
            String s = p.substring(i, p.length());
            perm(f + ch + s, up.substring(1));
        }
    }
    static ArrayList<String> permList(String p, String up){
        if (up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> ans = new ArrayList<>();
        for (int i = 0; i <= p.length(); i ++){
            String f = p.substring(0,i);
            String s = p.substring(i, p.length());
            ans.addAll(permList(f + ch + s, up.substring(1)));
        }
        return ans;
    }
    static int permCount(String p, String up){
        if (up.isEmpty()){

            return 1;
        }
        char ch = up.charAt(0);
        int count = 0;
        for (int i = 0; i <= p.length(); i ++){
            String f = p.substring(0,i);
            String s = p.substring(i, p.length());
            count = count + permCount(f + ch + s, up.substring(1));
        }
        return count;
    }

}
