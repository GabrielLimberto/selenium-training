package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class YamanPage extends BasePage {

    // --- Mapeamento ---
    @FindBy(linkText = "Sobre nós")
    private static WebElement bttnSobre;

    @FindBy(partialLinkText = " em contato")
    private static WebElement bttnEntrarContato;

    @FindBy(id = "name")
    private static WebElement inputNome;

    @FindBy(name = "company")
    private static WebElement inputEmpresa;

    // --- Construtor ---
    public YamanPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // --- Métodos de Ação ---
    public void linkSobre() {
        click(bttnSobre);
    }

    public void clicarEntrarEmContato() {
        click(bttnEntrarContato);
    }

    public void digitarNome(String text) {
        sendKeys(inputNome, text);
    }

    public void digitarEmpresa(String text) {
        sendKeys(inputEmpresa, text);
    }

    public void validarTituloPagina() {
        assertTrue(driver.getTitle().contains("Yaman"));
    }
}