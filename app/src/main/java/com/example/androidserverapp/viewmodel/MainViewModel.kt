package com.example.androidserverapp.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidserverapp.api.MainApi
import com.example.androidserverapp.data.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val api: MainApi
) : ViewModel() {

    private val _users = mutableStateOf<List<User>>(emptyList())
    val users: State<List<User>> = _users

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            try {
                _users.value = api.getAllUsers()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun addUser(name: String, phone: String) {
        viewModelScope.launch {
            try {
                api.addUser(User(name = name, phone = phone))
                loadUsers()  // обновляем список
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}