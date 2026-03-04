package org.delcom.pam_p4_ifs18005.network.sword.data

import kotlinx.serialization.Serializable

@Serializable
data class ResponseSwords(
    val swords: List<ResponseSwordData>
)

@Serializable
data class ResponseSword(
    val sword: ResponseSwordData
)

@Serializable
data class ResponseSwordAdd(
    val swordId: String
)

@Serializable
data class ResponseSwordData(
    val id: String,
    val nama: String,
    val gambar: String,
    val asal: String,
    val jenis: String,
    val panjang: String,
    val berat: String,
    val bahan: String,
    val era: String,
    val deskripsi: String,
    val keunikan: String,
)