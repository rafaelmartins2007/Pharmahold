/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

/**
 *
 * @author rafam
 */
public class ListaProdutos extends Produto{
    private static int idIncrementer = 1;
    int id;
    int reservaId;
    int produtoId;
    int quantidade;
    Double preco_produto;

    public ListaProdutos(String nome, Double preco, Boolean exigeReceita, int stock, int stockMinimo, Boolean ativo) {
        super(nome, preco, exigeReceita, stock, stockMinimo, ativo);
    }
    
    
}
