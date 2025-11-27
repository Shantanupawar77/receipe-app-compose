package com.example.myreceipeapp

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
  private val _categoryState = mutableStateOf(ReceipeState())
  val categoryState : State<ReceipeState> = _categoryState

  init {
    fetchCategories()
  }

  private fun fetchCategories() {
    viewModelScope.launch {
      try {
        val response = apiService.getCategories()
        _categoryState.value = _categoryState.value.copy(
          isLoading = false,
          categories = response.categories,
          error = null
        )
      } catch (e: Exception) {
        _categoryState.value = _categoryState.value.copy(
          isLoading = false,
          error = "Error fetching categories: ${e.message}"
        )
      }
    }
  }

  data class ReceipeState(
    val isLoading: Boolean = false,
    val categories: List<Category> = emptyList(),
    val error: String? = null
  )
}