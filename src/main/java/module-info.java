module TempSocket {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens lk.ijse.chat_room to javafx.fxml;
    exports lk.ijse.chat_room;
}