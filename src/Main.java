import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Digite a quantidade de bits de dados da word: ");
        int n = s.nextInt();
        s.nextLine();

        Hamming h = new Hamming(n);
        System.out.println("Para " + n + " bits de dados, usaremos " + h.p + " bits de paridade.");

        System.out.print("Digite o número binário: ");
        String bits = s.nextLine();

        if(bits.length() != n){
            System.out.println("Erro: A quantidade de bits digitada é diferente de " + n);
            return;
        }

        int j = 0;
        int proximaParidade = 1;
        for (int i = 1; i < h.hammingArray.length ; i++) {
            if (i == proximaParidade){
                h.hammingArray[i] = 0;
                proximaParidade *= 2;
            } else {
                h.hammingArray[i] = Character.getNumericValue(bits.charAt(j));
                j++;
            }
        }

        h.calcularParidades();

        System.out.print("Palavra codificada pronta: ");
        exibirArray(h.hammingArray);

        System.out.print("\nDeseja simular um erro? (S/N): ");
        String opcao = s.nextLine();

        if (opcao.equalsIgnoreCase("S")) {
            System.out.print("Escolha uma posição para alterar (1 a " + (h.hammingArray.length - 1) + "): ");
            int pos = s.nextInt();
            s.nextLine();

            h.corromperBit(pos);
            System.out.print("Palavra corrompida: ");
            exibirArray(h.hammingArray);
        }

        System.out.println("Iniciando Deteção");
        int posicaoErro = h.detectarErro();

        if (posicaoErro != 0) {
            System.out.println("Erro detetado na posição: " + posicaoErro);
            System.out.print("Palavra corrigida: ");
            exibirArray(h.hammingArray);
        } else {
            System.out.println("Nenhum erro detetado.");
        }

        h.dadosOriginais();
    }

    public static void exibirArray(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
        System.out.println();
    }
}