public class Hamming {
    int p;
    int m;
    int[] hammingArray;

    public Hamming(int m) {
        this.m = m;
        this.p = paridade();
        this.hammingArray = new int[m + p + 1];
    }

    public int paridade(){
        p = 1;
        while(Math.pow(2, p)< m + p + 1){
            p++;
        }
        return p;
    }

    public void calcularParidades(){
        for (int i = 0; i < p; i++) {
            int posicaoParidade = (int) Math.pow(2,i);
            int soma = 0;

            for (int j = 1; j < hammingArray.length; j++){
                if ((j & posicaoParidade) != 0){
                    soma += hammingArray[j];
                }
            }

            if (soma % 2 == 0){
                hammingArray[posicaoParidade] = 0;
            } else {
                hammingArray[posicaoParidade] = 1;
            }
        }
    }

    public int corromperBit(int i){
        if (hammingArray[i] == 1){
            hammingArray[i] = 0;
        } else {
            hammingArray[i] = 1;
        }

        return hammingArray[i];
    }

    public int detectarErro(){
        int somaPosicoes = 0;

        for (int i = 0; i < p; i++) {
            int posicaoParidade = (int) Math.pow(2, i);
            int somaBits = 0;

            for (int j = 1; j < hammingArray.length; j++) {
                if ((j & posicaoParidade) != 0) {
                    somaBits += hammingArray[j];
                }
            }

            if (somaBits % 2 != 0) {
                somaPosicoes += posicaoParidade;
            }
        }

        if (somaPosicoes != 0) {
            System.out.println("Erro detectado na posição: " + somaPosicoes);
            if (hammingArray[somaPosicoes] == 1) {
                hammingArray[somaPosicoes] = 0;
            } else {
                hammingArray[somaPosicoes] = 1;
            }
            System.out.println("O bit foi corrigido com sucesso!");
        } else {
            System.out.println("Nenhum erro detectado na palavra.");
        }

        return somaPosicoes;
    }

    public void dadosOriginais() {
        int proximaParidade = 1;
        System.out.print("Dados originais: ");

        for (int i = 1; i < hammingArray.length; i++) {
            if (i == proximaParidade) {
                proximaParidade *= 2;
            } else {
                System.out.print(hammingArray[i]);
            }
        }
        System.out.println();
    }
}


