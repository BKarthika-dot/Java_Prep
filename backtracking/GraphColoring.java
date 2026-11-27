import java.util.*;

class GraphColoring{

    private static boolean isSafe(int [][] graph,int V,int vertex,int [] color,int c){
        for(int i=0;i<V;i++){
            if(graph[vertex][i]==1 && color[i]==c)return false;
        }
        return true;
    }

    private static boolean backtrack(int [][] graph,int V,int vertex,int [] color,int m){
        
        //base case - all vertices colored
        if(vertex==V) return true;

        for(int c=1;c<=m;c++){
            
            //constraint
            if(!isSafe(graph,V,vertex,color,c)) continue;

            //make choice
            color[vertex]=c;

            //recursion
            if(backtrack(graph,V,vertex+1,color,m)) return true;

            //undo
            color[vertex]=0;
        }
        return false;
    }
    public static void main(String[] args){
        int V=4; //no of vertices
        int [][]graph={
            {0,1,1,1},
            {1,0,1,0},
            {1,1,0,1},
            {1,0,1,0}
        };
        
        int [] color=new int[V];
        //m is the no of colors - try increasing the no of colors
        for(int m=1;m<=V;m++){

            System.out.println("Trying with " + m + " color(s):");

            Arrays.fill(color,0);

            if(backtrack(graph,V,0,color,m)){
                System.out.println("Solution Exists:");

                for (int i = 0; i < V; i++) {
                    System.out.println(
                        "Vertex " + i + " --> Color " + color[i]
                    );
                }

                break;
            }
            else{
                System.out.println(
                    "Solution does not exist for " + m + " colors"
                );
            }
        }
    }
}