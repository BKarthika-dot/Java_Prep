import java.util.*;

// print all permutations of a string in sorted order
//duplicates may exist

class SortedPermutations{
    private static void backtrack(List<String> result,char[] chars,StringBuilder path,boolean[] used){

        //base case
        if(path.length()==chars.length){
            result.add(path.toString());
            return;
        }

        for(int i=0;i<chars.length;i++){
            
            //constraint for used character
            if(used[i]) continue;

            //constraint - duplicates must be used in a fixed ord3r
            if(i>0 && chars[i]==chars[i-1] && !used[i-1]) continue;

            //make choice
            used[i]=true;
            path.append(chars[i]);

            //backtrack
            backtrack(result,chars,path,used);

            //undo
            path.deleteCharAt(path.length()-1);
            used[i]=false;

        }
    }
    public static void main(String[] args){
        String s="aabac";
        List<String> result=new ArrayList<>();

        StringBuilder path=new StringBuilder();
        
        boolean [] used=new boolean[s.length()];
        char[] chars=s.toCharArray();
        Arrays.sort(chars);

        backtrack(result,chars,path,used);

        for(String str:result){
            System.out.println(str);
        }
    }
}