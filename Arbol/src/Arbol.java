

public class Arbol {
    Nodo root;

    public static void main(String[] args){
        Arbol hojas = new Arbol();
        hojas.insertar(43);
        hojas.insertar(25);
        hojas.insertar(65);
        hojas.insertar(12);
        hojas.insertar(33);
        hojas.insertar(50);
        hojas.insertar(87);
        hojas.insertar(9);
        hojas.insertar(18);
        hojas.insertar(38);
        System.out.println("IZQUIERDA A DERECHA");
        System.out.println("SLR:");
        hojas.actSLR();

        System.out.println("LSR:");
        hojas.actLSR();

        System.out.println("LRS:");
        hojas.actLRS();

        System.out.println("DERECHA A IZQUIERDA");
        System.out.println("SRL:");
        hojas.actSRL();

        System.out.println("RLS:");
        hojas.actRLS();

        System.out.println("RSL:");
        hojas.actRSL();
        System.out.println("Caminos ");
        hojas.caminos();
    }

    public Arbol(){
        this.root = null;
    }

    public void insertar(int valor){
        if(this.root == null){
            this.root = new Nodo(valor);
        } else {
            this.root.insertar(valor);
        }
    }

    public void actSLR(){
        this.SLR(this.root);
    }

    public void SLR(Nodo nodo){
        if(nodo == null){
            return;
        }
        nodo.print();
        SLR(nodo.getLeft());
        SLR(nodo.getRight());
    }
    public void actLSR(){
        this.LSR(this.root);
    }

    public void LSR(Nodo nodo){
        if(nodo == null){
            return;
        }
        LSR(nodo.getLeft());
        nodo.print();
        LSR(nodo.getRight());
    }

    public void actLRS(){
        this.LRS(this.root);
    }

    public void LRS(Nodo nodo){
        if(nodo == null){
            return;
        }
        LRS(nodo.getLeft());
        LRS(nodo.getRight());
        nodo.print();
    }

    public void actSRL(){
        this.SRL(this.root);
    }

    public void SRL(Nodo nodo){
        if(nodo == null){
            return;
        }
        nodo.print();
        SRL(nodo.getRight());
        SRL(nodo.getLeft());
    }

    public void actRLS(){
        this.RLS(this.root);
    }

    public void RLS(Nodo nodo){
        if (nodo == null){
            return;
        }
        RLS(nodo.getRight());
        RLS(nodo.getLeft());
        nodo.print();
    }

    public void actRSL(){
        this.RSL(this.root);
    }

    public void RSL(Nodo nodo){
        if(nodo == null){
            return;
        }
        RLS(nodo.getRight());
        nodo.print();
        RLS(nodo.getLeft());
    }

    public void caminos(){
        int[] pasos = new int[20]; //arreglo que almacena los nodos por los que ya se ha pasado
        encontrarCamino(this.root, pasos, 0);
    }
    public void encontrarCamino(Nodo nodo, int[] pasos, int nivel){
        if(nodo == null){ // si el nodo es nulo se detiene la busqueda
            return;
        }
        pasos[nivel] = nodo.getDato(); // se almacena el valor del nodo por el cual ya se pasó
        nivel++; //se aumenta el nivel conforme se va bajando en el arbol

        //se comprueba si el nodo es el ultimo (hoja)
        if(nodo.getLeft() == null && nodo.getRight() == null){
            for (int i = 0; i < nivel; i++) {
                System.out.print(pasos[i] + " "); //se despliega lo almacenado en los pasos
            }
            System.out.println();
        } else {
            encontrarCamino(nodo.getLeft(), pasos, nivel);
            encontrarCamino(nodo.getRight(), pasos, nivel);
        }

    }
}