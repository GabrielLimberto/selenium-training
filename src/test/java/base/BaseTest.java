package base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            // Chama o método para tirar o print antes de fechar tudo
            salvarPrintDaTela();

            driver.quit();
        }
    }

    // Método isolado para manter o tearDown limpo e fácil de explicar
    private void salvarPrintDaTela() {
        try {
            // 1. Diz para o Selenium: "Tire um print da tela agora e guarde na memória"
            File arquivoOriginal = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // 2. Define o caminho destino. Como vamos renovar a cada teste, usamos um nome fixo
            Path caminhoDestino = Paths.get("target/screenshots/ultima_execucao.png");

            // 3. Garante que a pasta 'target/screenshots' exista, se não, ele a cria
            Files.createDirectories(caminhoDestino.getParent());

            // 4. Move a imagem da memória para a pasta, substituindo a antiga (renovando)
            Files.copy(arquivoOriginal.toPath(), caminhoDestino, StandardCopyOption.REPLACE_EXISTING);

        } catch (Exception e) {
            System.out.println("Não foi possível salvar o print: " + e.getMessage());
        }
    }
}