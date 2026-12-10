package view;

import javafx.fxml.FXML;

public class DeleteWarningController extends Controller
{
  private boolean confirmed;

  @Override public void reset()
  {
    confirmed = false;
  }

  // Spørges af ViewHandler, når vinduet er lukket
  public boolean isConfirmed()
  {
    return confirmed;
  }

  @FXML private void onDeleteClicked()
  {
    confirmed = true;
    viewHandler.close(root);
  }

  @FXML private void onCancelClicked()
  {
    confirmed = false;
    viewHandler.close(root);
  }
}