package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.YamanPage;

public class AcessaSiteTest extends BaseTest {

    @Test
    public void siteDaYaman() {
        // 1. Usa a variável 'driver' herdada diretamente do BaseTestWeb
        driver.get("https://www.yaman.com.br/");

        // 2. Passa a variável direto para a Page Object
        YamanPage yamanPage = new YamanPage(driver);

        // 3. Ações e Validações
        yamanPage.linkSobre();
        yamanPage.clicarEntrarEmContato();
        yamanPage.digitarNome("Gabriel");
        yamanPage.digitarEmpresa("Yaman");
        yamanPage.validarTituloPagina();
    }
}