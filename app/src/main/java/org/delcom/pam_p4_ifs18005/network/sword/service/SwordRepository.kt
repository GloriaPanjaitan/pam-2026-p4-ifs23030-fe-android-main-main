package org.delcom.pam_p4_ifs18005.network.sword.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs18005.helper.SuspendHelper
import org.delcom.pam_p4_ifs18005.network.data.ResponseMessage
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSword
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwordAdd
import org.delcom.pam_p4_ifs18005.network.sword.data.ResponseSwords

class SwordRepository(
    private val swordApiService: SwordApiService
) : ISwordRepository {

    override suspend fun getAllSwords(
        search: String?
    ): ResponseMessage<ResponseSwords?> {
        return SuspendHelper.safeApiCall {
            swordApiService.getAllSwords(search)
        }
    }

    override suspend fun postSword(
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
    ): ResponseMessage<ResponseSwordAdd?> {
        return SuspendHelper.safeApiCall {
            swordApiService.postSword(
                nama = nama,
                asal = asal,
                jenis = jenis,
                panjang = panjang,
                berat = berat,
                bahan = bahan,
                era = era,
                deskripsi = deskripsi,
                keunikan = keunikan,
                file = file
            )
        }
    }

    override suspend fun getSwordById(
        swordId: String
    ): ResponseMessage<ResponseSword?> {
        return SuspendHelper.safeApiCall {
            swordApiService.getSwordById(swordId)
        }
    }

    override suspend fun putSword(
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
    ): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall {
            swordApiService.putSword(
                swordId = swordId,
                nama = nama,
                asal = asal,
                jenis = jenis,
                panjang = panjang,
                berat = berat,
                bahan = bahan,
                era = era,
                deskripsi = deskripsi,
                keunikan = keunikan,
                file = file
            )
        }
    }

    override suspend fun deleteSword(
        swordId: String
    ): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall {
            swordApiService.deleteSword(swordId)
        }
    }
}