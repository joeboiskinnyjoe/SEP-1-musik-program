package viewModel;

// Én konstant pr. FXML-view (userData-titlen står i kommentaren)
public enum ViewState
{
  MAIN,                      // Music Library
  ALBUM_COLLECTION_LIST,     // Music List Album Viewer
  ALBUM_DETAIL,              // Album info viewer
  ADD_MUSIC_TO_ALBUM,        // Add Music to Album
  ALBUM_SETTINGS,            // Album Settings
  REMOVE_MUSIC,              // Remove Music
  REMOVE_MUSIC_WARNING,      // Music Collection List
  MUSIC_COLLECTION_LIST,     // Music Collection List
  MUSIC_DETAIL,              // Music Details
  ADD_MUSIC,                 // Add Music
  DELETE_WARNING             // Warning
}