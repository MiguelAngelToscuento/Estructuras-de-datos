public class Nodo {
    private Nodo left, right;
    private int dato;

    public Nodo(int dato){ // metodo constructor
        this.dato = dato;
        this.left = null;
        this.right = null;
    }

    // metodos getters y setters

    public Nodo getLeft() {
        return left;
    }

    public void setLeft(Nodo left) {
        this.left = left;
    }

    public Nodo getRight() {
        return right;
    }

    public void setRight(Nodo right) {
        this.right = right;
    }

    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public void insertar (int _dato){
        if(_dato < this.dato){
            // insertar del lado izquierdo
            if(this.left == null){
                this.left = new Nodo(_dato);
            } else {
                this.left.insertar(_dato);
            }
        } else {
            // insertar del lado derecho
            if(this.right == null){
                this.right = new Nodo(_dato);
            } else {
                this.right.insertar(_dato);
            }
        }
    }
    public void print(){
        System.out.println(this.dato);
    }
}
