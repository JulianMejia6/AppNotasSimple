package com.julianMejia.appnotassimple.ui.view

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.julianMejia.appnotassimple.R
import com.julianMejia.appnotassimple.ui.theme.AppNotasSimpleTheme
import com.julianMejia.appnotassimple.ui.viewmodel.NoteViewModel

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: NoteViewModel
    private lateinit var adapter: ArrayAdapter<String>
    private val noteTitles = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView: ListView = findViewById(R.id.listView)
        val addButton: Button = findViewById(R.id.addButton)
        val titleInput: EditText = findViewById(R.id.titleInput)
        val contentInput: EditText = findViewById(R.id.contentInput)

        viewModel = ViewModelProvider(this).get(NoteViewModel::class.java)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, noteTitles)
        listView.adapter = adapter

        viewModel.notes.observe(this) { notes ->
            noteTitles.clear()
            noteTitles.addAll(notes.map { it.title })
            adapter.notifyDataSetChanged()
        }

        addButton.setOnClickListener {
            val title = titleInput.text.toString()
            val content = contentInput.text.toString()
            viewModel.addNote(title, content)
            titleInput.text.clear()
            contentInput.text.clear()
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val note = viewModel.notes.value?.get(position)
            note?.let { viewModel.deleteNote(it) }
        }

        viewModel.loadNotes()
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "When Haces tus momos en android studio\n El futuro es hoy oiste viejo?",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppNotasSimpleTheme {
        Greeting("Android")
    }
}