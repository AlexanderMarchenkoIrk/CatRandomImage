package com.example.nasaphotoeveryday.presntation

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nasaphotoeveryday.data.model.KatData
import com.example.nasaphotoeveryday.data.remote.KatApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class CatViewModel @Inject constructor(
    val katApiService: KatApiService
): ViewModel() {
    private val _catState = mutableStateOf<List<KatData?>>(emptyList())
    val catState get() = _catState
    fun loadCatImage() {
        viewModelScope.launch {
            _catState.value = withContext(Dispatchers.IO) {
                katApiService.getKatImage()
            }
        }
    }
}