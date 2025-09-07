//Alejandro Saldias y Alvaro Guerrero//
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
public final class Grafo_asc {
    

    private final int Nodos_2[][][], Nodos_1;
    public static String tuplas[][];
    private final char Nombres[];
    public static Grafo_asc g;
    public static int N,M,maximo,res,origen,contador=0;
    public static String a0;
    public static boolean igual=false,igual1=false;
    public static String[] Nodos, Nodos1,Artistas;
    public static int datos[],seguidas,seguidas1,nj,nx;
    public static ArrayList<String> aux = new ArrayList<>(), paso = new ArrayList<>(), paso1 = new ArrayList<>();
    public static String [] lado1 = new String[6], lado2 = new String[6];
        
    Grafo_asc(int n) { 
        this.Nodos_1 = n; 
        this.Nodos_2 = new int[Nodos_1][Nodos_1][2];
        this.Nombres = new char[Nodos_1]; 
    }
        
    public void Costos_a_ingresar(int val_x_1, int val_x_2, int costo_1) {
	this.Nodos_2[val_x_1][val_x_2][0] = costo_1; this.Nodos_2[val_x_2][val_x_1][0] = costo_1;
	this.Nodos_2[val_x_1][val_x_2][1] = val_x_1; this.Nodos_2[val_x_2][val_x_1][1] = val_x_2;
    }
        
    public void Ingreso_Nombres(int nodo, char letra) { 
        this.Nombres[nodo] = letra; 
    }
        
    public void Proceso_1() {
        int a1, a2, a3;
        for (a1 = 0; a1 < this.Nodos_1; a1++) {
            for (a2 = 0; a2 < this.Nodos_1; a2++) {
                for (a3 = 0; a3 < this.Nodos_1; a3++) {
                    if (this.Nodos_2[a1][a3][0] + this.Nodos_2[a3][a2][0] < this.Nodos_2[a1][a2][0]) {
                        this.Nodos_2[a1][a2][0] = this.Nodos_2[a1][a3][0]+this.Nodos_2[a3][a2][0];
                        this.Nodos_2[a1][a2][1] = a3;
                    }   
		}   
            }   
        }   
    }
        
    public int Costo_Minimo(int Origen, int Destino) { 
		return this.Nodos_2[Origen][Destino][0]; 
    }
        
    public static String cortar(String leer1){ 
	leer1=leer1.replace(", ","|"); 
	leer1=leer1.replace(": ","|"); 
	return leer1; 
    }
        
    public char getNombre(int nodo) { 
        return this.Nombres[nodo]; 
    }
        
    public static void main(String args[]) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        // Lectura primera linea nombre del nodo de origen
        String leer1 = bufferedReader.readLine();
        a0 = leer1;
        //Una segunda línea que contiene N cantidad de canciones y M cantidad de artistas
        String[] leer = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");
        N = Integer.parseInt(leer[0]); 
        M = Integer.parseInt(leer[1]);
        igual = false;
        // Lectura N líneas contienen los artistas de la canción y el nombre de esta.
        for (int i = 0; i < N; i++) {
            leer1 = bufferedReader.readLine();
            leer1 = cortar(leer1);
            paso.add(leer1);
            String[] leer2 = leer1.split("\\|");
            seguidas = leer2.length - 1;
            if (seguidas > seguidas1) {
                seguidas1 = seguidas;
            }
        }
        ++seguidas1;
        // Lectura de los M nombres de artistas de los cuales se desea conocer su distancia de colaboración con el Artista 0.
        for (int i = 0; i < N; i++) {
            leer1 = paso.get(i);
            leer1 = cortar(leer1);
            String[] leer2 = leer1.split("\\|");
            for (int j = 0; j < leer2.length - 1; j++) {
                String a1 = leer2[j];
                for (int k = 0; k < aux.size(); k++) {
                    if (leer2[j].equals(aux.get(k))) {
                        igual = true;
                        break;
                    }
                }
                if (!igual) {
                    aux.add(a1);
                }
                igual = false;
            }
        }
        // cuenta la cantidad de items en las lineas de los artistas para ver par o inpar
        int xx = 0;
        for (int i = 0; i < N; i++) {
            leer1 = paso.get(i);
            leer1 = cortar(leer1);
            String[] leer2 = leer1.split("\\|");
            int aa = leer2.length - 1;
            if (aa == 1) {
                contador += 1;
            } else {
                contador += aa - 1;
            }
        }
        // definicion de tuplas y carga de estas para su procesamiento
        tuplas = new String[contador][2];
        for (int i = 0; i < N; i++) {
            leer1 = paso.get(i);
            leer1 = cortar(leer1);
            String[] leer2 = leer1.split("\\|");
            int ss = leer2.length - 1;
            if (ss % 2 == 0) {
                for (int j = 0; j < ss - 1; j++) {
                    tuplas[xx][0] = leer2[j];
                    tuplas[xx][1] = leer2[j + 1];
                    ++xx;
                }
            } else {
                for (int j = 0; j < ss; j++) {
                    tuplas[xx][0] = leer2[j];
                    if (j + 1 == ss) {
                        tuplas[xx][1] = "10000";
                        j = ss;
                    } else {
                        tuplas[xx][1] = leer2[j + 1];
                        ++j;
                        nj = j;
                        ++xx;
                        nx = xx;
                    }
                }
            }
        }
        // Armado de arreglo de los artistas en sus posiciones originales
        Nodos1 = new String[aux.size()];
        for (int i = 0; i < aux.size(); i++) {
            Nodos1[i] = aux.get(i);
        }
        // Reemplazo de los nombres de los artistas en las tuplas por su coordenada en base a par e inpar
        for (int i = 0; i < contador; i++) {
            for (int j = 0; j < aux.size(); j++) {
                String pp = tuplas[i][0];
                String qq = tuplas[i][1];
                if (pp.equals(Nodos1[j])) {
                    tuplas[i][0] = String.valueOf(j);
                }
                if (qq.equals(Nodos1[j])) {
                    tuplas[i][1] = String.valueOf(j);
                }
                if ("10000".equals(pp) || "10000".equals(qq)) {
                    tuplas[i][0] = "0";
                    tuplas[i][1] = "0";
                }
            }
        }
        Nodos = null;
        // Carga de los artistas a calcular
        Artistas = new String[M];
        for (int i = 0; i < M; i++) {
            leer1 = bufferedReader.readLine();
            Artistas[i] = leer1;
        }
        // Ingreso del nombre de los nodos
        res = Nodos1.length;
        g = new Grafo_asc(res);
        for (int i = 0; i < res; i++) {
            g.Ingreso_Nombres(i, (char) i);
        }
        //Ingreso de los costos de conexion todos en 10000
        for (int i = 0; i < tuplas.length; i++) {
            for (int j = 0; j < 2; j++) {
                g.Costos_a_ingresar(i, j, 10000);
            }
        }
        // ingreso de los costos de lo solicitado
        for (String[] tupla : tuplas) {
            g.Costos_a_ingresar(Integer.parseInt(tupla[0]), Integer.parseInt(tupla[1]), 1);
        } 
        maximo = Nodos1.length;
        for (int i = 0; i < res; i++) {
            int l = i + 1;
            char pp = (char) (l + '0');
            g.Ingreso_Nombres(i, pp);
        }
        for (int i = 0; i < maximo; i++) {
            for (int j = 0; j < maximo; j++) {
                if (i < j) {
                    g.Costos_a_ingresar(i, j, 10000);
                }
            }
        }
        for (String[] tupla : tuplas) {
            int w0 = Integer.parseInt(tupla[0]), w1 = Integer.parseInt(tupla[1]);
            g.Costos_a_ingresar(w0, w1, 1);
        }
        datos = new int[Artistas.length];
        for (int i = 0; i < Nodos1.length; i++) {
            if (Nodos1[i].equals(a0)) {
                origen = i;
            }
        }
        g.Proceso_1();
        int posicion = 0;
        for (String Artista : Artistas) {
            for (int j = 0; j < Nodos1.length; j++) {
                if (Nodos1[j].equals(Artista)) {
                    datos[posicion++] = j;
                }
            }
        }
        for (int q = 0; q < datos.length; q++) {
            int val1 = origen;
            int val2 = datos[q];
            if (val1 == val2) {
                System.out.println(Nodos1[val2] + " : 0");
            } else {
                int costo_1m = g.Costo_Minimo(val1, val2);
                if (costo_1m == 10000) {
                    System.out.println(Nodos1[val2] + " : Infinity");
                } else {
                    System.out.println(Nodos1[val2] + " : " + g.Costo_Minimo(val1, val2));
                }
            }
        }
}
    }