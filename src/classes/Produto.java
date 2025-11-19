package classes;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author rafam
 */
public class Produto {
    private static int idIncrementer = 1;
    int id;
    String nome;
    Double preco;
    Boolean exigeReceita;
    int stock;
    int stockMinimo;
    Boolean ativo;

    public Produto(String nome, Double preco, Boolean exigeReceita, int stock, int stockMinimo, Boolean ativo) {
        id = idIncrementer++;
        this.nome = nome;
        this.preco = preco;
        this.exigeReceita = exigeReceita;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.ativo = ativo;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Boolean getExigeReceita() {
        return exigeReceita;
    }

    public void setExigeReceita(Boolean exigeReceita) {
        this.exigeReceita = exigeReceita;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public Boolean getAtivo() {
        return ativo;
    }
    
    public void desativarProduto() {
        if(getAtivo() == true){
            ativo=false;
            System.out.println("Produtos desativado: " + id);
        }else{
            System.out.println("n fez nada");
        }
    }

    @Override
    public String toString() {
        return "Produto{" + "id=" + id + ", nome=" + nome + ", preco=" + preco + ", exigeReceita=" + exigeReceita + ", stock=" + stock + ", stockMinimo=" + stockMinimo + ", ativo=" + ativo + '}';
    }
    
    
    
}
