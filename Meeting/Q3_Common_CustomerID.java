import java.util.*;
public class Q3_Common_CustomerID {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        boolean[] visited=new boolean[51];
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int id=sc.nextInt();
            visited[id]=true;
        }
        int m=sc.nextInt();
        ArrayList<Integer>common=new ArrayList<>();
        for(int i=0;i<m;i++){
            int id=sc.nextInt();
            if (visited[id]){
                common.add(id);
                visited[id]=false;
            }
        }
        System.out.println("dual Branch customers: "+common);

    }
}
