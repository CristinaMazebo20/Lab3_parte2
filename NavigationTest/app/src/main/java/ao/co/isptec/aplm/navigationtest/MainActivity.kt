
package ao.co.isptec.aplm.navigationtest

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import ao.co.isptec.aplm.navigationtest.ui.theme.NavigationTestTheme

// Estrutura dos produtos
data class Produto(
    val id: Int,
    val titulo: String,
    val descricao: String
)

// Lista de produtos
val produtos = listOf(
    Produto(1, "Saco de Arroz", "Arroz Tailandês 25 kg"),
    Produto(2, "Caixa de Coxa", "Coxa média de Origem Americana"),
    Produto(3, "Açúcar Mascavo", "Açúcar Mascavo 1 kg"),
    Produto(4, "Caixa de Óleo", "Óleo de Soja 900 ml"),
    Produto(5, "Cartão de Ovo", "Ovo de Galinha")
)

// Actividade principal
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NavigationTestTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

// Ecrã inicial: lista de produtos
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    produtos: List<Produto>,
    onProductClick: (Int) -> Unit,
    onSettingsClick: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Compras")
                },
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Definições"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text("Welcome to the Navigation Test")

            produtos.forEach { produto ->

                Button(
                    onClick = {
                        onProductClick(produto.id)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column {
                        Text(produto.titulo)
                        Text(produto.descricao)
                        Text("ID: ${produto.id}")
                    }
                }
            }
        }
    }
}

// Ecrã de detalhes
@Composable
fun DetailScreen(
    produto: Produto,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Detalhes do produto",
            style = MaterialTheme.typography.headlineSmall
        )

        Text("ID: ${produto.id}")
        Text("Nome: ${produto.titulo}")
        Text("Descrição: ${produto.descricao}")

        Text("Informação adicional: Produto disponível na lista de compras.")

        Button(onClick = onBack) {
            Text("Voltar")
        }
    }
}

// Ecrã de definições
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onSave: () -> Unit
) {

    var temaEscuro by remember { mutableStateOf(false) }
    var notificacoes by remember { mutableStateOf(true) }
    var idioma by remember { mutableStateOf("Português") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Definições",
            style = MaterialTheme.typography.headlineSmall
        )

        // Primeira definição: tema
        Text("Tema da aplicação")

        Row(
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Text("Tema escuro")
            Spacer(modifier = Modifier.weight(1f))

            Switch(
                checked = temaEscuro,
                onCheckedChange = {
                    temaEscuro = it
                }
            )
        }

        // Segunda definição: notificações
        Row(
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Text("Activar notificações")
            Spacer(modifier = Modifier.weight(1f))

            Switch(
                checked = notificacoes,
                onCheckedChange = {
                    notificacoes = it
                }
            )
        }

        // Terceira definição: idioma
        Text("Idioma")

        Row(
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            RadioButton(
                selected = idioma == "Português",
                onClick = {
                    idioma = "Português"
                }
            )
            Text("Português")
        }

        Row(
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            RadioButton(
                selected = idioma == "Inglês",
                onClick = {
                    idioma = "Inglês"
                }
            )
            Text("Inglês")
        }

        // Botão para guardar
        Button(
            onClick = {
                Toast.makeText(
                    context,
                    "Definições guardadas com sucesso!",
                    Toast.LENGTH_SHORT
                ).show()

                onSave()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar")
        }

        // Botão para voltar
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Voltar")
        }
    }
}

