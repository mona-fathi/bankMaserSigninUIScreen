package com.app.bankmaser

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.app.bankmaser.ui.theme.BankMaserTheme
import com.app.bankmaser.ui.theme.Red
import com.app.bankmaser.utils.LocaleUtils.setLocale
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("settings", Context.MODE_PRIVATE)
        val language = prefs.getString("language", "en") ?: "en"
        val context = com.app.bankmaser.utils.LocaleUtils.setLocale(newBase, language)
        super.attachBaseContext(context)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashscreen = installSplashScreen()
        var keepSplashScreen = true
        super.onCreate(savedInstanceState)
        splashscreen.setKeepOnScreenCondition { keepSplashScreen }
        lifecycleScope.launch {
            delay(500)
            keepSplashScreen = false
        }
        enableEdgeToEdge()
        window.requestFeature(android.view.Window.FEATURE_NO_TITLE)

        setContent {
            BankMaserTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    bankMaser()

                }
            }
        }
    }
}

fun changeLanguage(context: Context, languageCode: String) {
    val newContext = setLocale(context, languageCode)

    val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
    prefs.edit().putString("language", languageCode).apply()

    (context as? Activity)?.recreate()
}

@Composable
fun bankMaser(modifier: Modifier = Modifier) {
    var password by remember { mutableStateOf("") }
    var username by rememberSaveable { mutableStateOf("") }
    val isLoginEnabled = username.isNotBlank() && password.isNotBlank()
    val context = LocalContext.current
    val helpfont = dimensionResource(id = R.dimen.text_size_small).value.sp

    Column(
        modifier = Modifier
            .padding(top = 5.dp)
            .padding(horizontal = 10.dp)
    ) {

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 60.dp)

        ) {
            Image(
                painter = painterResource(R.drawable.bm_icon),
                contentDescription = "bank amser logo",
                modifier = Modifier

            )
            Text(
                text = stringResource(R.string.lang),
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                color = Red,
                modifier = Modifier
                    .padding(end = 8.dp)
                    .clickable {
                        val currentLang =
                            context.getSharedPreferences("settings", Context.MODE_PRIVATE)
                                .getString("language", "en")

                        val newLang = if (currentLang == "en") "ar" else "en"

                        changeLanguage(context, newLang)
                    }
            )

        }

        outlineTextField(stringResource(R.string.username), username, { username = it })
        PasswordOutlinedTextField(stringResource(R.string.password), password, { password = it })
        Text(
            text = stringResource(R.string.forget_username_password),
            fontSize = helpfont,
            textDecoration = TextDecoration.Underline,

            )
        ButtonField(stringResource(R.string.login), isLoginEnabled, context)



        Text(
           text= buildAnnotatedString {
                append(stringResource(R.string.needhelp))
                withLink(
                    LinkAnnotation.Clickable(
                        tag = "contactUs",
                        styles = TextLinkStyles(SpanStyle(color = Red, fontSize =helpfont)),
                        linkInteractionListener = {
                            Toast.makeText(context, "contact us clicked", Toast.LENGTH_SHORT).show()
                        }
                    )
                ) {
                    append(stringResource(R.string.contact_us))
                }

            },
            modifier.padding(top = 8.dp),
            fontSize = helpfont
        )
        HorizontalDivider(
            thickness = 1.dp,
            color = Color.LightGray,
            modifier = Modifier.padding(top = 60.dp)
        )
        val info1 = stringResource(R.string.our_product)
        val info2 = stringResource(R.string.exchange_rate)
        val info3 = stringResource(R.string.security_tips)
        val info4 = stringResource(R.string.nearest_branch_or_atm)
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Services(
                R.drawable.our_products,
                info1,
                modifier = Modifier.weight(1f),
                { Toast.makeText(context, "$info1  clicked", Toast.LENGTH_SHORT).show() }
            )
            Services(
                R.drawable.exchange_rate, info2, modifier = Modifier.weight(1f),
                { Toast.makeText(context, "$info2  clicked", Toast.LENGTH_SHORT).show() })
            Services(
                R.drawable.security_tips, info3, modifier = Modifier.weight(1f),
                { Toast.makeText(context, "$info3  clicked", Toast.LENGTH_SHORT).show() })
            Services(
                R.drawable.nearest_branch_or_atm,
                info4,
                modifier = Modifier.weight(1f),
                { Toast.makeText(context, "$info4  clicked", Toast.LENGTH_SHORT).show() }

            )

        }

    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun bankmaserPreview() {
    BankMaserTheme {
        bankMaser()
    }
}