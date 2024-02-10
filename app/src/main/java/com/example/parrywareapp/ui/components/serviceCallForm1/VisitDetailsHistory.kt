package com.example.parrywareapp.ui.components.serviceCallForm1
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Forward
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.*
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.parrywareapp.ui.theme.Blue700

@Composable
fun visitDetailsHistory(){

    Column(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .shadow(
                elevation = 10.dp,
                RoundedCornerShape(5.dp)
            )
            .background(Color.White)
            .padding(7.dp)
        ,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text("Visit Datails",
                Modifier.padding(0.dp, 5.dp),
                Blue700,
                fontWeight = FontWeight.W700)
            CollapsibleContainer()
        }
    }
}

@Composable
fun CollapsibleContainer(){
    var expanded by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxWidth(),
        color = Color.White,
    ) {
        Column(
            modifier = Modifier
                .clickable { expanded = !expanded }
        ) {
            Row(
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(5.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Visit Date: ${""}")
                }
                ExpandCollapseIcon(expanded = expanded)
            }

            if (expanded) {
                Text("Visit Remarks: ${""}", overflow = TextOverflow.Ellipsis)
                Text("Purchase Details: ${""}", overflow = TextOverflow.Ellipsis)
                Text("Replacement: ${""}", overflow = TextOverflow.Ellipsis)
                Text("End Date: ${""}")
                Text("Revisit Date: ${""}")
                Text("Labour Bill No: ${""}")
                Text("Labour Bill Amount: ${""}")
                Text("Products Bill No: ${""}")
                Text("Products Bill Amount: ${""}")
                Text("Spares Bill No: ${""}")
                Text("Spares Bill Amount: ${""}")
                Text("CC Expenses Bill No: ${""}")
                Text("CC Expenses Amount: ${""}")
                Text("Others Bill No: ${""}")
                Text("Others Bill Amount: ${""}")
                Text("Defect Name: ${""}")
                Text("Repair Name: ${""}")
            }
        }
    }
}

@Composable
fun ExpandCollapseIcon(expanded: Boolean) {
    val icon: ImageVector = if (expanded) Icons.Filled.Forward else Icons.Filled.Forward
    Icon(
        imageVector = icon,
        contentDescription = if (expanded) "Collapse" else "Expand",
        modifier = Modifier.padding(horizontal = 8.dp)
    )
}