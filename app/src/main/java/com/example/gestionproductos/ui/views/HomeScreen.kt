package com.example.gestionproductos.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestionproductos.R
import com.example.gestionproductos.data.Product
import com.example.gestionproductos.model.ApiQueryState
import com.example.gestionproductos.ui.components.ProductCard
import com.example.gestionproductos.ui.components.ProductListComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(products: List<Product>,
               apiQueryState: ApiQueryState,
               total: Double,
               onNavigateToDetail: (Int) -> Unit,
               onNavigateToCart: () -> Unit,
               retryAction: () -> Unit) {

    Scaffold (
        topBar = { TopBarCartScreen(onNavigateToCart, total) }
    ) {
        when (apiQueryState) {
            ApiQueryState.LOADING -> LoadingScreen(modifier = Modifier.padding(it).fillMaxSize())
            ApiQueryState.SUCCESS -> BodyCartScreen(products = products,
                                                    onNavigateToDetail = onNavigateToDetail,
                                                    modifier = Modifier.padding(it).fillMaxSize())
            ApiQueryState.ERROR -> ErrorScreen(retryAction = retryAction, modifier = Modifier.padding(it).fillMaxSize())
        }

    }

}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier,
           verticalArrangement = Arrangement.Center,
           horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = modifier.size(200.dp),
            painter = painterResource(R.drawable.loading_img),
            contentDescription = stringResource(R.string.loading)
        )
    }
}
@Composable
fun ErrorScreen(retryAction: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_connection_error), contentDescription = ""
        )
        Text(text = stringResource(R.string.loading_failed), modifier = Modifier.padding(16.dp))
        Button(onClick = {retryAction()}) {
            Text(stringResource(R.string.retry))
        }
    }
}

@Composable
fun BodyCartScreen(products: List<Product>,
                   onNavigateToDetail: (Int) -> Unit,
                   modifier: Modifier = Modifier) {
    LazyColumn (modifier = modifier,
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(products) {
                product ->
            ProductCard(product = product,
                onClick = { id -> onNavigateToDetail(id)})
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarCartScreen(onNavigateToCart: () -> Unit, total: Double) {
    val totalText = String.format("%.2f", total)
    TopAppBar(
        modifier =  Modifier.height(130.dp),
        title = {
            Row(modifier =  Modifier.fillMaxWidth().padding(start =  20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Lista de productos", Modifier.weight(2f))
                Column (modifier =  Modifier.fillMaxHeight().weight(1f),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    IconButton(onClick = { onNavigateToCart() }) {
                        Icon(
                            imageVector = Icons.Filled.ShoppingCart,
                            contentDescription = "Carrito"
                        )
                    }

                    Text("$totalText €", fontSize = 12.sp)
                }
            }
        }
    )
}