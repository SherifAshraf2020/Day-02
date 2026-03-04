package com.example.stateflowandstateshared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted

import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {

    private val names = listOf(
        "Mahmoud",
        "mohamed",
        "Raafat",
        "ahmed",
        "moaz",
        "shreif"
    )

    private val _searchQuery = MutableSharedFlow<String>(1)

    val searchResults: SharedFlow<List<String>> = _searchQuery
        .map { query ->
                names.filter { name ->
                    name.startsWith(query, ignoreCase = true)
                }
            }.shareIn(viewModelScope, SharingStarted.Lazily, replay = 1)

    fun onSearchInputChanged(query: String) {
        viewModelScope.launch {
            _searchQuery.emit(query)
        }
    }
    init {
        viewModelScope.launch {
            _searchQuery.emit("")
        }
    }

}