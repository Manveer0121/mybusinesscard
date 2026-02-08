package com.example.mybusinesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardScreen()
        }
    }
}

@Composable
fun BusinessCardScreen() {
    Surface(
        modifier=Modifier.fillMaxSize(),
        color= Color(0xFFE6F4EA)
    ) { Box(modifier = Modifier.fillMaxSize()) {
            CenterSection(
                modifier=Modifier.align(Alignment.Center)
            )
            ContactSection(
                modifier=Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}
@Composable
fun CenterSection(modifier: Modifier =Modifier) {

    Column(
          modifier =modifier,
        horizontalAlignment=Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(110.dp)
                .background(Color(0xFF073042)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.android_logo),
                contentDescription  = "Android Logo",
                modifier = Modifier.size(70.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Manveer Singh",
            fontSize = 32.sp,
            fontWeight = FontWeight.Light,
            color  = Color.Black
        )

        Text(
            text = "Android Developer",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3ddc84))
    }
}

@Composable
fun ContactSection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom =40.dp),
        horizontalAlignment =Alignment.CenterHorizontally,
        verticalArrangement =Arrangement.spacedBy(25.dp)
    ) {
        ContactRow( Icons.Filled.Phone, "+1 403 951 0636")
        ContactRow( Icons.Filled.Share, "@AndroidDev")
        ContactRow( Icons.Filled.Email, "manveer@email.com")
    }
}


@Composable
fun ContactRow(icon: ImageVector, text: String) {
    Row(
        modifier = Modifier.width(180.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF3DDC84),
            modifier=Modifier.size(20.dp)
        )

        Spacer(modifier=Modifier.width(16.dp))
        Text(
            text = text,
            fontSize = 14.sp,
            color = Color.Black
        )
    }
}
@Preview(showBackground = true)

@Composable

fun PreviewBusinessCard() {
    BusinessCardScreen()
}


