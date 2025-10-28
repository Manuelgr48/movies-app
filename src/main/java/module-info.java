module edu.liceolapaz.mgr.movie {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.liceolapaz.mgr.movie to javafx.fxml;
    exports edu.liceolapaz.mgr.movie;
}