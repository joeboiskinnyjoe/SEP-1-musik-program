package view;

import javafx.fxml.FXML;

// Advarsel om at musik fjernes fra et album (musikken findes stadig i programmet)
public class RemoveMusicWarningController extends Controller
{
  private boolean confirmed;

  @Override public void reset()
  {
    confirmed = false;
  }

  public boolean isConfirmed()
  {
    return confirmed;
  }

  @FXML private void onRemoveClicked()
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