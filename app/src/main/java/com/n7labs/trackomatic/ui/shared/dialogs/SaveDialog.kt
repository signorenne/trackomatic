package com.n7labs.trackomatic.ui.shared.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.n7labs.trackomatic.ui.theme.ColorPalette

@Composable
fun SaveDialog(
    hiddenDialog: () -> Unit,
    saveSession: () -> Unit,
    deleteSession: () -> Unit,
    cancel: () -> Unit
) {
    AlertDialog(
        onDismissRequest = hiddenDialog,
        backgroundColor = ColorPalette.grey1,
        buttons = {
            Row(
                modifier = Modifier.padding(all = 8.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {
                        deleteSession()
                        hiddenDialog()
                    }
                ) {
                    Text(text = "Delete")
                }
                OutlinedButton(
                    onClick = {
                        hiddenDialog()
                    }
                ) {
                    Text(text = "Cancel")
                }
                Button(
                    onClick = {
                        saveSession()
                        hiddenDialog()
                    }
                ) {
                    Text(text = "Save")
                }
            }
        }
    )
}