package org.delcom.pam_p4_ifs18005.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs18005.R
import org.delcom.pam_p4_ifs18005.helper.ConstHelper
import org.delcom.pam_p4_ifs18005.helper.RouteHelper
import org.delcom.pam_p4_ifs18005.helper.SuspendHelper
import org.delcom.pam_p4_ifs18005.helper.ToolsHelper
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwordData
import org.delcom.pam_p4_ifs18005.ui.components.*
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordActionUIState
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordUIState
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordViewModel

@Composable
fun SwordDetailScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    swordViewModel: SwordViewModel,
    swordId: String
) {
    val uiState by swordViewModel.uiState.collectAsState()

    var isLoading by remember { mutableStateOf(false) }
    var isConfirmDelete by remember { mutableStateOf(false) }
    var sword by remember { mutableStateOf<ResponseSwordData?>(null) }

    LaunchedEffect(Unit) {
        isLoading = true
        swordViewModel.getSwordById(swordId)
    }

    LaunchedEffect(uiState.sword) {
        when (val state = uiState.sword) {
            is SwordUIState.Success -> {
                sword = state.data
                isLoading = false
            }
            is SwordUIState.Error -> {
                RouteHelper.back(navController)
            }
            else -> {}
        }
    }

    fun onDelete() {
        isLoading = true
        swordViewModel.deleteSword(swordId)
    }

    LaunchedEffect(uiState.swordAction) {
        when (val state = uiState.swordAction) {
            is SwordActionUIState.Success -> {
                SuspendHelper.showSnackBar(
                    snackbarHost,
                    SuspendHelper.SnackBarType.SUCCESS,
                    state.message
                )
                RouteHelper.to(
                    navController,
                    ConstHelper.RouteNames.Swords.path,
                    true
                )
                isLoading = false
            }
            is SwordActionUIState.Error -> {
                SuspendHelper.showSnackBar(
                    snackbarHost,
                    SuspendHelper.SnackBarType.ERROR,
                    state.message
                )
                isLoading = false
            }
            else -> {}
        }
    }

    if (isLoading || sword == null) {
        LoadingUI()
        return
    }

    val detailMenuItems = listOf(
        TopAppBarMenuItem(
            text = "Ubah Data",
            icon = Icons.Filled.Edit,
            route = null,
            onClick = {
                RouteHelper.to(
                    navController,
                    ConstHelper.RouteNames.SwordsEdit.path
                        .replace("{swordId}", sword!!.id)
                )
            }
        ),
        TopAppBarMenuItem(
            text = "Hapus Data",
            icon = Icons.Filled.Delete,
            route = null,
            onClick = { isConfirmDelete = true }
        ),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        TopAppBarComponent(
            navController = navController,
            title = sword!!.nama,
            showBackButton = true,
            customMenuItems = detailMenuItems
        )

        Box(modifier = Modifier.weight(1f)) {

            SwordDetailUI(sword!!)

            BottomDialog(
                type = BottomDialogType.ERROR,
                show = isConfirmDelete,
                onDismiss = { isConfirmDelete = false },
                title = "Konfirmasi Hapus Data",
                message = "Apakah Anda yakin ingin menghapus sword ini?",
                confirmText = "Ya, Hapus",
                onConfirm = { onDelete() },
                cancelText = "Batal",
                destructiveAction = true
            )
        }

        BottomNavComponent(navController)
    }
}

@Composable
fun SwordDetailUI(
    sword: ResponseSwordData
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        AsyncImage(
            model = ToolsHelper.getSwordImageUrl(sword.id),
            contentDescription = sword.nama,
            placeholder = painterResource(R.drawable.img_placeholder),
            error = painterResource(R.drawable.img_placeholder),
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            contentScale = ContentScale.Fit
        )

        Text(
            text = sword.nama,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        DetailCard("Asal", sword.asal)
        DetailCard("Jenis", sword.jenis)
        DetailCard("Panjang", sword.panjang)
        DetailCard("Berat", sword.berat)
        DetailCard("Bahan", sword.bahan)
        DetailCard("Era", sword.era)
        DetailCard("Deskripsi", sword.deskripsi)
        DetailCard("Keunikan", sword.keunikan)
    }
}

@Composable
fun DetailCard(title: String, content: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
            Text(text = content)
        }
    }
}