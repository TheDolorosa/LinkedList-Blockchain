package co.edu.unicartagena.list;

import java.util.Objects;


public class Block<T> {
	private T dato;
	private int numeroBloque;
	public Block<T> sig;
	private String previousHash;
	private String hash;

	public Block(int numeroBloque,T dato, String previousHash){
		this.numeroBloque = numeroBloque;
		this.dato=dato;
		this.sig=null;
        this.previousHash = (previousHash == null ? "0" : previousHash);
        this.hash = computeHash();
	}

	public int getNumeroBloque() { return numeroBloque; }
	public T getDato() { return dato; }
    public String getHash() { return hash; }
    public String getPreviousHash() { return previousHash; }

	public void setPreviousHash(String previousHash) {
        this.previousHash = previousHash;
        this.hash = computeHash();
    }

	private String computeHash() {
    int hashCode = Objects.hash(numeroBloque, dato, previousHash);
    return Integer.toHexString(hashCode);
	}
}