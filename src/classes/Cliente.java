/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

/**
 *
 * @author rafam
 */
public class Cliente {
    private static int idIncrementer = 1;
    private int id;
    private String nome;
    private String contacto;
    private String username;
    private String password;
    private int pontos;
    private HistoricoCompras[] compras = new HistoricoCompras[100];
    private Reserva[] reservas = new Reserva[100];

    public Cliente(String nome, String contacto, String username, String password, int pontos) {
         id = idIncrementer++;
        this.nome = nome;
        this.contacto = contacto;
        this.username = username;
        this.password = password;
        this.pontos = pontos;
    }

    public static int getIdIncrementer() {
        return idIncrementer;
    }

    public static void setIdIncrementer(int idIncrementer) {
        Cliente.idIncrementer = idIncrementer;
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

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPontos() {
        return pontos;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }
    
    
}
