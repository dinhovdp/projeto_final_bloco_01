package repository;



import model.Produtos;



public interface Repository {

    // Cadastrar
    public void cadastrarProduto(Produtos novoProduto);

    // Listar todos os Produtos
    public void listarTodos();

  
    public void procurarProdutoPorID(int produtoID);

    // Atualizar
    public void atualizarProduto(Produtos novoProduto);

    // Deletar
    public void deletarProduto(int produtoID);

}