package app;

import co.edu.unicartagena.list.Block;
import co.edu.unicartagena.list.Blockchain;




public class App {
    public static void main(String args[]){


	Blockchain<String> blockchain = new Blockchain<>();

        blockchain.adicionarFinal("Alice envía 10 BTC a Bob");
        blockchain.adicionarFinal("Bob envía 5 BTC a Charlie");
        blockchain.adicionarFinal("Charlie envía 2 BTC a Alice");

        blockchain.imprimir();


	String hashABuscar = "1d078f0e"; // cambia este valor por uno que veas en tu consola la primera vez que ejecutes el programa
	Block<String> encontrado = blockchain.searchBlock(hashABuscar);

	if (encontrado != null) {
    	System.out.println("Bloque encontrado:");
		System.out.println("Bloque " + encontrado.getNumeroBloque() + ":");
    	System.out.println("  Dato: " + encontrado.getDato());
    	System.out.println("  Hash actual: " + encontrado.getHash());
    	System.out.println("  Hash anterior: " + encontrado.getPreviousHash());
	} else {
    	System.out.println("No se encontró un bloque con ese hash.");
	}
    }
}