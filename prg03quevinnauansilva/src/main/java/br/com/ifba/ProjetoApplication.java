package br.com.ifba;

import br.com.ifba.login.view.TelaDeLogin;
import br.com.ifba.usuario.controller.UsuarioIController;
import br.com.ifba.usuario.view.TelaCadastroUsuario;
import javax.swing.JFrame;
import javax.swing.UIManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@Slf4j
@SpringBootApplication(scanBasePackages = "br.com.ifba")
public class ProjetoApplication {

    public static void main(String[] args) {
        // As telas são criadas na inicialização
        aplicarNimbus();   

        ConfigurableApplicationContext context =
                new SpringApplicationBuilder(ProjetoApplication.class)
                        .headless(false)
                        .run(args);

        UsuarioIController usuarios = context.getBean(UsuarioIController.class);

        // Sem um usuário cadastrado: primeiro acesso
        // Com usuario cadastrado: login
        JFrame tela = usuarios.existeUsuario()
                ? context.getBean(TelaDeLogin.class)
                : context.getBean(TelaCadastroUsuario.class);

        java.awt.EventQueue.invokeLater(() -> tela.setVisible(true));
    }

    private static void aplicarNimbus() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException e) {
            log.warn("Nimbus indisponivel, usando o visual padrao", e);
        }
    }
}