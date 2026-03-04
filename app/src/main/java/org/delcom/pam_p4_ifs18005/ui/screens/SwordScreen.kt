package org.delcom.pam_p4_ifs18005.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs18005.R
import org.delcom.pam_p4_ifs18005.helper.ConstHelper
import org.delcom.pam_p4_ifs18005.helper.RouteHelper
import org.delcom.pam_p4_ifs18005.helper.ToolsHelper
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwordData
import org.delcom.pam_p4_ifs18005.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs18005.ui.components.LoadingUI
import org.delcom.pam_p4_ifs18005.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordsUIState
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordViewModel

@Composable
fun SwordScreen(
    navController: NavHostController,
    swordViewModel: SwordViewModel
) {
    val uiState by swordViewModel.uiState.collectAsState()

    var isLoading by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf(TextFieldValue("")) }
    var swords by remember { mutableStateOf<List<ResponseSwordData>>(emptyList()) }

    fun fetchData() {
        isLoading = true
        swordViewModel.getAllSwords(searchQuery.text)
    }

    LaunchedEffect(Unit) {
        fetchData()
    }

    LaunchedEffect(uiState.swords) {
        if (uiState.swords !is SwordsUIState.Loading) {
            isLoading = false

            swords = if (uiState.swords is SwordsUIState.Success) {
                (uiState.swords as SwordsUIState.Success).data
            } else emptyList()
        }
    }

    if (isLoading) {
        LoadingUI()
        return
    }

    fun onOpen(id: String) {
        RouteHelper.to(
            navController = navController,
            destination = ConstHelper.RouteNames.SwordsDetail.path
                .replace("{swordId}", id)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {

        TopAppBarComponent(
            navController = navController,
            title = "Sword",
            showBackButton = false,
            withSearch = true,
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it },
            onSearchAction = { fetchData() }
        )

        Box(modifier = Modifier.weight(1f)) {

            SwordListUI(
                swords = swords,
                onOpen = ::onOpen
            )

            FloatingActionButton(
                onClick = {
                    RouteHelper.to(
                        navController,
                        ConstHelper.RouteNames.SwordsAdd.path
                    )
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Sword")
            }
        }

        BottomNavComponent(navController)
    }
}

@Composable
fun SwordListUI(
    swords: List<ResponseSwordData>,
    onOpen: (String) -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(swords) { sword ->
                SwordItemUI(sword, onOpen)
            }
        }

        if (swords.isEmpty()) {
            Text(
                text = "Tidak ada data sword!",
                modifier = Modifier.align(Alignment.Center),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun SwordItemUI(
    sword: ResponseSwordData,
    onOpen: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onOpen(sword.id) },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {

            AsyncImage(
                model = ToolsHelper.getSwordImageUrl(sword.id),
                contentDescription = sword.nama,
                placeholder = painterResource(R.drawable.img_placeholder),
                error = painterResource(R.drawable.img_placeholder),
                modifier = Modifier
                    .size(70.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {

                Text(
                    text = sword.nama,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = sword.jenis,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = sword.deskripsi,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}