
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.CharacterController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        CharacterManager manager = new CharacterManager();

        manager.addCharacter(
            new Character("Arjuna", CharacterType.WARRIOR, 5, 500, 80)
        );

        manager.addCharacter(
            new Character("Merlin", CharacterType.MAGE, 8, 350, 120)
        );

        manager.addCharacter(
            new Character("Legolas", CharacterType.ARCHER, 6, 400, 90)
        );

        manager.addCharacter(
            new Character("Luna", CharacterType.HEALER, 4, 300, 40)
        );

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource(
                "/com/unpri/charactermanager/view/CharacterView.fxml"
            )
        );

        Scene scene = new Scene(loader.load(), 1000, 650);

        CharacterController controller = loader.getController();
        controller.setManager(manager);

        stage.setTitle("Character Manager - TP19");
        stage.setScene(scene);
        stage.setMinWidth(850);
        stage.setMinHeight(550);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
