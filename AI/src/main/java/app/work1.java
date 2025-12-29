import java.io.File;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;


public class work1 extends Application {
    int count = 0;
    Bigin bigin=new Bigin();
    // 创建字符串格式的媒体源路径
            String url = new File("E:\\背景图\\蟹堡王.mp4").getAbsoluteFile().toURI().toString();
            // 创建媒体对象
            Media media = new Media(url);
            // 创建媒体播放器
            MediaPlayer mPlayer = new MediaPlayer(media);
            // 创建媒体播放视图
            MediaView mView = new MediaView(mPlayer);
    @Override
    public void start(Stage stage) throws Exception {
        Label loadBtn = new Label("", new ImageView(new Image("图标\\进入1.jpg", 140, 80, true, true)));
        loadBtn.setStyle("-fx-background-color:while" + "");
        loadBtn.setFont(new Font("华文琥珀", 20));
        loadBtn.setPrefSize(140, 80);
        loadBtn.setCenterShape(true);
        GridPane gp = new GridPane();
        gp.addRow(1, loadBtn);
        gp.setMargin(loadBtn, new Insets(0, 0, 0, 250));
        loadBtn.setStyle("-fx-cursor:hand");
        loadBtn.setOnMouseClicked(event -> {
            stage.close();
            mPlayer.stop();
            Loading loading = new Loading(new Stage());
            loading.show();
            new Thread(() -> {
                while (true) {
                    count++;
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    if (count >= 4) {
                        loading.closeStage();
                        Platform.runLater(() -> {
                            try {
                                new Logins().start(stage);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        });
                        break;
                    }
                }
            }).start();
//            new Thread(() -> {
//                // try {
//                // Thread.sleep(4000);
//                // } catch (InterruptedException e1) {
//                // e1.printStackTrace();
//                // }
//                
//            }).start();
        });

        // 设置媒体播放视图的宽度和高度
                    mView.setFitWidth(600);
                    mView.setFitHeight(600);
                    gp.setAlignment(Pos.BOTTOM_CENTER);
                    gp.addRow(0, mView);
                    mPlayer.play();
                    stage.setScene(new Scene(gp, 600, 500));
                    stage.setTitle("蟹堡王loading");
           
                    stage.show();
        
        // ------------------------------------------------

    }

    public static void main(String[] args) {
        launch(args);
    }
}
