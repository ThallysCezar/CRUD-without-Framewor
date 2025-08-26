package org.example;

import org.example.repository.dao.TrufaDAO;
import org.example.service.TrufaService;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
//        TrufaService service = new TrufaService();
          TrufaDAO dao = new TrufaDAO();

        while (true){
            System.out.println("\n--- MENU TRUFAS (PostgreSQL) ---");
            System.out.println("1. Adicionar Trufa");
            System.out.println("2. Listar Trufas");
            System.out.println("3. Atualizar Trufa");
            System.out.println("4. Remover Trufa");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                    TrufaService.adicionar(sc, dao);
                    break;
                case 2:
                    TrufaService.listar(dao);
                    break;
                case 3:
                    TrufaService.atualizar(sc, dao);
                    break;
                case 4:
                    TrufaService.deletar(sc, dao);
                    break;
                case 0:
                    System.out.println("👋 Saindo...");
                    sc.close();
                    return;
                default:
                    System.out.println("⚠️ Opção inválida.");
            }
        }
    }


}
