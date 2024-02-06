import android.graphics.Color.rgb
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.PermContactCalendar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection.Companion.In
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.theme.Blue100
import com.example.parrywareapp.ui.theme.Blue700
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun Help(customViewModel: CustomViewModel, navController: NavHostController) {
    // Define data for each box
    val boxData = listOf(
        BoxData("DASHBOARD", "Description 1", { BoxContent1() }),
        BoxData("CLOSE/RESCHEDULE CALLS", "Description 2", { BoxContent2() }),
        BoxData("FOOTER", "Description 3", { BoxContent3() }),
        BoxData("SIDE MENU", "Description 4", { BoxContent4() })
    )

    var expandedBox by remember { mutableStateOf<BoxData?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // First Box with 7% height
        item {
            Spacer(modifier = Modifier.height(14.dp))
            SimpleBox("VERSION : 0.3.7")
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Rest of the Boxes with 5% height
        items(boxData) { data ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(rgb(0,0,255)))
                    .padding(horizontal = 16.dp, vertical = 8.dp) // Added padding here
                    .clickable {
                        expandedBox = if (expandedBox == data) null else data
                    }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = data.title, color = Color.White)
                    if (expandedBox == data){
                        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "arrow down", tint = Color.White, modifier = Modifier.size(30.dp))
                    }
                    else{
                        Icon(imageVector = Icons.Default.ArrowRight, contentDescription = "arrow right", tint = Color.White, modifier = Modifier.size(30.dp))
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))

            if (expandedBox == data) {
                data.content()
            }
        }
    }
}

@Composable
fun SimpleBox(title: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(rgb(0,0,255)))
            .padding(16.dp)
    ) {
        Text(text = title, color = Color.White,  fontSize = 24.sp )
    }
}
@Composable
fun BoxContent1() {
    val modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)

    TextWithListIcon("In dashboard there are two tabs to indicate the number of open calls and calls that are rescheduled/need revisit.", modifier)
    TextWithListIcon("Each complaint will be displayed as cards. The cards contain the Complaint Number, Complaint Date, Customer Name, Location and Nature of Complaint. There are five icons", modifier)
    TextWithListIcon("To view the details of the complaints made by the customer. The below image is the sample screen for the details that will be displayed", modifier)
    TextWithListIcon("To call the Customer. Will be redirected to Keypad screen along with the customer's contact Number.", modifier)
    TextWithListIcon("To view the route map to reach the customer place from the current location of the technician. (You should allow the app turn on the location). The route map will be displayed only when the address of the customer is recognized by the google maps", modifier)
    TextWithListIcon("To view the history of the complaint number.", modifier)
}

@Composable
fun BoxContent2() {
    val modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)

    TextWithListIcon("Click on the arrow in the Complaint of the dashboard to fill in the details about the service offered.", modifier)
    TextWithListIcon("Touch on Warranty to choose whether the product is in warranty or not. If the product is in warrant you need to enter the purchase bill details and also you upload the image/video regarding the purchase detail.", modifier)
    TextWithListIcon("When you touch on select image the following screen will appear.", modifier)
    TextWithListIcon("If you had already taken the photo you can choose gallery to select the image. If you want to take a photo choose Camera. If you want to take video choose Video Camera", modifier)
    TextWithListIcon("You can fill in the other details like Model/Product Change, the defect type, the repairs type, the status of the complaint and type the remarks and click on the Button.", modifier)
    TextWithListIcon("You can reschedule the appointment if required by choosing Revisit in visit status. If the status is closed you will see the following screen", modifier)
    TextWithListIcon("You can enter the Bill No and the Amount against each row. (whichever is applicable).", modifier)
    TextWithListIcon("If required you can enter the replacement product details. The Otp code to close which is sent to the customer can be entered.", modifier)
}

@Composable
fun BoxContent3() {
    val modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)

    val myProfileText = buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
            append("My Profile: ")
        }
        append("To view the technician's details stored in the CRM Database.")
    }

    TextWithListIcon(myProfileText.toString(), modifier)

    val myHistoryText = buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
            append("History : ")
        }
        append(" By default it will display the calls assigned to them for the past seven days.")
    }

    TextWithListIcon(myHistoryText.toString(), modifier)
    TextWithListIcon("You can change the period to view the service history. Change the from and to date and click on search button. You can also search by the complaint Number.", modifier)
}

@Composable
fun BoxContent4() {
    val modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)

    TextWithListIcon("The side menu will be opened when you touch menu icon in the left top corner of the screen. Through the side menu also you can navigate to Dashboard, My Profie and History.", modifier)
    TextWithListIcon("Until you logout whenever you open the app you will be taken to dashboard. To logout click on the logout menu in the Side Menu When you click yes you will be logging out of the application.", modifier)
}

@Composable
fun TextWithListIcon(text: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = Icons.Default.Circle, contentDescription = "list", tint = Color.Black, modifier = Modifier.size(10.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text, color = Color.Black)
    }
}

data class BoxData(val title: String, val description: String, val content: @Composable () -> Unit)
