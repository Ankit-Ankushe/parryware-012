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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.technician.parrywareapp.BuildConfig
import com.technician.parrywareapp.R
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun Help(customViewModel: CustomViewModel, navController: NavHostController) {
    // Define data for each box
    val boxData = listOf(
        BoxData(stringResource(R.string.dashboard), "Description 1", { BoxContent1() }),
        BoxData(stringResource(R.string.closed_calls), "Description 2", { BoxContent2() }),
        BoxData(stringResource(R.string.footer), "Description 3", { BoxContent3() }),
        BoxData(stringResource(R.string.side_menu), "Description 4", { BoxContent4() })
    )

    var expandedBox by remember { mutableStateOf<BoxData?>(null) }
    val versionName = com.technician.parrywareapp.BuildConfig.VERSION_NAME
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // First Box with 7% height
        item {
            Spacer(modifier = Modifier.height(14.dp))
            SimpleBox("VERSION : $versionName")
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Rest of the Boxes with 5% height
        items(boxData) { data ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(rgb(0, 0, 255)))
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
            .background(Color(rgb(0, 0, 255)))
            .padding(16.dp)
    ) {
        Text(text = title, color = Color.White,  fontSize = 24.sp )
    }
}
@Composable
fun BoxContent1() {
    val modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)

    TextWithListIcon(stringResource(id = R.string.dashboard_para_1), modifier)
    TextWithListIcon(stringResource(id = R.string.dashboard_para_2), modifier)
    TextWithListIcon(stringResource(id = R.string.dashboard_para_3), modifier)
    TextWithListIcon(stringResource(id = R.string.dashboard_para_4), modifier)
    TextWithListIcon(stringResource(id = R.string.dashboard_para_5), modifier)
    TextWithListIcon(stringResource(id = R.string.dashboard_para_6), modifier)
}

@Composable
fun BoxContent2() {
    val modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)

    TextWithListIcon(stringResource(id = R.string.closed_calls_para_1), modifier)
    TextWithListIcon(stringResource(id = R.string.closed_calls_para_2), modifier)
    TextWithListIcon(stringResource(id = R.string.closed_calls_para_3), modifier)
    TextWithListIcon(stringResource(id = R.string.closed_calls_para_4), modifier)
    TextWithListIcon(stringResource(id = R.string.closed_calls_para_5), modifier)
    TextWithListIcon(stringResource(id = R.string.closed_calls_para_6), modifier)
    TextWithListIcon(stringResource(id = R.string.closed_calls_para_7), modifier)
    TextWithListIcon(stringResource(id = R.string.closed_calls_para_8), modifier)
}

@Composable
fun BoxContent3() {
    val modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)

    val myProfileText = buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
            append(stringResource(id = R.string.footer_heading_1))
        }
        append(stringResource(id = R.string.footer_para_1))
    }

    TextWithListIcon(myProfileText.toString(), modifier)

    val myHistoryText = buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
            append(stringResource(id = R.string.footer_heading_2))
        }
        append(stringResource(id = R.string.footer_para_2))
    }

    TextWithListIcon(myHistoryText.toString(), modifier)
    TextWithListIcon(stringResource(id = R.string.footer_para_3), modifier)
}

@Composable
fun BoxContent4() {
    val modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)

    TextWithListIcon(stringResource(id = R.string.side_menu_para_1), modifier)
    TextWithListIcon(stringResource(id = R.string.side_menu_para_2), modifier)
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
