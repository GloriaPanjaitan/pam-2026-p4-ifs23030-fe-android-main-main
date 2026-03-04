package org.delcom.pam_p4_ifs18005.ui.screens

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs18005.R
import org.delcom.pam_p4_ifs18005.helper.*
import org.delcom.pam_p4_ifs18005.helper.ToolsHelper.toRequestBodyText
import org.delcom.pam_p4_ifs18005.helper.ToolsHelper.uriToMultipart
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwordData
import org.delcom.pam_p4_ifs18005.ui.components.*
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordActionUIState
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordUIState
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordViewModel

@Composable
fun SwordEditScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    swordViewModel: SwordViewModel,
    swordId: String
) {
    val uiState by swordViewModel.uiState.collectAsState()
    var isLoading by remember { mutableStateOf(false) }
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
                isLoading = false
            }
            else -> {}
        }
    }

    fun onSave(
        context: Context,
        nama: String,
        asal: String,
        jenis: String,
        panjang: String,
        berat: String,
        bahan: String,
        era: String,
        deskripsi: String,
        keunikan: String,
        file: Uri?
    ) {
        isLoading = true

        swordViewModel.putSword(
            swordId = swordId,
            nama = nama.toRequestBodyText(),
            asal = asal.toRequestBodyText(),
            jenis = jenis.toRequestBodyText(),
            panjang = panjang.toRequestBodyText(),
            berat = berat.toRequestBodyText(),
            bahan = bahan.toRequestBodyText(),
            era = era.toRequestBodyText(),
            deskripsi = deskripsi.toRequestBodyText(),
            keunikan = keunikan.toRequestBodyText(),
            file = file?.let { uriToMultipart(context, it, "file") }
        )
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
                    ConstHelper.RouteNames.SwordsDetail.path
                        .replace("{swordId}", swordId),
                    removeBackStack = true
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

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBarComponent(
            navController = navController,
            title = "Ubah Data Sword",
            showBackButton = true,
        )

        Box(modifier = Modifier.weight(1f)) {
            SwordEditUI(
                sword = sword!!,
                onSave = ::onSave
            )
        }

        BottomNavComponent(navController)
    }
}

@Composable
fun SwordEditUI(
    sword: ResponseSwordData,
    onSave: (
        Context,
        String,
        String,
        String,
        String,
        String,
        String,
        String,
        String,
        String,
        Uri?
    ) -> Unit
) {
    val context = LocalContext.current
    val alertState = remember { mutableStateOf(AlertState()) }

    var dataFile by remember { mutableStateOf<Uri?>(null) }
    var nama by remember { mutableStateOf(sword.nama) }
    var asal by remember { mutableStateOf(sword.asal) }
    var jenis by remember { mutableStateOf(sword.jenis) }
    var panjang by remember { mutableStateOf(sword.panjang) }
    var berat by remember { mutableStateOf(sword.berat) }
    var bahan by remember { mutableStateOf(sword.bahan) }
    var era by remember { mutableStateOf(sword.era) }
    var deskripsi by remember { mutableStateOf(sword.deskripsi) }
    var keunikan by remember { mutableStateOf(sword.keunikan) }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri -> dataFile = uri }

    Box(Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .clickable {
                        imagePicker.launch(
                            PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.ImageOnly
                            )
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = dataFile ?: ToolsHelper.getSwordImageUrl(sword.id),
                    placeholder = painterResource(R.drawable.img_placeholder),
                    error = painterResource(R.drawable.img_placeholder),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            OutlinedTextField(nama, { nama = it }, label = { Text("Nama") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(asal, { asal = it }, label = { Text("Asal") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(jenis, { jenis = it }, label = { Text("Jenis") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(panjang, { panjang = it }, label = { Text("Panjang") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(berat, { berat = it }, label = { Text("Berat") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(bahan, { bahan = it }, label = { Text("Bahan") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(era, { era = it }, label = { Text("Era") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(deskripsi, { deskripsi = it }, label = { Text("Deskripsi") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(keunikan, { keunikan = it }, label = { Text("Keunikan") }, modifier = Modifier.fillMaxWidth())

            Spacer(modifier = Modifier.height(80.dp))
        }

        FloatingActionButton(
            onClick = {
                if (nama.isEmpty() || asal.isEmpty() || jenis.isEmpty() ||
                    panjang.isEmpty() || berat.isEmpty() || bahan.isEmpty() ||
                    era.isEmpty() || deskripsi.isEmpty() || keunikan.isEmpty()
                ) {
                    AlertHelper.show(alertState, AlertType.ERROR, "Semua field wajib diisi!")
                    return@FloatingActionButton
                }

                onSave(
                    context,
                    nama, asal, jenis, panjang, berat,
                    bahan, era, deskripsi, keunikan,
                    dataFile
                )
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.Save, contentDescription = null)
        }
    }

    if (alertState.value.isVisible) {
        AlertDialog(
            onDismissRequest = { AlertHelper.dismiss(alertState) },
            confirmButton = {
                TextButton(onClick = { AlertHelper.dismiss(alertState) }) {
                    Text("OK")
                }
            },
            title = { Text(alertState.value.type.title) },
            text = { Text(alertState.value.message) }
        )
    }
}