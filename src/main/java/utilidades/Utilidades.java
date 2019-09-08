package utilidades;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import servicos.Driver;

public class Utilidades extends Driver {

	// encontra o elemento desejado
	public static WebElement acharElemento(By by) {
		return driver.findElement(by);
	}

	// Método de espera explícita
	public static void espera(int iTimeInMillis) {
		try {
			Thread.sleep(iTimeInMillis);
		} catch (InterruptedException ex) {
			ex.printStackTrace();
		}
	}

	// clica em um elemento da página
	public static void clicar(By elemento) {
		acharElemento(elemento).click();
	}

	// acha o campo desejado, limpa e insere o texto recebido como parâmetro no método
	public static void limpaEInsereTextoWait(String texto, By campo) {
		if (acharElemento(campo).isDisplayed()) {
			acharElemento(campo).clear();
			acharElemento(campo).sendKeys(texto);
		}
	}
	
	//seleciona Opção de um combo pelo seu texto vísivel que é passado como parâmetro
	public static void selecionarComboPorTextoVisivel(By by, String visibleText) {
		WebElement element = acharElemento(by);
		Select combo = new Select(element);
		combo.selectByVisibleText(visibleText);
	}
	
	//rola a barra até o elemento passado como parâmetro
	public static void scroll(By elemento) {
		JavascriptExecutor jse = (JavascriptExecutor) Driver.getInstance();
		jse.executeScript("arguments[0].scrollIntoView();", Driver.getInstance().findElement(elemento));
	}
	// tira screenshot e armazena na pasta "Evidências"
	public void screenshot(String nomeTeste) {
		try {
			String pasta = System.getProperty("user.dir").concat("\\Evidências");
			TakesScreenshot fonte = (TakesScreenshot) servicos.Driver.getInstance();
			File fnt = fonte.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(fnt, new File(pasta + "\\Teste_" + nomeTeste + ".png"));
		} catch (Exception e) {
			System.out.println("Erro na Escrita de arquivo.");
		}
	}
}
