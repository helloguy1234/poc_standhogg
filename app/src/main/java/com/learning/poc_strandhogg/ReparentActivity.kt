package com.learning.poc_strandhogg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.learning.poc_strandhogg.ui.theme.PoC_StrandHoggTheme

class ReparentActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PoC_StrandHoggTheme {
                Scaffold { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
                        Text(text = "ReparentActivity")
                        Text(text = "This activity has allowTaskReparenting='true'.")
                        Text(text = "If another app starts this activity, it will first appear in that app's task.")
                        Text(text = "But when you open THIS app again, it will 'reparent' itself to this app's task.")
                    }
                }
            }
        }
    }
}