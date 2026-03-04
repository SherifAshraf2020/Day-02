package com.example.stateflowandstateshared

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stateflowandstateshared.ui.theme.StateFlowAndStateSharedTheme
import androidx.lifecycle.viewmodel.compose.viewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StateFlowAndStateSharedTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel =viewModel<SearchViewModel>()
                    val results by viewModel.searchResults.collectAsState( emptyList())

                    SearchScreen(modifier = Modifier.padding(innerPadding),
                        results = results,
                        onSearchValue = {
                            viewModel.onSearchInputChanged(it)
                        }
                    )

                }
            }
        }
    }
}

@Composable
fun SearchScreen(modifier: Modifier = Modifier,results:List<String>,onSearchValue: (searchQuery: String) -> Unit) {

    var searchValue by remember { mutableStateOf("") }

    Column(modifier = modifier.fillMaxSize()) {
        SearchBox(
            searchValue = searchValue,
            onSearchValueChange = {
                searchValue = it
                onSearchValue(it)
            }
        )

        LazyColumn {
            items(results.size) {
                Text(
                    text = results[it],
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}
@Composable
fun SearchBox(
    searchValue: String,
    onSearchValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = searchValue,
        onValueChange = onSearchValueChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        placeholder = { Text("search ") },
        singleLine = true,
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search"
            )
        }
    )
}
