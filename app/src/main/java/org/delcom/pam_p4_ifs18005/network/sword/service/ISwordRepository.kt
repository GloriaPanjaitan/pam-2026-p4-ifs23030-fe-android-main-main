package org.delcom.pam_p4_ifs18005.network.sword.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs18005.network.data.ResponseMessage
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSword
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwordAdd
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwords

interface ISwordRepository {

    suspend fun getAllSwords(
        search: String? = null
    ): ResponseMessage<ResponseSwords?>

    suspend fun postSword(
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
    ): ResponseMessage<ResponseSwordAdd?>

    suspend fun getSwordById(
        swordId: String
    ): ResponseMessage<ResponseSword?>

    suspend fun putSword(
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
        file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    suspend fun deleteSword(
        swordId: String
    ): ResponseMessage<String?>
}