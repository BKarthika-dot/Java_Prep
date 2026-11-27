import java.util.*;

class Node{
    int num;
    char c;
    Node left,right;
}

class HuffmanCode{
    private static void printCode(Node root,String s){
        if(root==null) return;

        if(root.left==null && root.right==null){

            if(s.length()==0) s="0";
            System.out.println(root.c + " : " + s);
            return;
        }
        printCode(root.left,s+"0");
        printCode(root.right,s+"1");
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String line=sc.nextLine();

        Map<Character,Integer> map=new HashMap<>();
        for(char c:line.toCharArray()){
            if(!map.containsKey(c))map.put(c,1);
            else map.put(c,map.get(c)+1);
        }

        PriorityQueue<Node> pq=new PriorityQueue<>((a,b)->a.num-b.num);

        for(char ch:map.keySet()){
            Node node=new Node();
            node.c=ch;
            node.num=map.get(ch);
            node.left=null;
            node.right=null;
            pq.add(node);
        }
        while(pq.size()>1){
            Node x=pq.poll();
            Node y=pq.poll();

            Node join=new Node();
            join.num=x.num+y.num;
            join.c='-';
            join.left=x;
            join.right=y;
            pq.add(join);


        }

        Node root=pq.poll();
        
        printCode(root,"");
        sc.close();

    }
}