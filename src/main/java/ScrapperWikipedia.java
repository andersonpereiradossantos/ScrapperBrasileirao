import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ScrapperWikipedia {
    public static void main(String[] args) {

    	ChromeOptions options = new ChromeOptions();
    	options.addArguments("--headless");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://pt.wikipedia.org/wiki/Campeonato_Brasileiro_de_Futebol_de_2025_-_S%C3%A9rie_A");
        
        WebElement tabelaResultado = driver.findElement(By.className("plainrowheaders"));

        List<Equipe> equipes = new ArrayList<>();
        List<Resultado> resultados = new ArrayList<>();

        // Cabeçalho superior (colunas)
        List<WebElement> cabecalhoSuperior =
                tabelaResultado.findElements(
                    By.cssSelector("tbody tr:nth-child(1) th:not(:first-child)")
                );

        // Cabeçalho lateral (linhas)
        List<WebElement> cabecalhoLateral =
                tabelaResultado.findElements(
                    By.cssSelector("tbody tr:not(:nth-child(1)) th")
                );
        
        List<WebElement> listResultados =
                tabelaResultado.findElements(
                    By.cssSelector("tbody tr:not(:nth-child(1)) td:not(:first-child)")
                );

        for (int i = 0; i < cabecalhoSuperior.size(); i++) {
            String nomeColuna = cabecalhoSuperior.get(i).getText();
            String nomeLinha = cabecalhoLateral.get(i).getText();

            equipes.add(new Equipe(nomeLinha, nomeColuna));
        }
        
        int index = 0;
        
        for (int i = 0; i < equipes.size(); i++) {
        	for (int j = 0; j < equipes.size(); j++) {
        		if(i != j) {
        			String resultado = listResultados.get(index).getText();
        			//System.out.println(resultado);
        			resultados.add(new Resultado(equipes.get(i), equipes.get(j), Integer.parseInt(resultado.split("–")[0]), Integer.parseInt(resultado.split("–")[1])));
        			
        		}
        		index++;
			}
		}
        
        driver.quit();
        
        /*resultados.forEach(s -> {
        	System.out.println(
        		s.getCasa().getNome() + 
        		"  " +
				s.getGolCasa() +
				" - " +
				s.getGolVisitante() +
				"  " +
        		s.getVisitante().getNome()
    		);        	
    	});*/
        
        System.out.println("Maiores Goleadas do Campeanato");
        resultados.stream()
	        .map(r -> new AbstractMap.SimpleEntry<>(
	            r,
	            Math.abs(r.getGolCasa() - r.getGolVisitante())
	        ))
	        .sorted((a, b) -> b.getValue() - a.getValue())
	        .limit(5)
	        .forEach(e -> {
	            Resultado r = e.getKey();
	            System.out.println(
	                r.getCasa().getSigla() + " " +
	                r.getGolCasa() + " x " +
	                r.getGolVisitante() + " " +
	                r.getVisitante().getSigla() +
	                " | Saldo: " + e.getValue()
	            );
	        });
    }
}

