package com.example.magpiesorter.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.magpiesorter.R
import com.example.magpiesorter.model.Collection

@Composable
fun MagpieHome(collections: List<Collection> = emptyList(),
               onCollectionsClicked: () -> Unit = {},
               onCreateCollectionsClicked: () -> Unit = {},
               onCollectionClick: (Collection) -> Unit = {},
               onAddItemClick: (Collection) -> Unit = {},
               modifier: Modifier = Modifier){

    val topCollection = collections.lastOrNull()

    Column(modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){

        Text(
            text = stringResource(id = R.string.welcome3),
            style = MaterialTheme.typography.headlineMedium
        )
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
