
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;

public final class SmartBuildApp {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final String TITLE = "SmartBuild - DevSecOps Demo";

    private SmartBuildApp() {
        // prevents instantiation
    }

    public static void main(final String[] args) {
        SwingUtilities.invokeLater(() -> {
            final JFrame frame = new JFrame(TITLE);
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

            final JTabbedPane tabs = new JTabbedPane();
            tabs.add("Proyectos", wrap(new JLabel("Gestión de Proyectos")));
            tabs.add("Avances", wrap(new JLabel("Registro de Avances")));
            tabs.add("Presupuesto", wrap(new JLabel("Control de Presupuesto")));
            tabs.add("Usuarios", wrap(new JLabel("Administración de Usuarios")));
            tabs.add("Seguridad", wrap(new JLabel("Análisis SonarLint / SonarQube")));

            frame.add(tabs, BorderLayout.CENTER);
            frame.setPreferredSize(new Dimension(WIDTH, HEIGHT));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private static JLabel wrap(final JLabel label) {
        label.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        return label;
    }
}
