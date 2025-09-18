import java.util.*;
import java.util.LinkedList;
public class BFSTravelsOnAGraph {
    static void BFS(int n , ArrayList<ArrayList<Integer>>list , int node){
        int[] arr = new int[n+1];
        ArrayList<Integer>newlist = new ArrayList<Integer>();
        Queue<Integer> que = new LinkedList<>();
        que.add(node);
        arr[node] = 1;

        while(!que.isEmpty()){
            int nodeele = que.peek();
            newlist.add(que.peek());
            que.poll();
            for(Integer ele : list.get(nodeele)){
                if(arr[ele] == 0){
                    que.add(ele);
                    arr[ele] = 1;
                }
            }
        }
        for(int i = 0; i < newlist.size(); i++){
            System.out.print(newlist.get(i) + " ");
        }
    }
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        Scanner read = new Scanner(System.in);
         int n = read.nextInt();
        //  int e = read.nextInt();
         for(int i = 0; i <= n+1; i++){
            list.add(new ArrayList<>());
         }
         for(int i = 1; i <= n+1; i++){
            int u = read.nextInt();
            int v = read.nextInt();
            list.get(u).add(v);
            list.get(v).add(u);
         }
         BFS(n , list , 0);
        //  for(int i = 0; i < n; i++){
        //     System.out.println(list.get(i));
        //  }
         read.close();
    }
}
