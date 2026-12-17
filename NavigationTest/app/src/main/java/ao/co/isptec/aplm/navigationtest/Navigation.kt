
package ao.co.isptec.aplm.navigationtest

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// Definição dos ecrãs e respectivas rotas
sealed class Screen(val route: String) {

    object Home : Screen("home")

    object Detail : Screen("detail/{itemId}") {
        fun createRoute(itemId: Int) = "detail/$itemId"
    }

    object Settings : Screen("settings")
}

// Função responsável pela navegação
@Composable
fun AppNavigation() {

    // Controlador de navegação
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        // Ecrã inicial
        composable(Screen.Home.route) {

            HomeScreen(
                produtos = produtos,

                onProductClick = { itemId ->
                    navController.navigate(
                        Screen.Detail.createRoute(itemId)
                    )
                },

                onSettingsClick = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        // Ecrã de detalhes
        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("itemId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            // Recebe o ID enviado pela navegação
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: -1

            // Procura o produto correspondente ao ID
            val produto = produtos.find {
                it.id == itemId
            }

            if (produto != null) {

                DetailScreen(
                    produto = produto,

                    onBack = {
                        navController.popBackStack()
                    }
                )

            } else {
                androidx.compose.material3.Text("Produto não encontrado")
            }
        }

        // Ecrã de definições
        composable(Screen.Settings.route) {

            SettingsScreen(

                onBack = {
                    navController.popBackStack()
                },

                onSave = {
                    navController.popBackStack()
                }
            )
        }
    }
}
