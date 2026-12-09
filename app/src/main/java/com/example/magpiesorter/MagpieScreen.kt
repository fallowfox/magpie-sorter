package com.example.magpiesorter

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.magpiesorter.ui.theme.Collections
import com.example.magpiesorter.ui.theme.CreateCollection
import com.example.magpiesorter.ui.theme.MagpieHome
import com.example.magpiesorter.ui.theme.MagpieViewModel
import com.example.magpiesorter.ui.theme.AddItemScreen
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.magpiesorter.ui.theme.ViewCollectionDetailScreen
import com.example.magpiesorter.ui.theme.ItemDetailScreen

/**
 * enum values that represent the screens in the app
 */
enum class MagpieScreen(@StringRes val title: Int) {
    Home(title = R.string.screen_home),
    Collections(title = R.string.screen_collections),
    CreateCollection(title=R.string.screen_createcol),
    AddItem(title = R.string.screen_add_item),
    CollectionDetail(title = R.string.screen_collection_detail),
    ItemDetail(title = R.string.screen_item_detail)
}

/**
 * Composable that displays the topBar and displays back button if back navigation is possible.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MagpieAppBar(
    currentScreen: MagpieScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(stringResource(currentScreen.title)) },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        }
    )
}
@Composable
fun MagpieAppNav(
    viewModel: MagpieViewModel = viewModel(factory = MagpieViewModel.Factory),
    navController: NavHostController = rememberNavController()
) {
    val uiState by viewModel.uiState.collectAsState()

    val currentUserName = "testuser"

    // 2. Fetch user collections from Firebase when app launches
    LaunchedEffect(currentUserName) {
        viewModel.loadUserCollections(currentUserName)
    }
    // Get current back stack entry
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Get the name of the current screen
    val routeName = backStackEntry?.destination?.route?.substringBefore("?") ?: MagpieScreen.Home.name
    val currentScreen = try {
          MagpieScreen.valueOf(routeName)
        } catch (e: IllegalArgumentException) {
          MagpieScreen.Home
        }

    Scaffold(
        topBar = {
            MagpieAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MagpieScreen.Home.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            //routes for the home page
            composable(route = MagpieScreen.Home.name) {
                MagpieHome(
                    collections = uiState.collections,
                    onCollectionsClicked = {
                        navController.navigate(MagpieScreen.Collections.name)
                    },
                    onCreateCollectionsClicked = {
                        navController.navigate(route = MagpieScreen.CreateCollection.name)
                    },
                    onCollectionClick = { clickedCollection ->
                        navController.navigate("${MagpieScreen.CollectionDetail.name}?collectionId=${clickedCollection.id}")
                    },
                    onAddItemClick = { clickedCollection ->
                        navController.navigate("${MagpieScreen.AddItem.name}?collectionId=${clickedCollection.id}")
                    }
                )
            }

            // destination for collections page
            composable(route = MagpieScreen.Collections.name) {
                Collections(
                    collectionList = uiState.collections,
                    onCollectionClick = { clickedCollection ->
                       navController.navigate("${MagpieScreen.CollectionDetail.name}?collectionId=${clickedCollection.id}")
                        },
                    onAddItemClick = { clickedCollection ->
                        navController.navigate("${MagpieScreen.AddItem.name}?collectionId=${clickedCollection.id}")
                    }
                )
            }

            //create collections destination which goes back a page
            // when collection is created (for now)
            composable(route = MagpieScreen.CreateCollection.name){
                CreateCollection(
                    add = { newCollection ->
                        viewModel.addCollection(newCollection)
                        navController.popBackStack()
                    }
                )

            }
            composable(
                route = "${MagpieScreen.CollectionDetail.name}?collectionId={collectionId}",
                arguments = listOf(navArgument("collectionId") {
                    type = NavType.IntType
                    defaultValue = -1
                })
            ) { navBackStackEntry ->
                val collectionId = navBackStackEntry.arguments?.getInt("collectionId") ?: -1
                val selectedCollection = uiState.collections.find { it.id == collectionId }

                ViewCollectionDetailScreen(
                    collection = selectedCollection,
                    onAddItemClick = { colId ->
                        navController.navigate("${MagpieScreen.AddItem.name}?collectionId=$colId")
                    },
                    onItemClick = { clickedItem ->
                        navController.navigate("${MagpieScreen.ItemDetail.name}?collectionId=${collectionId}&itemName=${clickedItem.name}")
                    }
                )
            }
            composable(
                route = "${MagpieScreen.ItemDetail.name}?collectionId={collectionId}&itemName={itemName}",
                arguments = listOf(
                    navArgument("collectionId") {
                        type = NavType.IntType
                        defaultValue = -1
                    },
                    navArgument("itemName") {
                        type = NavType.StringType
                        defaultValue = ""
                    }
                )
            ) { navBackStackEntry ->
                val collectionId = navBackStackEntry.arguments?.getInt("collectionId") ?: -1
                val itemName = navBackStackEntry.arguments?.getString("itemName") ?: ""
                val selectedCollection = uiState.collections.find { it.id == collectionId }
                val selectedItem = selectedCollection?.items?.find { it.name == itemName }

                ItemDetailScreen(
                    item = selectedItem,
                    collectionName = selectedCollection?.name
                )
            }


            composable(
                route = "${MagpieScreen.AddItem.name}?collectionId={collectionId}",
                arguments = listOf(navArgument("collectionId") {
                    type = NavType.IntType
                    defaultValue = -1
                })
            ){ navBackStackEntry ->
                val collectionIdArg = navBackStackEntry.arguments?.getInt("collectionId")
                val initialId = if (collectionIdArg != null && collectionIdArg != -1) collectionIdArg else null

                AddItemScreen(
                    collections = uiState.collections,
                    initialCollectionId = initialId,
                    onAddItem = { collectionId, newItem ->
                        viewModel.addItemToCollection(collectionId, newItem)
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}