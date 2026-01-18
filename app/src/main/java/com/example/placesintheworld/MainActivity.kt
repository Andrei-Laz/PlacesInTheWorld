package com.example.placesintheworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.placesintheworld.data.DataSource
import com.example.placesintheworld.model.TouristAttraction
import com.example.placesintheworld.ui.theme.PlacesInTheWorldTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlacesInTheWorldTheme {
                val navController = rememberNavController()

                val scrollBehavior =
                    TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

                Scaffold(
                    modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
                    topBar = {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.primary,
                            ),
                            title = {
                                Text(
                                    "Places in the World",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            },
                            actions = {
                                Row {
                                    IconButton(onClick = { /* Implement later */ }) {
                                        Icon(
                                            imageVector = Icons.Filled.Search,
                                            contentDescription = "Localized description"
                                        )
                                    }
                                    IconButton(onClick = { /* Implement later */ }) {
                                        Icon(
                                            imageVector = Icons.Filled.Share,
                                            contentDescription = "Localized description"
                                        )
                                    }
                                }
                            },
                            scrollBehavior = scrollBehavior,
                        )
                    },
                    floatingActionButton = {

                        FloatingActionButton(
                            onClick = { /*implement later*/ },
                            content = {
                                Icon(
                                    imageVector = Icons.Filled.ArrowBack,
                                    contentDescription = "Go Back",
                                    modifier = Modifier.padding(15.dp)
                                )
                            },
                            modifier = Modifier
                                .size(65.dp)
                        )
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "menuPrincipal",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("menuPrincipal") {
                            MainMenu(
                                modifier = Modifier.fillMaxSize(),
                                navController = navController
                            )
                        }
                        composable(
                            route = "menuAtraccionTuristica/{nameId}/{imageId}"
                        ) { backStackEntry ->
                            val nameId = backStackEntry.arguments?.getString("nameId")!!.toInt()
                            val imageId = backStackEntry.arguments?.getString("imageId")!!.toInt()

                            TouristAttractionMenu(
                                nameId = nameId,
                                imageId = imageId
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainMenu(modifier: Modifier, navController: NavController) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(1),
        ) {
        items(DataSource.places) { place ->
            TouristAttractionCard(place, navController)
        }
    }
}

@Composable
fun TouristAttractionCard(
    place: TouristAttraction,
    navController: NavController
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                navController.navigate(
                    "menuAtraccionTuristica/${place.name}/${place.image}"
                )
            },
        elevation = CardDefaults.cardElevation(6.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = place.image),
                contentDescription = stringResource(id = place.name),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 8.dp)
                    .aspectRatio(16f / 9f)
            )
            Text(
                text = stringResource((place.name))
            )
        }
    }
}

@Composable
fun TouristAttractionMenu(
    @StringRes nameId: Int,
    @DrawableRes imageId: Int
) {
    var rotationY by remember { mutableStateOf(0f) }
    var scaleX by remember { mutableStateOf(1f) }
    var scaleY by remember { mutableStateOf(1f) }
    var alpha by remember { mutableStateOf(1f) }
    var blur by remember { mutableStateOf(0f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = stringResource(nameId),
            style = MaterialTheme.typography.headlineMedium
        )

        Image(
            painter = painterResource(imageId),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
                .graphicsLayer {
                    rotationY = rotationY
                    scaleX = scaleX
                    scaleY = scaleY
                    this.alpha = alpha
                }
                .blur(blur.dp)
        )

        Spacer(modifier = Modifier.padding(8.dp))

        Text("Rotación Y")
        Slider(
            value = rotationY,
            onValueChange = { rotationY = it },
            valueRange = 0f..360f
        )

        Text("Escala X")
        Slider(
            value = scaleX,
            onValueChange = { scaleX = it },
            valueRange = 0.5f..2f
        )

        Text("Escala Y")
        Slider(
            value = scaleY,
            onValueChange = { scaleY = it },
            valueRange = 0.5f..2f
        )

        Text("Transparencia")
        Slider(
            value = alpha,
            onValueChange = { alpha = it },
            valueRange = 0.1f..1f
        )

        Text("Desenfoque")
        Slider(
            value = blur,
            onValueChange = { blur = it },
            valueRange = 0f..20f
        )
    }
}
