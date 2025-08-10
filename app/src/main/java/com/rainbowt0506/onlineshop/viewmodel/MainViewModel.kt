package com.rainbowt0506.onlineshop.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.rainbowt0506.onlineshop.model.SliderModel
import com.rainbowt0506.onlineshop.repository.MainRepository

class MainViewModel() : ViewModel() {
    private val repository = MainRepository()
    fun loadBanner(): LiveData<MutableList<SliderModel>> {
        return repository.loadBanner()
    }
}