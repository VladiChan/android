package com.example.androidserverapp.uii


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.androidserverapp.viewmodel.MainViewModel

@Composable
fun MainScreen(vm: MainViewModel = hiltViewModel()) {
    val users by vm.users

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(users) { user ->
                Card(modifier = Modifier.fillMaxWidth().padding(4.dp)) {
                    Text("${user.name} — ${user.phone}", modifier = Modifier.padding(16.dp))
                }
            }
        }

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Имя") })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Телефон") })

        Button(
            onClick = {
                vm.addUser(name, phone)
                name = ""
                phone = ""
            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text("Добавить")
        }
    }
}