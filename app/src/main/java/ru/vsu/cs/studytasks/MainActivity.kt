package ru.vsu.cs.studytasks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.vsu.cs.studytasks.ui.TasksScreen
import ru.vsu.cs.studytasks.ui.theme.StudyTasksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudyTasksTheme {
                TasksScreen()
            }
        }
    }
}
