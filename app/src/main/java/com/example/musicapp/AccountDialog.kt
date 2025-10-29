package com.example.musicapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties

@Composable
fun accountDialog(dialogopen: MutableState<Boolean>){
    if(dialogopen.value){
        AlertDialog(onDismissRequest = {dialogopen.value = false}, confirmButton = {
            TextButton(onClick = {dialogopen.value = false}) {
                Text("Confirm")
            }
        }, dismissButton = {
            TextButton(onClick = {dialogopen.value = false}) {
                Text("cancel")
            }
        },
            title = {
                Text("add account")
            },

            text = {
                Column(modifier = Modifier.wrapContentHeight().padding(16.dp), verticalArrangement = Arrangement.Center){
                    TextField(value = "", onValueChange = {}, modifier = Modifier.padding(top = 16.dp,), label = {
                        Text("email")
                    })
                    TextField(value = "", onValueChange = {}, modifier = Modifier.padding(top = 8.dp,), label = {
                        Text("password")
                    })
                }
            },
            modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primary).padding(8.dp),
            shape = RoundedCornerShape(5.dp),
            containerColor = Color.White,
            properties = DialogProperties(dismissOnClickOutside = true, dismissOnBackPress = true)
            )
    }
}