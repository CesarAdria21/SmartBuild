import javax.swing.*;
import java.awt.*;

public class SmartBuildApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SmartBuild - DevSecOps Demo");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JTabbedPane tabs = new JTabbedPane();

            tabs.add("Proyectos", new JLabel("📁 Gestión de Proyectos"));
            tabs.add("Avances", new JLabel("🏗️ Registro de Avances"));
            tabs.add("Presupuesto", new JLabel("💰 Control de Presupuesto"));
            tabs.add("Usuarios", new JLabel("👷‍♂️ Administración de Usuarios"));
            tabs.add("Seguridad", new JLabel("🛡️ Análisis SonarLint / SonarQube"));

            frame.add(tabs, BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }
}
