module ehb.project.shortburstchartviewer {
    requires javafx.controls;
    requires javafx.fxml;
    requires xchart;


    opens ehb.project.shortburstchartviewer to javafx.fxml;
    exports ehb.project.shortburstchartviewer;
}