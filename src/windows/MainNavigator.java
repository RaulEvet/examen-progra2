package windows;

public class MainNavigator {
    public MainNavigator() {
        showLogin();
    }

    public void showLogin() {
        new LoginWindow(this);
    }

    public void showGrades() {
        new GradesWindow();
    }

    public void setAction(String actionRoute) {
        // Comparar Strings con == compara referencias (si son el mismo objeto en
        // memoria), no su contenido. Solo funciona con literales por el string pool;
        // un String creado en tiempo de ejecución (new String, concatenación, input)
        // daría false aunque el texto sea igual. Para comparar texto se usa equals().
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}
