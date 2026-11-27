import java.util.*;

class Strobogrammatic{
    public static boolean isStrobogrammatic(String n, Map<Integer,Integer> map){

        int left=0;
        int right=n.length()-1;
        while(left<=right){
            int num1=n.charAt(left)-'0';
            int num2=n.charAt(right)-'0';
            if(!map.containsKey(num1) || !map.containsKey(num2)) return false;

            else if(map.get(num1)!=num2) return false;

            else{
                left++;
                right--;
            }
        }
        return true;
    }
    public static List<String> generateNumbers(int len){
        List<String> result=new ArrayList<>();
        if(len==0){
            result.add("");
            return result;
        }

        if(len==1){
            result.add("1");
            result.add("8");
            result.add("0");
            return result;
        }

        List<String> middle=generateNumbers(len-2);
        for(String m: middle){
            if(len>2 && !m.equals("0")) result.add("0"+m+"0");
            result.add("1"+m+"1");
            result.add("8"+m+"8");
            result.add("6"+m+"9");
            result.add("9"+m+"6");
        }
        return result;
    }
    public static void main(String[] args){
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number to check Strobogramticity");
        String n=sc.nextLine();

        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,0);
        map.put(8,8);
        map.put(1,1);
        map.put(6,9);
        map.put(9,6);


        if(isStrobogrammatic(n,map)){
            System.out.println("This is strobogrammatic");
        }else{
            System.out.println("This is not strobogrammatic");
        }

        System.out.println("Enter length of the strobogrammatic numbers you want to generate");
        int len=sc.nextInt();

        List<String> list=generateNumbers(len);
        for(String i:list){
            System.out.print(i+" ");
        }
    }
}
