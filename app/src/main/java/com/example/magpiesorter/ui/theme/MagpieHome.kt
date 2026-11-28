package com.example.magpiesorter.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.magpiesorter.R
import com.example.magpiesorter.MagpieScreen
import androidx.compose.foundation.layout.Arrangement

@Composable
fun MagpieHome(onCollectionsClicked: () -> Unit = {},
               onCreateCollectionsClicked: () -> Unit = {},
               modifier: Modifier = Modifier){
    Column(modifier = modifier,
           horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        Button(
            onClick = onCreateCollectionsClicked
        ){
            Text(text= stringResource(R.string.welcome))
        }
        Button(
            onClick = onCollectionsClicked
        ){
            Text(text= stringResource(R.string.welcome2))
        }
    }

}
