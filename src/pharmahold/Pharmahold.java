/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pharmahold;
import classes.Produto;
import classes.Cliente;
import classes.Gestor;

/**
 *
 * @author rafam
 */
public class Pharmahold {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Gestor gestor = new Gestor();
        Produto p1 = new Produto("Benuron", 15.00, false, 500, 50, true);
        Produto p2 = new Produto("Paracetamol", 20.00, false, 250, 100, true);
        //gestor.adicionarProduto(p1);
        //gestor.listarProdutos()
        System.out.println(p1.getId());
        System.out.println(p2.getId());
        System.out.println(p2.getNome());
        Cliente c1 = new Cliente("Rafael", "+351910460694", "rafael2007", "segredo", 999);
        System.out.println(p2.getAtivo());
        
    }
}
