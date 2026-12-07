package one.digitalinnovation.gof;

import one.digitalinnovation.gof.facade.Facade;
import one.digitalinnovation.gof.singleton.SingletonEager;
import one.digitalinnovation.gof.singleton.SingletonLazy;
import one.digitalinnovation.gof.singleton.SingletonLazyHolder;
import one.digitalinnovation.gof.strategy.ComportamentoAgressivo;
import one.digitalinnovation.gof.strategy.ComportamentoDefensivo;
import one.digitalinnovation.gof.strategy.ComportamentoNormal;
import one.digitalinnovation.gof.strategy.Robo;

/**
 * Demonstração consolidada dos padrões GoF trabalhados no laboratório
 * "Explorando Padrões de Projetos na Prática com Java" (DIO / Itaú Java com IA).
 *
 * <p>Nesta evolução do projeto original, os três padrões são exercitados
 * em um único fluxo com verificações explícitas de identidade do Singleton,
 * troca de comportamento em tempo de execução (Strategy) e uso da Facade
 * para migrar um cliente entre subsistemas (CEP + CRM).</p>
 */
public class BancoDemonstrativo {

    public static void main(String[] args) {
        System.out.println("=== Singleton ===");
        boolean singletonOk =
                SingletonLazy.getInstancia() == SingletonLazy.getInstancia()
                && SingletonEager.getInstancia() == SingletonEager.getInstancia()
                && SingletonLazyHolder.getInstancia() == SingletonLazyHolder.getInstancia();
        System.out.println("Singleton OK (mesma instância nas 3 variantes): " + singletonOk);
        if (!singletonOk) {
            throw new IllegalStateException("Singleton violado: instâncias diferentes retornadas");
        }

        System.out.println();
        System.out.println("=== Strategy ===");
        Robo robo = new Robo();
        robo.setComportamento(new ComportamentoNormal());
        robo.mover();
        robo.setComportamento(new ComportamentoDefensivo());
        robo.mover();
        robo.setComportamento(new ComportamentoAgressivo());
        robo.mover();

        System.out.println();
        System.out.println("=== Facade ===");
        Facade facade = new Facade();
        facade.migrarCliente("Noe Junior", "14801788");

        System.out.println();
        System.out.println("Demonstracao concluida: Singleton, Strategy e Facade OK.");
    }
}
