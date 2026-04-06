package com.example.spotihack.Views

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.spotihack.Composables.Buttons.AddPlaylistButton
import com.example.spotihack.Composables.DrawerItem
import com.example.spotihack.Composables.PlayListItem
import com.example.spotihack.Composables.TopBar
import com.example.spotihack.Composables.Windows.CreateANewPlaylist
import com.example.spotihack.MainViewModel
import com.example.spotihack.Navigation.Navigation
import com.example.spotihack.Navigation.Screen
import com.example.spotihack.Navigation.drawerListRoutes
import com.example.spotihack.ViewModels.CreateNewPlayListViewModel
import com.example.spotihack.ViewModels.PlayListViewModel
import kotlinx.coroutines.launch

@Composable
fun MainView(
    viewModel: MainViewModel,
    viewPlayListModel: PlayListViewModel,
    rootNavController: NavHostController,
    createNewPlayListViewModel: CreateNewPlayListViewModel,
    onLogOut:()-> Unit
){
    val createPlayList = createNewPlayListViewModel
    val createState = createPlayList.createState.value
    val scope = rememberCoroutineScope()
    val innerNavController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
val context = LocalContext.current
    val navBackEntry by innerNavController.currentBackStackEntryAsState()

    val currentRoute = navBackEntry?.destination?.route
    val title = remember { mutableStateOf(Screen.DrawerScreen.DrawerMyPlaylists.title) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerState = drawerState,
                drawerContainerColor = Color(0xFFF7F5FA),
            ){
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ){
                    items(drawerListRoutes){
                        drawer ->
                        DrawerItem(isSelected = currentRoute == drawer.dRoute, item = drawer) {
                            scope.launch {
                                title.value = drawer.dTitle
                                innerNavController.navigate(route = drawer.dRoute)
                                drawerState.close()

                            }
                        }
                    }
                }
            }
        }
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize().background(Color(0xFFF5F5F7)),
            topBar = {


                    TopBar(title.value,innerNavController,viewModel,{
                        scope.launch {
                            drawerState.open()
                        }
                    },{
                        onLogOut()
                    })



            },
            bottomBar = {},
            floatingActionButton = {
                if (currentRoute == Screen.DrawerScreen.DrawerMyPlaylists.dRoute){
                    AddPlaylistButton{
                        viewModel.openAddANewPlaylist()

                    }
                }

            }
        ) { paddingValues ->
            if (viewModel.isOpenAddANewPlaylist.value) {
                CreateANewPlaylist({
                    scope.launch {
                        viewModel.closeAddANewPlaylist()
                    } },
                    onClicked = {
                        scope.launch {
                            viewModel.closeAddANewPlaylist()
                                createPlayList.createPlayList(createPlayList.newPlayListValue.value)
                            if (createPlayList.createState.value.error != null){

                                Toast.makeText(context,"Успешно!!", Toast.LENGTH_LONG).show()
                            }else{
                                Toast.makeText(context,"${createState.error}", Toast.LENGTH_LONG).show()
                            }
                            createPlayList.clearNewPlayList()
                            viewPlayListModel.fetchPlayLists()

                        }
                    },
                    createNewPlayListViewModel
                )
            }
            Navigation(paddingValues, viewPlayListModel,innerNavController, rootNavController = rootNavController)
        }

    }

}