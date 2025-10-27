package com.example.deeplinktry

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.deeplinktry.ui.theme.DeepLinkTryTheme

class TryLinkActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DeepLinkTryTheme {
                Scaffold(modifier = Modifier.Companion.fillMaxSize()) { innerPadding ->


                    Box(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Image(
                                modifier = Modifier.width(200.dp),
                                painter = painterResource(id = R.drawable.mena_logo),
                                contentDescription = null,
                            )

                            Text(
                                text = "This is Mena application",
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center,
                                fontFamily = FontFamily(
                                    Font(R.font.poppins_semi_bold),
                                ),
                                color = Color(0xFF111D2E),
                            )

                            Column(
                                modifier = Modifier.padding(top = 24.dp),
                                horizontalAlignment = Alignment.Start,
                            ) {
                                Text(
                                    text = "Linked",
                                    modifier = Modifier,
                                    textAlign = TextAlign.Center,
                                    fontFamily = FontFamily(
                                        Font(R.font.poppins_semi_bold),
                                    ),
                                    color = Color(0xFF111D2E),
                                )

                                Row(
                                    modifier = Modifier
                                        .padding(vertical = 8.dp)
                                        .clip(RoundedCornerShape(24.dp))
                                        .background(Color(0xFF111D2E))
                                        .padding(start = 8.dp, end = 24.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .padding(8.dp)
                                            .clip(RoundedCornerShape(24.dp))
                                            .size(36.dp)
                                    ) {
                                        Image(
                                            modifier = Modifier.fillMaxSize(),
                                            painter = painterResource(R.drawable.baseline_add_link_24),
                                            colorFilter = ColorFilter.tint(Color(0xFFFFFFFF)),
                                            contentDescription = null,
                                        )
                                    }
                                    Text(
                                        text = "${handleIntent(intent)}",
                                        modifier = Modifier,
                                        textAlign = TextAlign.Center,
                                        fontFamily = FontFamily(
                                            Font(R.font.poppins_semi_bold),
                                        ),
                                        fontSize = 24.sp,
                                        color = Color(0xFFFFFFFF),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private fun handleIntent(intent: Intent): String {
        val appLinkAction = intent.action
        val appLinkData: Uri? = intent.data
        return if (Intent.ACTION_VIEW == appLinkAction) {
            appLinkData?.getQueryParameter("name") ?: "Unknown";
        } else {
            "Unknown"
        }
    }


    private fun showData(appData: Uri) {

    }
}