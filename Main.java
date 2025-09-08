import Controller.VeterinarioController;
import View.VeterinarioView;
import Model.Veterinario;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        VeterinarioController controller = new VeterinarioController();
        VeterinarioView view = new VeterinarioView();

        List<Veterinario> veterinarios = controller.listarVeterinarios();
        view.mostrarVeterinarios(veterinarios);
    }
}
