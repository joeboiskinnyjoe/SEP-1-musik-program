package view;

import viewModel.MusicCardViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MusicCardController extends Controller<viewModel.MusicCardViewModel>
{
  @FXML private Label titleLabel;
  @FXML private Label artistLabel;
  @FXML private Label typeLabel;
  @FXML private Label releaseDateLabel;
}
