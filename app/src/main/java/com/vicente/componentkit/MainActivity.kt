package com.vicente.componentkit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.vicente.componentkit.ui.showcase.ComponentShowcaseScreen
import com.vicente.componentkit.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var useDynamic by rememberSaveable { mutableStateOf(true) }
            AppTheme(dynamicColor = useDynamic) {
                ComponentShowcaseScreen(
                    useDynamic = useDynamic,
                    onDynamicChange = { useDynamic = it }
                )
            }
        }
    }
}