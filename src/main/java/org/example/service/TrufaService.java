package org.example.service;

import org.example.repository.dao.TrufaDAO;

import java.util.Scanner;

public class TrufaService {

    public static void adicionar(Scanner sc, TrufaDAO dao) {
        System.out.print("Sabor: ");
        String sabor = sc.nextLine();
        System.out.print("Preço: ");
        double preco = sc.nextDouble();
        dao.adicionar(sabor, preco);
    }

    public static void listar(TrufaDAO dao) {
        dao.listar();
    }

    public static void atualizar(Scanner sc, TrufaDAO dao) {
        System.out.print("ID da trufa: ");
        int idAtualizar = sc.nextInt();
        sc.nextLine();
        System.out.print("Novo sabor: ");
        String novoSabor = sc.nextLine();
        System.out.print("Novo preço: ");
        double novoPreco = sc.nextDouble();
        dao.atualizar(idAtualizar, novoSabor, novoPreco);
    }

    public static void deletar(Scanner sc, TrufaDAO dao) {
        System.out.print("ID da trufa: ");
        int idRemover = sc.nextInt();
        dao.deletar(idRemover);
    }

}