package CarrinhoDeCompras;

import java.util.ArrayList;

public class Carrinho{
    String nome;
    String descricao;

    ArrayList<String> meuCarrinho;

    public Carrinho(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.meuCarrinho = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ArrayList<String> getMeuCarrinho() {
        return meuCarrinho;
    }

    public void setMeuCarrinho(ArrayList<String> meuCarrinho) {
        this.meuCarrinho = meuCarrinho;
    }

    public void addItemCarrinho(String itens) {
        this.meuCarrinho.add(itens);
        System.out.println("'" + itens + "' foi adicionado ao carrinho.");
    }
    public void removeItemCarrinho(String itens) {
        boolean removido = this.meuCarrinho.remove(itens);
        if (removido) {
            System.out.println("'" + itens + "' foi removido ao carrinho.");
        } else {
            System.out.println("'" + itens + "' não foi adicionado ao carrinho.");
        }
    }
    public void verCarrinho() {
        System.out.println("Itens do seu carrinho:");

        if (this.meuCarrinho.isEmpty()) {
            System.out.println("O carrinho está vazio");
        } else {
            for (String itens : this.meuCarrinho) {
                System.out.println("- " + itens);
            }
        }
    }



}
