package co.edu.unicartagena.list;

public class Blockchain <T>{
	private Block<T> primerNodo;
	private int tamaño = 0;

	public Blockchain(){
		limpiar();
	}

	private void limpiar(){
		primerNodo = null;
		tamaño = 0;
	}

	private boolean estaVacia(){
		return tamaño==0;
	}
	
	public boolean adicionarFinal(T dato){
		
		Block<T> nuevo;
		
		if(estaVacia()){
			nuevo = new Block<>(1, dato, "0");
			primerNodo = nuevo;
		}else{
			Block<T> temp = primerNodo;
			while(temp.sig!=null){
				temp = temp.sig;
		}
			nuevo = new Block<>(tamaño+1, dato, temp.getHash());
			temp.sig=nuevo;
		}
		tamaño++;
		return true;
	}
	
	
	public void imprimir(){
		if(estaVacia()){
			System.out.println("La Lista esta vacia");
			return;
		}
		
		Block<T> temp = primerNodo;
		

		while(temp!=null){
		System.out.println("Bloque " + temp.getNumeroBloque() + ":");
        System.out.println("  Dato: " + temp.getDato());
        System.out.println("  Hash actual: " + temp.getHash());
        System.out.println("  Hash anterior: " + temp.getPreviousHash());
        System.out.println("-----------------------");
        temp = temp.sig;
        
		}
	}

	public Block<T> searchBlock(String hashBuscado) {
    if (estaVacia()) {
        System.out.println("La Blockchain está vacía");
        return null;
    }

    Block<T> temp = primerNodo;
    while (temp != null) {
        if (temp.getHash().equals(hashBuscado)) {
            return temp; 
        }
        temp = temp.sig;
    }
    return null;
	}	
}