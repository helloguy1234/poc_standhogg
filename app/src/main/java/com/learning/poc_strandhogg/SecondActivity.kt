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

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PoC_StrandHoggTheme {
                Scaffold { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
                        Text(text = "SecondActivity")
                        Text(text = "This activity belongs to a DIFFERENT task because of taskAffinity and singleTask.")
                        Text(text = "Check the Recent Apps screen to see two separate task cards for this app.")
                    }
                }
            }
        }
    }
}