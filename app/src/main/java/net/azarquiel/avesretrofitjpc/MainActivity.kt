package net.azarquiel.avesretrofitjpc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import net.azarquiel.avesretrofitjpc.navigation.AppNavigation
import net.azarquiel.avesretrofitjpc.ui.theme.AvesRetrofitJPCTheme
import net.azarquiel.avesretrofitjpc.viewmodel.MainViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mainViewModel: MainViewModel = remember { MainViewModel(this@MainActivity) }
            AvesRetrofitJPCTheme {
                AppNavigation(mainViewModel)
            }
        }
    }
}