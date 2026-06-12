package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class PessoaJuridicaRepo {

    private ArrayList<PessoaJuridica> lista = new ArrayList<>();

    // Inserir
    public void inserir(PessoaJuridica pj) {
        lista.add(pj);
    }

    // Alterar (busca pelo id e substitui)
    public void alterar(PessoaJuridica pj) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == pj.getId()) {
                lista.set(i, pj);
                return;
            }
        }
        System.out.println("Pessoa Juridica com id " + pj.getId() + " nao encontrada.");
    }

    // Excluir pelo id
    public void excluir(int id) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == id) {
                lista.remove(i);
                return;
            }
        }
        System.out.println("Pessoa Juridica com id " + id + " nao encontrada.");
    }

    // Obter pelo id
    public PessoaJuridica obter(int id) {
        for (PessoaJuridica pj : lista) {
            if (pj.getId() == id) {
                return pj;
            }
        }
        return null;
    }

    // Obter todos
    public ArrayList<PessoaJuridica> obterTodos() {
        return lista;
    }

    // Persistir (salvar em arquivo binário)
    public void persistir(String nomeArquivo) throws Exception {
        FileOutputStream fos = new FileOutputStream(nomeArquivo);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(lista);
        oos.close();
        fos.close();
        System.out.println("Dados de Pessoa Juridica Armazenados.");
    }

    // Recuperar (ler de arquivo binário)
    @SuppressWarnings("unchecked")
    public void recuperar(String nomeArquivo) throws Exception {
        FileInputStream fis = new FileInputStream(nomeArquivo);
        ObjectInputStream ois = new ObjectInputStream(fis);
        lista = (ArrayList<PessoaJuridica>) ois.readObject();
        ois.close();
        fis.close();
        System.out.println("Dados de Pessoa Juridica Recuperados.");
    }
}
