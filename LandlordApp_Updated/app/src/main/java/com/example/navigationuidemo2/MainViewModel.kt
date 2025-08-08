
package com.example.navigationuidemo2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _title = MutableLiveData("Welcome to LandlordApp")
    val title: LiveData<String> = _title

    fun changeTitle(newTitle: String) {
        _title.value = newTitle
    }
}
