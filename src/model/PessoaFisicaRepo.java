package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class PessoaFisicaRepo {

    private ArrayList<PessoaFisica> lista = new ArrayList<>();

    // Inserir
    public void inserir(PessoaFisica pf) {
        lista.add(pf);
    }

    // Alterar (busca pelo id e substitui)
    public void alterar(PessoaFisica pf) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == pf.getId()) {
                lista.set(i, pf);
                return;
            }
        }
        System.out.println("Pessoa Fisica com id " + pf.getId() + " nao encontrada.");
    }

    // Excluir pelo id
    public void excluir(int id) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == id) {
                lista.remove(i);
                return;
            }
        }
        System.out.println("Pessoa Fisica com id " + id + " nao encontrada.");
    }

    // Obter pelo id
    public PessoaFisica obter(int id) {
        for (PessoaFisica pf : lista) {
            if (pf.getId() == id) {
                return pf;
            }
        }
        return null;
    }

    // Obter todos
    public ArrayList<PessoaFisica> obterTodos() {
        return lista;
    }

    // Persistir (salvar em arquivo binário)
    public void persistir(String nomeArquivo) throws Exception {
        FileOutputStream fos = new FileOutputStream(nomeArquivo);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(lista);
        oos.close();
        fos.close();
        System.out.println("Dados de Pessoa Fisica Armazenados.");
    }

    // Recuperar (ler de arquivo binário)
    @SuppressWarnings("unchecked")
    public void recuperar(String nomeArquivo) throws Exception {
        FileInputStream fis = new FileInputStream(nomeArquivo);
        ObjectInputStream ois = new ObjectInputStream(fis);
        lista = (ArrayList<PessoaFisica>) ois.readObject();
        ois.close();
        fis.close();
        System.out.println("Dados de Pessoa Fisica Recuperados.");
    }
}
