

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

    public class work2 {

        protected Stage stage;
        protected StackPane root;
        protected Label messageLb;

        public work2(Stage owner) {
            ImageView loadingView = new ImageView(
                    new Image("img\\汉堡加载界面.jfif"));
            messageLb = new Label("稍等！美味蟹堡马上送达");
            messageLb.setFont(new Font("华文琥珀",20));
            messageLb.setStyle("-fx-Text-fill:brown");
            root = new StackPane();
            root.setMouseTransparent(true);
            root.setPrefSize(owner.getWidth(), owner.getHeight());
            root.setBackground(new Background(new BackgroundFill(Color.rgb(0, 0, 0, 0), null, null)));
            root.getChildren().addAll(loadingView, messageLb);
            root.setMargin(messageLb, new Insets(500,0,0,0));
            Scene scene = new Scene(root);
            scene.setFill(Color.TRANSPARENT);

            stage = new Stage();
            stage.setScene(scene);
            stage.setResizable(false);
            stage.initOwner(owner);
            stage.initStyle(StageStyle.TRANSPARENT);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.getIcons().addAll(owner.getIcons());
            stage.setX(owner.getX());
            stage.setY(owner.getY());
            stage.setHeight(owner.getHeight());
            stage.setWidth(owner.getWidth());
        }
//Timer
        // 更改信息
        public void showMessage(String message) {
            Platform.runLater(() -> messageLb.setText(message));
        }

        // 显示
        public void show() {
            Platform.runLater(() -> stage.show());
        }

        // 关闭
        public void closeStage() {
            Platform.runLater(() -> stage.close());
        }
    }

    
