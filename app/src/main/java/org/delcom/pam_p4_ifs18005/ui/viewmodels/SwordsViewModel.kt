package org.delcom.pam_p4_ifs18005.ui.viewmodels

import androidx.annotation.Keep
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwordData
import org.delcom.pam_p4_ifs18005.network.sword.service.ISwordRepository
import javax.inject.Inject

// ==============================
// UI STATE
// ==============================

sealed interface SwordsUIState {
    data class Success(val data: List<ResponseSwordData>) : SwordsUIState
    data class Error(val message: String) : SwordsUIState
    object Loading : SwordsUIState
}

sealed interface SwordUIState {
    data class Success(val data: ResponseSwordData) : SwordUIState
    data class Error(val message: String) : SwordUIState
    object Loading : SwordUIState
}

sealed interface SwordActionUIState {
    data class Success(val message: String) : SwordActionUIState
    data class Error(val message: String) : SwordActionUIState
    object Loading : SwordActionUIState
}

data class UIStateSword(
    val swords: SwordsUIState = SwordsUIState.Loading,
    var sword: SwordUIState = SwordUIState.Loading,
    var swordAction: SwordActionUIState = SwordActionUIState.Loading
)

@HiltViewModel
@Keep
class SwordViewModel @Inject constructor(
    private val repository: ISwordRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UIStateSword())
    val uiState = _uiState.asStateFlow()

    // ==============================
    // GET ALL
    // ==============================

    fun getAllSwords(search: String? = null) {
        viewModelScope.launch {

            _uiState.update { it.copy(swords = SwordsUIState.Loading) }

            _uiState.update { currentState ->

                val tmpState = runCatching {
                    repository.getAllSwords(search)
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            SwordsUIState.Success(it.data!!.swords)
                        } else {
                            SwordsUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        SwordsUIState.Error(it.message ?: "Unknown error")
                    }
                )

                currentState.copy(swords = tmpState)
            }
        }
    }

    // ==============================
    // GET BY ID
    // ==============================

    fun getSwordById(swordId: String) {
        viewModelScope.launch {

            _uiState.update { it.copy(sword = SwordUIState.Loading) }

            _uiState.update { currentState ->

                val tmpState = runCatching {
                    repository.getSwordById(swordId)
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            SwordUIState.Success(it.data!!.sword)
                        } else {
                            SwordUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        SwordUIState.Error(it.message ?: "Unknown error")
                    }
                )

                currentState.copy(sword = tmpState)
            }
        }
    }

    // ==============================
    // POST
    // ==============================

    fun postSword(
        nama: RequestBody,
        asal: RequestBody,
        jenis: RequestBody,
        panjang: RequestBody,
        berat: RequestBody,
        bahan: RequestBody,
        era: RequestBody,
        deskripsi: RequestBody,
        keunikan: RequestBody,
        file: MultipartBody.Part
    ) {
        viewModelScope.launch {

            _uiState.update { it.copy(swordAction = SwordActionUIState.Loading) }

            _uiState.update { currentState ->

                val tmpState = runCatching {
                    repository.postSword(
                        nama,
                        asal,
                        jenis,
                        panjang,
                        berat,
                        bahan,
                        era,
                        deskripsi,
                        keunikan,
                        file
                    )
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            SwordActionUIState.Success(it.message)
                        } else {
                            SwordActionUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        SwordActionUIState.Error(it.message ?: "Unknown error")
                    }
                )

                currentState.copy(swordAction = tmpState)
            }
        }
    }

    // ==============================
    // PUT
    // ==============================

    fun putSword(
        swordId: String,
        nama: RequestBody,
        asal: RequestBody,
        jenis: RequestBody,
        panjang: RequestBody,
        berat: RequestBody,
        bahan: RequestBody,
        era: RequestBody,
        deskripsi: RequestBody,
        keunikan: RequestBody,
        file: MultipartBody.Part?
    ) {
        viewModelScope.launch {

            _uiState.update { it.copy(swordAction = SwordActionUIState.Loading) }

            _uiState.update { currentState ->

                val tmpState = runCatching {
                    repository.putSword(
                        swordId,
                        nama,
                        asal,
                        jenis,
                        panjang,
                        berat,
                        bahan,
                        era,
                        deskripsi,
                        keunikan,
                        file
                    )
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            SwordActionUIState.Success(it.message)
                        } else {
                            SwordActionUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        SwordActionUIState.Error(it.message ?: "Unknown error")
                    }
                )

                currentState.copy(swordAction = tmpState)
            }
        }
    }

    // ==============================
    // DELETE
    // ==============================

    fun deleteSword(swordId: String) {
        viewModelScope.launch {

            _uiState.update { it.copy(swordAction = SwordActionUIState.Loading) }

            _uiState.update { currentState ->

                val tmpState = runCatching {
                    repository.deleteSword(swordId)
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            SwordActionUIState.Success(it.message)
                        } else {
                            SwordActionUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        SwordActionUIState.Error(it.message ?: "Unknown error")
                    }
                )

                currentState.copy(swordAction = tmpState)
            }
        }
    }
}