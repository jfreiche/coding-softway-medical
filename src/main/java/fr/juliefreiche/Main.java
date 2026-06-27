package fr.juliefreiche;

import java.util.Scanner;


public class Main {
        public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);
                System.out.print("Entrez l'index de santé : ");
                int index = scanner.nextInt();

                Diagnostic diagnostic = new Diagnostic();
                String result = diagnostic.evaluate(index);

                System.out.println(result.isEmpty() ? "Aucune pathologie détectée" : result);
        }
}
