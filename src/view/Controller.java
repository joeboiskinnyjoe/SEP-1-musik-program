package view;

import view.ViewHandler;

// Fælles basis for alle controllere
public abstract class Controller<VM>
{
  protected ViewHandler viewHandler;
  protected VM viewModel;
}
