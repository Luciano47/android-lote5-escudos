import com.luciano.escudos5.Escudos;
public class Testar100 {
    static int ok=0,total=0;
    static void c(boolean v){ total++; if(v) ok++; else System.out.println("FALHOU #"+total); }
    public static void main(String[] a){
        // 1 Armadilha da Mosca 10
        c(Escudos.ovoTrava(false,true));
        c(!Escudos.ovoTrava(true,true));
        c(!Escudos.ovoTrava(false,false));
        c(!Escudos.ovoTrava(true,false));
        Escudos.Mosca m=new Escudos.Mosca("programa");
        c(m.integro("programa"));
        c(!m.integro("programa mexido"));
        c(!m.ovoArmadilha("programa"));
        c(m.ovoArmadilha("invasor"));
        c(m.anomalias()==1);
        c(Escudos.sha256("mosca").length()==64);
        // 2 Central de Demos 10
        c(Escudos.centralPronta(128,20));
        c(Escudos.centralPronta(10,10));
        c(!Escudos.centralPronta(128,9));
        c(!Escudos.centralPronta(0,10));
        c(!Escudos.centralPronta(5,10));
        c(Escudos.centralPronta(100,100));
        c(!Escudos.centralPronta(100,101));
        c(Escudos.centralPronta(50,10));
        c(!Escudos.centralPronta(-1,10));
        c(Escudos.centralPronta(131,11));
        // 3 Jogo Carnaval 10
        c(Escudos.pontosCarnaval(8,2)==76);
        c(Escudos.pontosCarnaval(0,0)==0);
        c(Escudos.pontosCarnaval(1,10)==0);
        c(Escudos.pontosCarnaval(5,0)==50);
        c(Escudos.venceuCarnaval(50));
        c(!Escudos.venceuCarnaval(49));
        c(Escudos.venceuCarnaval(100));
        c(!Escudos.venceuCarnaval(0));
        c(Escudos.pontosCarnaval(10,5)==90);
        c(Escudos.pontosCarnaval(3,1)==28);
        // 4 Terra Medidas 10
        c(Escudos.dentroDaTerra(0));
        c(Escudos.dentroDaTerra(6371));
        c(!Escudos.dentroDaTerra(6372));
        c(!Escudos.dentroDaTerra(-1));
        c(Escudos.dentroDaTerra(3000));
        c(Math.abs(Escudos.circunferenciaKm(6371)-40030)<5);
        c(Escudos.circunferenciaKm(0)==0);
        c(Escudos.circunferenciaKm(-5)==0);
        c(Math.abs(Escudos.circunferenciaKm(1)-6.283)<0.01);
        c(!Escudos.dentroDaTerra(10000));
        // 5 Buraco Negro 10
        c(Math.abs(Escudos.raioSchwarzschildKm(1)-2.95)<0.001);
        c(Math.abs(Escudos.raioSchwarzschildKm(10)-29.5)<0.001);
        c(Escudos.raioSchwarzschildKm(0)==0);
        c(Escudos.raioSchwarzschildKm(-3)==0);
        c(Escudos.dentroDoHorizonte(2,1));
        c(!Escudos.dentroDoHorizonte(3,1));
        c(Escudos.dentroDoHorizonte(29.5,10));
        c(!Escudos.dentroDoHorizonte(30,10));
        c(!Escudos.dentroDoHorizonte(-1,10));
        c(Math.abs(Escudos.raioSchwarzschildKm(100)-295)<0.001);
        // 6 Contribuicao Linux 10
        c(Escudos.contribuicaoPronta(true,true,true));
        c(!Escudos.contribuicaoPronta(false,true,true));
        c(!Escudos.contribuicaoPronta(true,false,true));
        c(!Escudos.contribuicaoPronta(true,true,false));
        c(!Escudos.contribuicaoPronta(false,false,false));
        c(Escudos.contribuicaoPronta(true,true,true)==true);
        c(!Escudos.contribuicaoPronta(false,false,true));
        c(!Escudos.contribuicaoPronta(false,true,false));
        c(!Escudos.contribuicaoPronta(true,false,false));
        c(Escudos.sha256("linux").length()==64);
        // 7 Controle de Vendas 10
        c(Escudos.totalVenda(10,3)==30);
        c(Escudos.totalVenda(0,5)==0);
        c(Escudos.totalVenda(-1,5)==0);
        c(Escudos.totalVenda(10,-1)==0);
        c(Math.abs(Escudos.totalVenda(9.90,2)-19.80)<0.001);
        c(Escudos.estoqueBaixo(5));
        c(Escudos.estoqueBaixo(0));
        c(!Escudos.estoqueBaixo(6));
        c(!Escudos.estoqueBaixo(100));
        c(Escudos.estoqueBaixo(1));
        // 8 Doces e Salgados 10
        c(Escudos.pedidoValido(1,true));
        c(!Escudos.pedidoValido(0,true));
        c(!Escudos.pedidoValido(3,false));
        c(!Escudos.pedidoValido(0,false));
        c(Escudos.pedidoValido(10,true));
        c(Escudos.totalPedido(50,10)==60);
        c(Escudos.totalPedido(50,0)==50);
        c(Escudos.totalPedido(-1,10)==0);
        c(Escudos.totalPedido(50,-1)==0);
        c(Math.abs(Escudos.totalPedido(33.50,6.50)-40)<0.001);
        // 9 Vulnerabilidade PHP 10
        c(Escudos.phpRisco("eval($codigo)"));
        c(Escudos.phpRisco("md5($senha)"));
        c(Escudos.phpRisco("upload sem validar"));
        c(Escudos.phpRisco("sql direto na consulta"));
        c(Escudos.phpRisco("senha no codigo"));
        c(Escudos.phpRisco("echo $_GET['x']"));
        c(!Escudos.phpRisco("consulta preparada"));
        c(!Escudos.phpRisco("hash forte de senha"));
        c(!Escudos.phpRisco(""));
        c(!Escudos.phpRisco(null));
        // 10 Scanner PHP 10
        c(Escudos.notaSeguranca(0)==100);
        c(Escudos.notaSeguranca(1)==90);
        c(Escudos.notaSeguranca(3)==70);
        c(Escudos.notaSeguranca(10)==0);
        c(Escudos.notaSeguranca(20)==0);
        c(Escudos.notaSeguranca(-2)==100);
        c(Escudos.scannerAprovado(0));
        c(Escudos.scannerAprovado(3));
        c(!Escudos.scannerAprovado(4));
        c(Escudos.programas().length==11);
        System.out.println(ok+"/"+total);
        if(ok!=100||total!=100) System.exit(1);
    }
}
