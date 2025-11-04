package com.example.musicapp.ui.theme

import ads_mobile_sdk.h5
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Scaffold
import androidx.compose.material.ScaffoldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.musicapp.MainViewModel
import com.example.musicapp.Screen
import com.example.musicapp.accountDialog
import com.example.musicapp.screensInBottom
import com.example.musicapp.screensInDrawer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.nio.file.WatchEvent
import java.sql.Driver

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun mainView(){
    val scaffoldState: ScaffoldState = rememberScaffoldState()

    val scope: CoroutineScope = rememberCoroutineScope()


    val viewmodel:MainViewModel= viewModel()
    //allow us to find out which view we are on
    val controller: NavController = rememberNavController()

    val NavBackStackEntry by controller.currentBackStackEntryAsState()

    val currentRoute = NavBackStackEntry?.destination?.route


    val currentScreen = remember {
        viewmodel.currentScreen.value
    }




    val dialogopen = remember {
        mutableStateOf(false)
    }

    val title = remember {
        //change that to current screen title
        mutableStateOf(currentScreen.title)
    }

    val bottombar: @Composable () -> Unit = {
        if(currentScreen is Screen.DrawerScreen || currentScreen == Screen.bottomScreen.Home){
            BottomNavigation(Modifier.wrapContentSize()) {
                screensInBottom.forEach{
                    item ->
                    BottomNavigationItem(selected = currentRoute == item.broute,
                        label = { Text(text = item.btitle) },
                        selectedContentColor = Color.White,
                        unselectedContentColor = Color.Blue ,
                        onClick = { controller.navigate(item.broute) },
                        icon = { Icon(contentDescription = item.btitle,
                            painter =  painterResource(id = item.icon)) })
                }
            }
        }
    }
    Scaffold(
        bottomBar = bottombar,
        topBar = {
            TopAppBar(title = { Text(title.value) },
                navigationIcon =  { IconButton(onClick = {
                    scope.launch {
                        scaffoldState.drawerState.open()
                    }
                }){
                    Icon(imageVector = Icons.Default.AccountCircle, contentDescription = "Menu")
                }

                }
                )
        }, scaffoldState = scaffoldState,

        drawerContent = {
            LazyColumn(modifier = Modifier.padding(16.dp)){
                items(screensInDrawer){
                    item->
                    drawerItem(selected = currentRoute == item.droute, item= item) {
                        scope.launch {
                            scaffoldState.drawerState.close()
                        }
                        if(item.route == "add_acc"){
                            //open diaglog
                            dialogopen.value =true
                        }
                        else{
                            controller.navigate(item.droute)
                            title.value = item.dtitle
                        }
                    }

                }
            }
        }


    ) {

        navigation(navController = controller, viewmodel, it)
//        Text("text", modifier = Modifier.padding(it))
        accountDialog(dialogopen = dialogopen)
    }
}

//TODO learn this with gpt
@Composable
fun drawerItem(selected: Boolean,
               item:Screen.DrawerScreen,
               onDriverclicked: ()->Unit){

    val background = if(selected) Color.DarkGray else Color.White

    Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 16.dp).background(background).clickable
    { onDriverclicked() }) {
        Icon(painter = painterResource(id =  item.icon),
            contentDescription = item.dtitle, modifier = Modifier.padding(end = 9.dp, top = 4.dp)
        )
        Text(
            text = item.dtitle,
            style = MaterialTheme.typography.bodyMedium
        )

    }

}


@Composable
fun navigation(navController: NavController, viewModel: MainViewModel, pd: PaddingValues){
    NavHost(navController as NavHostController,
        startDestination =  Screen.DrawerScreen.AddAccount.route, modifier = Modifier.padding(pd)){
        composable(Screen.DrawerScreen.Account.route){
            Accountview()
        }

        composable(Screen.DrawerScreen.Subscription.route){

        }
    }
}