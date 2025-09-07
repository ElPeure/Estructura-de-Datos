import java.io.*;
import java.util.*;
 
class ShortestPath
{
    static final int INF=Integer.MAX_VALUE;
    class AdjListNode
    {
        private int v;
        private int weight;
        AdjListNode(int _v, int _w) { v = _v;  weight = _w; }
        int getV() { return v; }
        int getWeight()  { return weight; }
    }
 
    class Graph
    {
        private int V;
        private LinkedList<AdjListNode>adj[];
        Graph(int v)
        {
            V=v;
            adj = new LinkedList[V];
            for (int i=0; i<v; ++i)
                adj[i] = new LinkedList<AdjListNode>();
        }
        void addEdge(int u, int v, int weight)
        {
            AdjListNode node = new AdjListNode(v,weight);
            adj[u].add(node);
        }

        void topologicalSortUtil(int v, Boolean visited[], Stack stack)
        {
            visited[v] = true;
            Integer i;
 
            Iterator<AdjListNode> it = adj[v].iterator();
            while (it.hasNext())
            {
                AdjListNode node =it.next();
                if (!visited[node.getV()])
                    topologicalSortUtil(node.getV(), visited, stack);
            }

            stack.push(new Integer(v));
        }

        void shortestPath(int s)
        {
            Stack stack = new Stack();
            int dist[] = new int[V];
 
            Boolean visited[] = new Boolean[V];
            for (int i = 0; i < V; i++)
                visited[i] = false;
 
            for (int i = 0; i < V; i++)
                if (visited[i] == false)
                    topologicalSortUtil(i, visited, stack);
 
            for (int i = 0; i < V; i++)
                dist[i] = INF;
            dist[s] = 0;
 
            while (stack.empty() == false)
            {
 
                int u = (int)stack.pop();
 
                Iterator<AdjListNode> it;
                if (dist[u] != INF)
                {
                    it = adj[u].iterator();
                    while (it.hasNext())
                    {
                        AdjListNode i= it.next();
                        if (dist[i.getV()] > dist[u] + i.getWeight())
                            dist[i.getV()] = dist[u] + i.getWeight();
                    }
                }
            }

            for (int i = 0; i < V; i++)
            {
                if (dist[i] == INF)
                    System.out.print( i+" "+"INF ");
                else
                    System.out.println( i+" "+dist[i] + " ");
            }
        }
    }

    Graph newGraph(int number)
    {
        return new Graph(number);
    }
 
    public static void main(String args[])
    {
        int nodes,source;
        Scanner in = new Scanner(System.in);
        ShortestPath t = new ShortestPath();

        System.out.println("Ingrese el numero de nodos \n");
        nodes = in.nextInt();

        System.out.println("Ingrese el numero de enlaces \n");
        int enlaces = in.nextInt();

        
        System.out.println("Ingrese el los dos nodos y el valor del recorrido : \n");
        int matriz[][] = new int[enlaces][3];
        int mayor=-1;
        for(int r=0;r<enlaces;r++){
          int a=in.nextInt();
          int b=in.nextInt();
          int c=in.nextInt();
          matriz[r][0]=a;
          matriz[r][1]=b;
          matriz[r][2]=c;
          if(mayor<b){
              mayor=b;
          }
          if(mayor<a){
              mayor=a;
          }   
          System.out.println("siguiente \n");
        }
        mayor+=1;
    
        System.out.println("Ingrese el nodo raiz :\n");
        source=in.nextInt();

        Graph g = t.newGraph(mayor);
        for(int i=0;i<enlaces;i++){
        g.addEdge(matriz[i][0],matriz[i][1],matriz[i][2]);
        g.addEdge(matriz[i][1],matriz[i][0],matriz[i][2]);
        }

        int s = 1;
        System.out.println("Partiendo del nodo " + s+": " );
        g.shortestPath(s);
    }
}
