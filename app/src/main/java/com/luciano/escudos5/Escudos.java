package com.luciano.escudos5;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** Lote 5: mais 10 programas rodando no Android Studio.
 *  Logica pura em Java (sem Android), para testar 100/100 fora do aparelho.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}

    public static final class Mosca {
        private final String assinatura;
        private int anomalias = 0;
        public Mosca(String conteudoProtegido) { this.assinatura = sha256(conteudoProtegido); }
        public boolean integro(String conteudoAtual) { return assinatura.equals(sha256(conteudoAtual)); }
        public boolean ovoArmadilha(String conteudoAtual) {
            if (integro(conteudoAtual)) return false;
            anomalias++; return true;
        }
        public int anomalias() { return anomalias; }
    }

    public static String sha256(String s) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x));
            return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    static boolean contem(String texto, String... sinais) {
        String t = texto == null ? "" : texto.toLowerCase(Locale.ROOT);
        for (String s : sinais) if (t.contains(s)) return true;
        return false;
    }

    // 1) Armadilha da Mosca: ovo trava quem tenta entrar com assinatura errada
    public static boolean ovoTrava(boolean assinaturaConfere, boolean tentouEntrar) {
        return tentouEntrar && !assinaturaConfere;
    }

    // 2) Central de Demos: pronta com repositorios e cards no ar
    public static boolean centralPronta(int repositorios, int cards) {
        return repositorios > 0 && cards >= 10 && cards <= repositorios;
    }

    // 3) Jogo Carnaval: pontos por acerto, desconto por erro, nunca negativo
    public static int pontosCarnaval(int acertos, int erros) {
        return Math.max(0, acertos * 10 - erros * 2);
    }
    public static boolean venceuCarnaval(int pontos) { return pontos >= 50; }

    // 4) Terra Medidas: raio medio da Terra 6371 km
    public static boolean dentroDaTerra(double distanciaDoCentroKm) {
        return distanciaDoCentroKm >= 0 && distanciaDoCentroKm <= 6371.0;
    }
    public static double circunferenciaKm(double raioKm) {
        return raioKm <= 0 ? 0 : 2 * Math.PI * raioKm;
    }

    // 5) Calculadora de Buraco Negro: raio de Schwarzschild ~2,95 km por massa solar
    public static double raioSchwarzschildKm(double massasSolares) {
        return massasSolares <= 0 ? 0 : 2.95 * massasSolares;
    }
    public static boolean dentroDoHorizonte(double distanciaKm, double massasSolares) {
        return distanciaKm >= 0 && distanciaKm <= raioSchwarzschildKm(massasSolares);
    }

    // 6) Contribuicao Linux: testado, licenca livre e documentado
    public static boolean contribuicaoPronta(boolean testado, boolean licencaLivre,
                                             boolean documentado) {
        return testado && licencaLivre && documentado;
    }

    // 7) Controle de Vendas: total da venda e alerta de estoque baixo
    public static double totalVenda(double preco, int quantidade) {
        return (preco < 0 || quantidade < 0) ? 0 : preco * quantidade;
    }
    public static boolean estoqueBaixo(int quantidade) { return quantidade <= 5; }

    // 8) Doces e Salgados: pedido valido com item e endereco de entrega
    public static boolean pedidoValido(int itens, boolean temEntrega) {
        return itens > 0 && temEntrega;
    }
    public static double totalPedido(double subtotal, double entrega) {
        return (subtotal < 0 || entrega < 0) ? 0 : subtotal + entrega;
    }

    // 9) Vulnerabilidade PHP: sinal perigoso no codigo
    public static boolean phpRisco(String sinal) {
        return contem(sinal, "eval(", "md5($senha", "upload sem validar",
                "sql direto", "senha no codigo", "echo $_get");
    }

    // 10) Scanner de Seguranca PHP: nota cai 10 por erro, aprovado com 70+
    public static int notaSeguranca(int erros) {
        return Math.max(0, 100 - Math.max(0, erros) * 10);
    }
    public static boolean scannerAprovado(int erros) { return notaSeguranca(erros) >= 70; }

    public static String[] programas() {
        return new String[]{
            "1. Armadilha da Mosca","2. Central de Demos",
            "3. Jogo Carnaval","4. Terra Medidas",
            "5. Calculadora de Buraco Negro","6. Contribuicao Linux",
            "7. Controle de Vendas","8. Doces e Salgados",
            "9. Vulnerabilidade PHP","10. Scanner de Seguranca PHP",
            "Mosca Imune sempre ativa"};
    }

    public static String demonstracao() {
        StringBuilder b = new StringBuilder();
        for (String p : programas()) b.append(p).append("\n");
        b.append("\nOvo trava invasor? ").append(ovoTrava(false, true));
        b.append("\nCentral pronta? ").append(centralPronta(128, 20));
        b.append("\nPontos Carnaval: ").append(pontosCarnaval(8, 2));
        b.append("\nRaio do buraco negro (10 sois): ").append(raioSchwarzschildKm(10)).append(" km");
        b.append("\nPHP com eval em risco? ").append(phpRisco("eval($codigo)"));
        return b.toString();
    }
}
