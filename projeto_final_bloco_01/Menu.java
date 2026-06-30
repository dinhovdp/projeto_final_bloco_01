package projeto_final_bloco_01;

import java.util.Optional;
import java.util.Scanner;

import controller.Controller;
import model.Produtos;
import util.Cores;

public class Menu {

	public static final String ANSI_RESET = "\u001B[0m";
	public static final String TEXT_CYAN_BOLD_BRIGHT = "\033[1;96m"; 
	public static final String ANSI_BLACK_BACKGROUND = "\u001B[40m";
	public static final String ANSI_BLACK_BACKGROUND_BRIGHT = "\033[0;100m";
	private static final Controller Controller =  new Controller();
	public static Scanner leia = new Scanner(System.in);
	public static void main(String[] args) {
				
	
		
				
				
		int opcao = 0;
				
				//Criar dados de teste
				//criarProdutoTeste();
				
		
		
		
				while (true) {
					
					System.out.println(ANSI_BLACK_BACKGROUND);
					System.out.println("*******************************************************");
					System.out.println("                 VIVENCIE O SEU MUNDO                  ");
					System.out.println("                 (Modulo: vendedor)                    ");
					System.out.println("*******************************************************");
					System.out.println( ANSI_BLACK_BACKGROUND + TEXT_CYAN_BOLD_BRIGHT 			);
					System.out.println("          1 - Cadastrar Produtos                       ");
					System.out.println("          2 - Listar todos os Produtos     	           ");
					System.out.println("          3 - Listar Produto por ID	       		       ");
					System.out.println("          4 - Atualizar Produtos 			           ");
					System.out.println("          5 - Deletar Produtos                         ");
					System.out.println("          0 - Sair          	    	"+ ANSI_RESET   );
					System.out.println(ANSI_BLACK_BACKGROUND );
					System.out.println("*******************************************************");
					System.out.println("  Entre com a opção desejada:         	      		    ");
					System.out.println("                            		                    ");

					//try {
					//	opcao = leia.nextInt();
					//	leia.nextLine();
										
					//	}catch(InputMismatchException e) {
					//	opcao = -1;
					//	System.out.println("Digite um número inteiro entre 0 e 5");
					//	leia.nextLine();
						
					//	}
						
					if (opcao == 0) {
						System.out.println("\nObrigado Por utilizar nosso Sistema. Aproveite!");
						sobre();
		                leia.close();
						System.exit(0);
					}

					switch (opcao) {
					case 1:
							System.out.println("Cadastrar Produtos\n\n");
						    cadastrarProduto();
						    keyPress();
						    break;
							
							
					case 2:
						   System.out.println("Listar todos os Produtos\n\n");
		                    listarTodos();
		                    keyPress();
		                    break;
							
					case 3:
							System.out.println("Listar Produto por ID - por número\n\n");
							procurarProdutoPorID();
							keyPress();
							break;
							
					case 4:
							System.out.println("Atualizar Produto\n\n");
							atualizarProduto();
							keyPress();
							break;
							
					case 5:
							System.out.println("Deletar Produto\n\n");
							deletarProduto();
							keyPress();
							break;
							
											
					default:
						
							keyPress();
							System.out.println("\nOpção Inválida!\n");
							break;
					}
				
				}
				
			}
			


		
	



				private static void listarTodos() {
		// TODO Auto-generated method stub
		
	}








				public static void sobre() {
				System.out.println("\n*********************************************************");
				System.out.println("Projeto Desenvolvido por: Edson ");
				System.out.println("Generation Brasil - dinhovdp@gmail.com");
				System.out.println("github.com/dinhovdp/");
				System.out.println("*********************************************************");
			
					
				}	public static void keyPress() {
				System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para continuar...");
				leia.nextLine();
				}
			
						    
			    public static void listarProduto() {
			    	Controller.listarTodos();
			    	
			    }
			    
			    
			    
			    public static void cadastrarProduto() {

			        System.out.println("Digite o ID do produto:");
			        int produtoID = leia.nextInt();
			        leia.nextLine();

			        System.out.println("Digite o nome do produto:");
			        String produto = leia.nextLine();

			        System.out.println("Digite o valor do produto:");
			        float preco = leia.nextFloat();
			        leia.nextLine();

			        // Produtos novoProduto = new Produtos(produtoID, nomeProduto, valor);
			        // produtoController.cadastrar(novoProduto);
			       	
			    
			  
			   	
			    }			 	     
		    
			public static void procurarProdutoPorID() {

					System.out.println("Digite o ID do produto:");
						int produtoID = leia.nextInt();
							leia.nextLine();

								Controller.procurarProdutoPorID(produtoID);
			    }
			    
				public static void deletarProduto() {

					System.out.println("Digite o ID do produto:");
					int produtoID = leia.nextInt();
						leia.nextLine();

			    Optional<Produtos> produto = controller.Controller.buscarNaCollection(produtoID);

			    if (produto.isPresent()) {

			        System.out.printf(
			            "\nTem certeza que deseja excluir o produto de ID %d (S/N)? ",
			            produtoID);

			    		if (confirmacao.equalsIgnoreCase("S"))
			                Controller.deletarProduto(produtoID);
			            else
			                System.out.println("\nOperação cancelada!");

			    		}else {
			    			System.out.printf("\nO produto de ID %d não foi encontrado!", produtoID);
			    	}
			    	
		}

			    	public static void atualizarProduto() {

			    		System.out.println("Digite o número da conta: ");
			    		int produtoID = leia.nextInt();
			    		leia.nextLine();

			    		Optional<Produtos> produto = controller.Controller.buscarNaCollection(produtoID);

			    		if(produto.isPresent()) {

			    			//Obtem os dados atuais da conta
			    			int produtoID = produto.get().getProdutoID();
			    			String nomeProduto = produto.get().getProduto();
			    			float preco = produto.get().getPreco();
			    			
			    //**********************************************************************************			
			    			// Atualiza a ID ou mantém o valor atual
			    			System.out.printf("ID atual: %d%nDigite o número do novo ID"
			    					+ "(Pressione ENTER para manter o valor atual)", produtoID);
			    			String entrada = leia.nextLine();
			    			
			    			// if ternario é o " ? "			Integer converte pra inteiro
			    			produtoID = entrada.isEmpty() ? produtoID : Integer.parseInt(entrada);
			    			
			    			
			    //**********************************************************************************			

			    			// Atualiza o produto ou mantém o valor atual
			    			System.out.printf("Titular atual: %s"
			    			+ "%nDigite o novo nome do Produto (Pressione ENTER para manter o nome atual)", produto);
			    			
			    			entrada = leia.nextLine();

			    			produto = entrada.isEmpty() ? produto : entrada;
			    //**********************************************************************************			
			    			
			    			// Atualiza o valor ou mantém o valor atual
			    			System.out.printf("Valor atual do Produto: %.2f"
			    			+ "%nDigite o novo valor (Pressione ENTER para manter o valor atual)", preco);
			    			entrada = leia.nextLine();
			    										//converte pra float       //converte para virgula
			    			preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(",","."));
			    			
			    				    			
			    	
			    
			    		
			    }
			    
			    	}}