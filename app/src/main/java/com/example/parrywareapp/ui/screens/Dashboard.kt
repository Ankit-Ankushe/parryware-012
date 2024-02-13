import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.viewModel.CustomViewModel
@Composable
fun Dashboard(
  customViewModel: CustomViewModel,
  navController: NavHostController,
  context: Context
) {
  val tabViewModel = viewModel<TabViewModel>() // Creating TabViewModel instance

  val appState by customViewModel._stateFlow.collectAsState()

  // LaunchedEffect to perform initialization tasks
  LaunchedEffect(Unit) {
    customViewModel.onImageSelected("Dashboard", listOf())
    customViewModel.onVideoSelected(listOf())
    customViewModel.onServiceCallVisitDetailsEdit("", "", "", "")
    customViewModel.onServiceCallWorkDetailsEdit("", "", "", "", "")
  }

  // LaunchedEffect to fetch profile details and allocated/revisit calls if necessary
  LaunchedEffect(Unit) {
    customViewModel.getProfileDetails(appState.mobileNo)
    if (appState.allocatedCalls.isEmpty() || appState.revisitCalls.isEmpty()) {
      customViewModel.getPlumberId(appState.mobileNo) { plumberId ->
        if (plumberId != 0) {
          customViewModel.getAllocatedAndRevisitCalls(plumberId) {}
        }
      }
    }
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(Color.White),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      TabbedScreen(customViewModel, navController, context, tabViewModel) // Pass TabViewModel to TabbedScreen
    }
  }
}
