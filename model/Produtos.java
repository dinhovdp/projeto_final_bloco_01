package model;

public abstract class Produtos {

	
	    private int produtoID;
	    private String produto;
	    private float preco;

	    public Produtos(int produtoID, String produto, float preco) {
	        this.produtoID = produtoID;
	        this.produto = produto;
	        this.preco = preco;
	    }

	    public int getProdutoID() {
	        return produtoID;
	    }

	    public void setProdutoID(int produtoID) {
	        this.produtoID = produtoID;
	    }

	    public String getProduto() {
	        return produto;
	    }

	    public void setProduto(String produto) {
	        this.produto = produto;
	    }

	    public float getPreco() {
	        return preco;
	    }

	    public void setPreco(float preco) {
	        this.preco = preco;
	    }
	    
	    public void visualizar() {
	  System.out.println("*****************************************************");
		System.out.println("**		DADOS DOS PRODUTOS			   **");
		System.out.println("*****************************************************");
		System.out.printf("**		Número do ID: %d %n", this.produtoID);
		System.out.printf("**		Nome do Produto: %s	%n", this.produto);
		System.out.printf("**		Saldo da Conta: %.2f %n" , this.preco);
	  
	    }	

}






			
			