import java.util.*;

class PrefeitoSustentavel {

    static class Acao {
    String nome;
    int custo; 
    int sustentabilidade;
    int popularidade;

    Acao(String nome, int custo, int sustentabilidade, int popularidade) {
        this.nome = nome;
        this.custo = custo;
        this.sustentabilidade = sustentabilidade;
        this.popularidade = popularidade;
    }
}

public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
        Random random = new Random();
        
    int dinheiro = 800; 
        int sustentabilidade = 50;
        int popularidade = 50;
        int rodadas = 8;
        
        List<Acao> bancoDeAcoes = new ArrayList<>();
   
    bancoDeAcoes.add(new Acao("Instalar paineis solares nas escolas", -220, +16, +6));
    bancoDeAcoes.add(new Acao("Criar programa de reciclagem nos bairros", -130, +10, +5));
    bancoDeAcoes.add(new Acao("Expandir ciclovias", -160, +12, +4));
    bancoDeAcoes.add(new Acao("Comprar onibus menos poluentes", -280, +18, +7));
    bancoDeAcoes.add(new Acao("Fazer mutirao de arborizacao", -110, +8, +6));
   
    bancoDeAcoes.add(new Acao("Construir shopping em area verde", +100, -16, +3));
    bancoDeAcoes.add(new Acao("Liberar industria poluente para arrecadar imposto", +120, -20, -8));
    bancoDeAcoes.add(new Acao("Cortar verba ambiental para obras rapidas", +60, -12, -5));
    bancoDeAcoes.add(new Acao("Criar estacao de tratamento de agua", -200, +14, +5));
    bancoDeAcoes.add(new Acao("Incentivar energia limpa em empresas", -190, +13, +4));
        
        System.out.println("======================================");
        System.out.println("      JOGO: PREFEITO SUSTENTAVEL      ");
        System.out.println("======================================");
        System.out.print("Digite seu nome, prefeito(a): ");
        String nome = sc.nextLine();
        
        System.out.println("\nBem-vindo, " + nome + "!");
        System.out.println("Voce assumiu a prefeitura com:");
        System.out.println("Dinheiro: " + CurrencyUtils.format(dinheiro) + " mil");
        System.out.println("Sustentabilidade: " + sustentabilidade);
        System.out.println("Popularidade: " + popularidade);
        System.out.println("\nSeu objetivo e terminar o mandato com a cidade sustentavel e sem quebrar a prefeitura.");
        
        for (int rodada = 1; rodada <= rodadas; rodada++) {
            System.out.println("\n--------------------------------------");
            System.out.println("RODADA " + rodada + " DE " + rodadas);
            System.out.println("--------------------------------------");
            System.out.println("Dinheiro atual: " + CurrencyUtils.format(dinheiro) + " mil");
            System.out.println("Sustentabilidade: " + sustentabilidade);
            System.out.println("Popularidade: " + popularidade);
            
            List<Acao> opcoes = new ArrayList<>(bancoDeAcoes);
            Collections.shuffle(opcoes, random);
            
            System.out.println("\nEscolha uma acao:");
            for (int i = 0; i < 4; i++) {
                Acao a = opcoes.get(i);
                System.out.printf("%d - %s | Dinheiro: %+d | Sustentabilidade: %+d | Popularidade: %+d%n",
                        (i + 1), a.nome, a.custo, a.sustentabilidade, a.popularidade);
            }
            
            int escolha = lerOpcao(sc, 1, 4);
            Acao escolhida = opcoes.get(escolha - 1);
            
            dinheiro += escolhida.custo;
            sustentabilidade += escolhida.sustentabilidade;
            popularidade += escolhida.popularidade;
            
            System.out.println("\nVoce escolheu: " + escolhida.nome);
            System.out.println("Resultado da decisao:");
            System.out.printf("Dinheiro: %+d | Sustentabilidade: %+d | Popularidade: %+d%n",
                    escolhida.custo, escolhida.sustentabilidade, escolhida.popularidade);
            
           
            int evento = random.nextInt(5) + 1;
            System.out.println("\nEvento da cidade:");
            
            switch (evento) {
                case 1 -> {
                    System.out.println("Uma ONG ambiental elogiou sua gestao e trouxe investimento verde.");
                    dinheiro += 40; 
                    sustentabilidade += 5;
                    popularidade += 4;
                    System.out.println("Bonus: +40 dinheiro | +5 sustentabilidade | +4 popularidade");
                }
                case 2 -> {
                    System.out.println("Uma enchente atingiu a cidade por falta de infraestrutura.");
                    dinheiro -= 150; 
                    popularidade -= 6;
                    if (sustentabilidade < 45) {
                        sustentabilidade -= 6; 
                        System.out.println("Prejuizo maior por baixa sustentabilidade!");
                    }
                    System.out.println("Impacto: -150 dinheiro | -6 popularidade");
                }
                case 3 -> {
                    System.out.println("A populacao aprovou pequenas melhorias urbanas.");
                    popularidade += 5;
                    System.out.println("Bonus: +5 popularidade");
                }
                case 4 -> {
                    System.out.println("Empresarios pressionaram a prefeitura por crescimento rapido.");
                    dinheiro += 30; 
                    sustentabilidade -= 6; 
                    System.out.println("Impacto: +30 dinheiro | -6 sustentabilidade");
                }
                case 5 -> {
                    System.out.println("Uma escola da cidade venceu premio de educacao ambiental.");
                    sustentabilidade += 6;
                    popularidade += 3;
                    System.out.println("Bonus: +6 sustentabilidade | +3 popularidade");
                }
                default -> {
                }
            }
            
          
            sustentabilidade = limitar(sustentabilidade, 0, 100);
            popularidade = limitar(popularidade, 0, 100);
            
          
                if (dinheiro < 0) {
                    System.out.println("\nA prefeitura ficou sem dinheiro.");
                    System.out.println("Seu mandato terminou antes da hora por crise financeira.");
                    mostrarFinal(dinheiro, sustentabilidade, popularidade);
                    return;
                }
        }
        
        System.out.println("\n======================================");
        System.out.println("          FIM DO SEU MANDATO          ");
        System.out.println("======================================");
        
        mostrarFinal(dinheiro, sustentabilidade, popularidade);
    }
}

public static int lerOpcao(Scanner sc, int min, int max) {
    while (true) {
        System.out.print("Digite sua opcao: ");
        String entrada = sc.nextLine();

        try {
            int valor = Integer.parseInt(entrada);
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.println("Escolha um numero entre " + min + " e " + max + ".");
        } catch (NumberFormatException e) {
            System.out.println("Entrada invalida. Digite apenas numeros.");
        }
    }
}

public static int limitar(int valor, int min, int max) {
    if (valor < min) return min;
    if (valor > max) return max;
    return valor;
}

public static void mostrarFinal(int dinheiro, int sustentabilidade, int popularidade) {
    System.out.println("Dinheiro final: " + CurrencyUtils.format(dinheiro) + " mil");
    System.out.println("Sustentabilidade final: " + sustentabilidade);
    System.out.println("Popularidade final: " + popularidade);
    System.out.println();

    if (dinheiro >= 0 && sustentabilidade >= 80 && popularidade >= 70) {
        System.out.println("FINAL LENDARIO: sua cidade virou exemplo nacional de sustentabilidade!");
    } else if (dinheiro >= 0 && sustentabilidade >= 65) {
        System.out.println("FINAL BOM: sua cidade ficou mais verde e organizada.");
    } else if (dinheiro >= 0 && sustentabilidade >= 40) {
        System.out.println("FINAL MEDIANO: voce manteve a cidade funcionando, mas faltou visao ambiental.");
    } else if (dinheiro >= 0) {
        System.out.println("FINAL RUIM: a cidade perdeu qualidade ambiental durante seu mandato.");
    } else {
        System.out.println("FINAL DE CRISE: voce ficou sem verba para administrar a cidade.");
    }
}

}
