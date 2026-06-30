package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Produtos;
import repository.Repository;

public class Controller implements Repository {

    private static List<Produtos> listaProdutos = new ArrayList<Produtos>();

    public List<Produtos> getListaProdutos() {
        return listaProdutos;
    }

    public void setListaProdutos(List<Produtos> listaProdutos) {
        Controller.listaProdutos = listaProdutos;
    }

    @Override
    public void cadastrarProduto(Produtos novoProduto) {
        listaProdutos.add(novoProduto);
        System.out.println("\nO Produto de ID: "
        + novoProduto.getProdutoID() + " foi cadastrado com sucesso!");
        
        
    }

    @Override
    public void listarTodos() {
        if (listaProdutos.isEmpty()) {
            System.out.println("\nA lista de produtos está vazia!");
            return;
        }
        for (Produtos produto : listaProdutos) {
            produto.visualizar();
        }
    }

    @Override
    public void procurarProdutoPorID(int produtoID) {
        Optional<Produtos> produto = buscarNaCollection(produtoID);

        if (produto.isPresent()) {
            produto.get().visualizar();
        } else {
            System.out.printf("\nO produto de ID %d não foi encontrado!\n", produtoID);
        }
    }

    @Override
    public void atualizarProduto(Produtos produtoAtualizado) {
        Optional<Produtos> produtoExistente = buscarNaCollection(produtoAtualizado.getProdutoID());

        if (produtoExistente.isPresent()) {
        	
           
            int indice = listaProdutos.indexOf(produtoExistente.get());
            listaProdutos.set(indice, produtoAtualizado);
            System.out.println("\nO Produto de ID: "
            + produtoAtualizado.getProdutoID() + " foi atualizado com sucesso!");
        } else {
            System.out.printf("\nO produto de ID %d não foi encontrado para atualização!\n",
            		produtoAtualizado.getProdutoID());
        }
    }

    @Override
    public void deletarProduto(int produtoID) {
        Optional<Produtos> produto = buscarNaCollection(produtoID);

        if (produto.isPresent()) {
            listaProdutos.remove(produto.get());
            System.out.printf("\nO produto de ID %d foi excluído com sucesso!\n", produtoID);
        } else {
            System.out.printf("\nO produto de ID %d não foi encontrado para exclusão!\n", produtoID);
        }
    }

    
    public static Optional<Produtos> buscarNaCollection(int produtoID) {
        for (Produtos produto : listaProdutos) {
            if (produto.getProdutoID() == produtoID) {
                return Optional.of(produto); 
            }
        }
        
        // Retorna um Optional vazio se não achar nada
                return Optional.empty(); 
    }
}