package org.delcom.pam_p4_ifs18005.ui.screens

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs18005.helper.*
import org.delcom.pam_p4_ifs18005.helper.ToolsHelper.toRequestBodyText
import org.delcom.pam_p4_ifs18005.helper.ToolsHelper.uriToMultipart
import org.delcom.pam_p4_ifs18005.ui.components.*
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordActionUIState
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordViewModel

@Composable
fun SwordAddScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    swordViewModel: SwordViewModel
) {
    val uiState by swordViewModel.uiState.collectAsState()
    var isLoading by remember { mutableStateOf(false) }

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
        file: Uri
    ) {
        isLoading = true

        swordViewModel.postSword(
            nama = nama.toRequestBodyText(),
            asal = asal.toRequestBodyText(),
            jenis = jenis.toRequestBodyText(),
            panjang = panjang.toRequestBodyText(),
            berat = berat.toRequestBodyText(),
            bahan = bahan.toRequestBodyText(),
            era = era.toRequestBodyText(),
            deskripsi = deskripsi.toRequestBodyText(),
            keunikan = keunikan.toRequestBodyText(),
            file = uriToMultipart(context, file, "file")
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

    if (isLoading) {
        LoadingUI()
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {

        TopAppBarComponent(
            navController = navController,
            title = "Tambah Sword",
            showBackButton = true
        )

        Box(modifier = Modifier.weight(1f)) {
            SwordAddUI(onSave = ::onSave)
        }

        BottomNavComponent(navController)
    }
}

@Composable
fun SwordAddUI(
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
        Uri
    ) -> Unit
) {

    val alertState = remember { mutableStateOf(AlertState()) }

    var dataFile by remember { mutableStateOf<Uri?>(null) }
    var nama by remember { mutableStateOf("") }
    var asal by remember { mutableStateOf("") }
    var jenis by remember { mutableStateOf("") }
    var panjang by remember { mutableStateOf("") }
    var berat by remember { mutableStateOf("") }
    var bahan by remember { mutableStateOf("") }
    var era by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var keunikan by remember { mutableStateOf("") }

    val context = LocalContext.current

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri -> dataFile = uri }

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
            if (dataFile != null) {
                AsyncImage(
                    model = dataFile,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Text("Pilih Gambar")
            }
        }

        OutlinedTextField(nama, { nama = it }, label = { Text("Nama Sword") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(asal, { asal = it }, label = { Text("Asal") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(jenis, { jenis = it }, label = { Text("Jenis") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(
            panjang,
            { panjang = it },
            label = { Text("Panjang (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            berat,
            { berat = it },
            label = { Text("Berat (gram)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(bahan, { bahan = it }, label = { Text("Bahan") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(era, { era = it }, label = { Text("Era") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(
            deskripsi,
            { deskripsi = it },
            label = { Text("Deskripsi") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 4
        )
        OutlinedTextField(
            keunikan,
            { keunikan = it },
            label = { Text("Keunikan") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 4
        )

        Spacer(modifier = Modifier.height(80.dp))
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FloatingActionButton(
            onClick = {

                if (
                    dataFile == null ||
                    nama.isEmpty() ||
                    asal.isEmpty() ||
                    jenis.isEmpty() ||
                    panjang.isEmpty() ||
                    berat.isEmpty() ||
                    bahan.isEmpty() ||
                    era.isEmpty() ||
                    deskripsi.isEmpty() ||
                    keunikan.isEmpty()
                ) {
                    AlertHelper.show(
                        alertState,
                        AlertType.ERROR,
                        "Semua field harus diisi!"
                    )
                    return@FloatingActionButton
                }

                onSave(
                    context,
                    nama,
                    asal,
                    jenis,
                    panjang,
                    berat,
                    bahan,
                    era,
                    deskripsi,
                    keunikan,
                    dataFile!!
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
                TextButton(
                    onClick = { AlertHelper.dismiss(alertState) }
                ) { Text("OK") }
            },
            title = { Text(alertState.value.type.title) },
            text = { Text(alertState.value.message) }
        )
    }
}